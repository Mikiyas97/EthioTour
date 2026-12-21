import { readTokens, writeTokens, clearTokens } from './storage';

const BASE_URL = (import.meta.env?.VITE_API_BASE_URL || '').replace(/\/$/, '');

let refreshPromise = null;
let onAuthFailure = null;

export function setAuthFailureHandler(handler) {
  onAuthFailure = handler;
}

export class ApiError extends Error {
  constructor(message, status, errorCode, fieldErrors) {
    super(message);
    this.name = 'ApiError';
    this.status = status;
    this.errorCode = errorCode || null;
    this.fieldErrors = fieldErrors || [];
  }
}

export function isTransientBackendError(err) {
  const status = err?.status;
  return !status || status === 502 || status === 503 || status === 504;
}

export async function retryOnTransient(
  fn,
  { isCancelled = () => false, delays = [1500, 3000, 5000, 5000, 5000] } = {}
) {
  for (let attempt = 0; ; attempt += 1) {
    try {
      return await fn();
    } catch (err) {
      if (isCancelled() || !isTransientBackendError(err) || attempt >= delays.length) {
        throw err;
      }
      await new Promise((resolve) => setTimeout(resolve, delays[attempt]));
      if (isCancelled()) throw err;
    }
  }
}

function buildUrl(path, params) {
  const url = new URL(`${BASE_URL}${path}`, window.location.origin);
  if (params) {
    Object.entries(params).forEach(([k, v]) => {
      if (v !== undefined && v !== null && v !== '') {
        url.searchParams.set(k, String(v));
      }
    });
  }
  return BASE_URL ? url.toString() : `${url.pathname}${url.search}`;
}

async function parseJsonSafe(res) {
  const text = await res.text();
  if (!text) return null;
  try {
    return JSON.parse(text);
  } catch {
    return null;
  }
}

function toApiError(res, payload) {
  const fieldMsgs = payload?.errors?.map((e) => `${e.field}: ${e.message}`).join('; ');
  const message = fieldMsgs || payload?.message || `Request failed (${res.status})`;
  return new ApiError(message, res.status, payload?.errorCode, payload?.errors);
}

async function refreshAccessToken() {
  if (refreshPromise) return refreshPromise;
  const tokens = readTokens();
  if (!tokens?.refreshToken) return null;

  refreshPromise = (async () => {
    try {
      const res = await fetch(buildUrl('/api/v1/auth/refresh'), {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ refreshToken: tokens.refreshToken }),
      });
      const payload = await parseJsonSafe(res);
      if (!res.ok || !payload?.success || !payload?.data?.accessToken) {
        clearTokens();
        onAuthFailure?.();
        return null;
      }
      const next = {
        accessToken: payload.data.accessToken,
        refreshToken: payload.data.refreshToken,
      };
      writeTokens(next);
      return next.accessToken;
    } catch {
      return null;
    } finally {
      refreshPromise = null;
    }
  })();

  return refreshPromise;
}

export async function apiRequest(path, { method = 'GET', params, body, auth = true, retry = true } = {}) {
  const isFormData = typeof FormData !== 'undefined' && body instanceof FormData;
  const headers = {};
  if (body !== undefined && !isFormData) {
    headers['Content-Type'] = 'application/json';
  }
  const tokens = auth ? readTokens() : null;
  if (auth && tokens?.accessToken) {
    headers.Authorization = `Bearer ${tokens.accessToken}`;
  }

  const res = await fetch(buildUrl(path, params), {
    method,
    headers,
    body: body !== undefined ? (isFormData ? body : JSON.stringify(body)) : undefined,
  });

  if (res.status === 401 && auth && retry && tokens?.refreshToken) {
    const newAccessToken = await refreshAccessToken();
    if (newAccessToken) {
      return apiRequest(path, { method, params, body, auth, retry: false });
    }
    clearTokens();
    onAuthFailure?.();
  }

  const payload = await parseJsonSafe(res);
  if (!res.ok || (payload && payload.success === false)) {
    throw toApiError(res, payload);
  }
  return payload ? payload.data : null;
}

export const api = {
  get: (path, params, opts) => apiRequest(path, { method: 'GET', params, ...opts }),
  post: (path, body, opts) => apiRequest(path, { method: 'POST', body, ...opts }),
  put: (path, body, opts) => apiRequest(path, { method: 'PUT', body, ...opts }),
  patch: (path, body, opts) => apiRequest(path, { method: 'PATCH', body, ...opts }),
  del: (path, opts) => apiRequest(path, { method: 'DELETE', ...opts }),
  uploadImage: (file) => {
    const formData = new FormData();
    formData.append('file', file);
    return apiRequest('/api/v1/admin/uploads/images', { method: 'POST', body: formData });
  },
};

export async function fetchAllPages(path, params = {}, pageSize = 50) {
  const items = [];
  let page = 0;
  while (true) {
    const data = await api.get(path, { ...params, page, size: pageSize });
    const content = data?.content || [];
    items.push(...content);
    if (!data || data.last || content.length === 0) break;
    page += 1;
  }
  return items;
}

const TOKEN_KEY = 'ethiotour_auth_tokens';

export function readTokens() {
  try {
    const raw = localStorage.getItem(TOKEN_KEY);
    return raw ? JSON.parse(raw) : null;
  } catch {
    return null;
  }
}

export function writeTokens(tokens) {
  try {
    if (!tokens) {
      localStorage.removeItem(TOKEN_KEY);
    } else {
      localStorage.setItem(TOKEN_KEY, JSON.stringify(tokens));
    }
  } catch {
    // Ignore storage errors
  }
}

export function clearTokens() {
  try {
    localStorage.removeItem(TOKEN_KEY);
  } catch {
    // Ignore storage errors
  }
}

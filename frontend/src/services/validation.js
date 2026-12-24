export const EMAIL_PATTERN = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
export const PASSWORD_PATTERN = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,100}$/;
export const SLUG_PATTERN = /^[A-Za-z0-9]+(?:-[A-Za-z0-9]+)*$/;
export const PHONE_PATTERN = /^\+?[0-9\s()-]{6,40}$/;

export const MAX_IMAGE_BYTES = 5 * 1024 * 1024;
export const ALLOWED_IMAGE_TYPES = ['image/jpeg', 'image/png', 'image/webp', 'image/gif'];

export function todayIso() {
  const now = new Date();
  const y = now.getFullYear();
  const m = String(now.getMonth() + 1).padStart(2, '0');
  const d = String(now.getDate()).padStart(2, '0');
  return `${y}-${m}-${d}`;
}

export function validateText(value, label, { required = true, min = 1, max } = {}) {
  const trimmed = String(value ?? '').trim();
  if (!trimmed) return required ? `${label} is required.` : '';
  if (trimmed.length < min) return `${label} must be at least ${min} characters.`;
  if (max && trimmed.length > max) return `${label} must not exceed ${max} characters.`;
  return '';
}

export function validateEmail(value) {
  const trimmed = String(value ?? '').trim();
  if (!trimmed) return 'Email is required.';
  if (trimmed.length > 255) return 'Email must not exceed 255 characters.';
  if (!EMAIL_PATTERN.test(trimmed)) return 'Please enter a valid email address.';
  return '';
}

export function validatePassword(value, label = 'Password') {
  if (!value) return `${label} is required.`;
  if (!PASSWORD_PATTERN.test(value)) {
    return `${label} must be 8–100 characters and include uppercase, lowercase, and a number.`;
  }
  return '';
}

export function validatePhone(value) {
  const trimmed = String(value ?? '').trim();
  if (!trimmed) return '';
  if (trimmed.length > 40) return 'Phone must not exceed 40 characters.';
  if (!PHONE_PATTERN.test(trimmed)) return 'Please enter a valid phone number.';
  return '';
}

export function validateSlug(slug, label = 'Slug') {
  const trimmed = String(slug ?? '').trim();
  if (!trimmed) return `${label} could not be generated; include letters or numbers in the name.`;
  if (trimmed.length > 150) return `${label} must not exceed 150 characters.`;
  if (!SLUG_PATTERN.test(trimmed)) return `${label} must contain only letters, numbers, and hyphens.`;
  return '';
}

export function validatePositiveNumber(value, label, { min = 0, max, integer = false } = {}) {
  if (value === '' || value === null || value === undefined) return `${label} is required.`;
  const num = Number(value);
  if (!Number.isFinite(num)) return `${label} must be a valid number.`;
  if (integer && !Number.isInteger(num)) return `${label} must be a whole number.`;
  if (num < min) return `${label} must be at least ${min}.`;
  if (max !== undefined && num > max) return `${label} must not exceed ${max}.`;
  return '';
}

export function validateDateRange(start, end, { startLabel = 'Start date', endLabel = 'End date', strict = false } = {}) {
  if (!start || !end) return '';
  const s = new Date(start);
  const e = new Date(end);
  if (Number.isNaN(s.getTime())) return `${startLabel} is invalid.`;
  if (Number.isNaN(e.getTime())) return `${endLabel} is invalid.`;
  if (strict ? e <= s : e < s) {
    return strict
      ? `${endLabel} must be after ${startLabel.toLowerCase()}.`
      : `${endLabel} must not be before ${startLabel.toLowerCase()}.`;
  }
  return '';
}

export function validateImageFile(file) {
  if (!file) return 'Image file is required.';
  if (!ALLOWED_IMAGE_TYPES.includes(file.type)) {
    return 'Only JPEG, PNG, WEBP, and GIF images are supported.';
  }
  if (file.size > MAX_IMAGE_BYTES) {
    return 'Image file must not exceed 5 MB.';
  }
  return '';
}

export function firstError(errors) {
  return errors.find(Boolean) || '';
}

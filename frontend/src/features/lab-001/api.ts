import type { Course, PriceCalculation, UserProfile, UserProfileForm } from "./types";

const BASE = "/api/lab-001";

async function request<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${BASE}${path}`, {
    ...init,
    headers: { "Content-Type": "application/json", ...init?.headers },
  });
  if (!response.ok) {
    throw new Error(`${init?.method ?? "GET"} ${path} failed with ${response.status}`);
  }
  return response.json() as Promise<T>;
}

export const lab001Api = {
  listUsers: () => request<UserProfile[]>(`/users`),

  signUp: (form: UserProfileForm) => request<UserProfile>(`/users`, { method: "POST", body: JSON.stringify(form) }),

  bulkImport: async (file: File) => {
    const body = new FormData();
    body.append("file", file);
    const response = await fetch(`${BASE}/users/bulk-import`, { method: "POST", body });
    if (!response.ok) {
      throw new Error(`POST /users/bulk-import failed with ${response.status}`);
    }
    return response.json() as Promise<{ imported: number }>;
  },

  getProfile: (userId: number) => request<UserProfile>(`/users/${userId}`),

  updateProfile: (userId: number, form: UserProfileForm) =>
    request<UserProfile>(`/users/${userId}`, { method: "PUT", body: JSON.stringify(form) }),

  getCourse: (courseId: number) => request<Course>(`/courses/${courseId}`),

  calculatePrice: (userId: number, courseId: number) =>
    request<PriceCalculation>(`/purchases/price-calculation`, {
      method: "POST",
      body: JSON.stringify({ userId, courseId }),
    }),
};

export function formatMoney(amount: number, currency: string) {
  return `${currency} ${amount.toLocaleString("en-US", { maximumFractionDigits: 2 })}`;
}

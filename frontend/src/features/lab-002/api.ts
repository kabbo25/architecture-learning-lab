import type { Job } from "./types";

const BASE = "/api/lab-002";

async function request<T>(path: string, init?: RequestInit): Promise<T> {
  const response = await fetch(`${BASE}${path}`, init);
  if (!response.ok) {
    throw new Error(`${init?.method ?? "GET"} ${path} failed with ${response.status}`);
  }
  return response.json() as Promise<T>;
}

export const lab002Api = {
  listJobs: () => request<Job[]>(`/jobs`),
  executeJob: (jobId: number) => request<Job>(`/jobs/${jobId}/execute`, { method: "POST" }),
  executeJobDirect: (jobId: number) => request<Job>(`/jobs/${jobId}/execute-direct`, { method: "POST" }),
  resetJob: (jobId: number) => request<Job>(`/jobs/${jobId}/reset`, { method: "POST" }),
};

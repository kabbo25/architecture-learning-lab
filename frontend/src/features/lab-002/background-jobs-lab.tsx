"use client";

import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { lab002Api } from "./api";

export function BackgroundJobsLab() {
  const queryClient = useQueryClient();
  const jobs = useQuery({ queryKey: ["lab-002", "jobs"], queryFn: lab002Api.listJobs });
  const execute = useMutation({
    mutationFn: (jobId: number) => lab002Api.executeJob(jobId),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: ["lab-002", "jobs"] }),
  });
  const executeDirect = useMutation({
    mutationFn: (jobId: number) => lab002Api.executeJobDirect(jobId),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: ["lab-002", "jobs"] }),
  });
  const reset = useMutation({
    mutationFn: (jobId: number) => lab002Api.resetJob(jobId),
    onSuccess: () => queryClient.invalidateQueries({ queryKey: ["lab-002", "jobs"] }),
  });
  const busy = execute.isPending || executeDirect.isPending || reset.isPending;
  const error = execute.error ?? executeDirect.error ?? reset.error;

  if (jobs.isPending) return <p className="text-muted-foreground">Loading jobs…</p>;
  if (jobs.isError) return <p className="text-destructive">Could not load jobs: {jobs.error.message}</p>;

  return (
    <Card>
      <CardHeader>
        <CardTitle>Background jobs</CardTitle>
      </CardHeader>
      <CardContent>
        <table className="w-full text-sm">
          <thead>
            <tr className="text-left text-muted-foreground">
              <th className="py-2">Job ID</th>
              <th>Type</th>
              <th>Status</th>
              <th />
            </tr>
          </thead>
          <tbody>
            {jobs.data.map((job) => (
              <tr key={job.jobId} data-testid={`job-${job.jobId}`}>
                <td className="py-2">{job.jobId}</td>
                <td>{job.type}</td>
                <td data-testid={`job-${job.jobId}-status`}>{job.status}</td>
                <td className="flex justify-end gap-2 py-1">
                  <Button size="sm" onClick={() => execute.mutate(job.jobId)} disabled={busy}>
                    Execute
                  </Button>
                  <Button size="sm" variant="outline" onClick={() => executeDirect.mutate(job.jobId)} disabled={busy}>
                    Direct call
                  </Button>
                  <Button size="sm" variant="outline" onClick={() => reset.mutate(job.jobId)} disabled={busy}>
                    Reset
                  </Button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
        {error && <p className="mt-2 text-sm text-destructive">{error.message}</p>}
      </CardContent>
    </Card>
  );
}

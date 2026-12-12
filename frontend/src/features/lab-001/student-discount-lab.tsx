"use client";

import { useQuery, useQueryClient } from "@tanstack/react-query";
import { useState } from "react";
import { Label } from "@/components/ui/label";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { lab001Api } from "./api";
import { CoursePurchase, useCalculation } from "./components/course-purchase";
import { BulkImportCard } from "./components/bulk-import-card";
import { ProfileForm } from "./components/profile-form";
import { SignUpForm } from "./components/sign-up-form";

const COURSE_ID = 1;

export function StudentDiscountLab() {
  const queryClient = useQueryClient();
  const calculation = useCalculation();
  const users = useQuery({
    queryKey: ["lab-001", "users"],
    queryFn: () => lab001Api.listUsers(),
  });
  const [selectedUserId, setSelectedUserId] = useState<number | null>(null);

  if (users.isPending) return <p className="text-muted-foreground">Loading users…</p>;
  if (users.isError) return <p className="text-destructive">Could not load users: {users.error.message}</p>;

  const userId = selectedUserId ?? users.data[0]?.userId ?? null;
  const userItems = users.data.map((u) => ({
    value: String(u.userId),
    label: `${u.userId} — ${u.name}`,
  }));

  function selectUser(id: number) {
    setSelectedUserId(id);
    calculation.reset();
  }

  return (
    <div className="grid gap-6">
      <div className="grid gap-1.5">
        <Label htmlFor="user">User</Label>
        <Select
          items={userItems}
          value={userId === null ? null : String(userId)}
          onValueChange={(v) => selectUser(Number(v))}
        >
          <SelectTrigger id="user" className="w-64" aria-label="User">
            <SelectValue />
          </SelectTrigger>
          <SelectContent>
            {userItems.map((u) => (
              <SelectItem key={u.value} value={u.value}>
                {u.label}
              </SelectItem>
            ))}
          </SelectContent>
        </Select>
      </div>

      <div className="grid gap-6 md:grid-cols-2">
        {userId !== null && (
          <>
            {/* A saved profile makes any previous price calculation stale. */}
            <ProfileForm
              userId={userId}
              onSaved={() => {
                calculation.reset();
                queryClient.invalidateQueries({
                  queryKey: ["lab-001", "users"],
                });
              }}
            />
            <CoursePurchase userId={userId} courseId={COURSE_ID} calculation={calculation} />
          </>
        )}
        <BulkImportCard onImported={() => queryClient.invalidateQueries({ queryKey: ["lab-001", "users"] })} />
        <SignUpForm
          onSignedUp={(created) => {
            queryClient.invalidateQueries({ queryKey: ["lab-001", "users"] });
            selectUser(created.userId);
          }}
        />
      </div>
    </div>
  );
}

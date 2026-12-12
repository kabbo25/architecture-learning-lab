"use client";

import { useMutation, useQuery, useQueryClient } from "@tanstack/react-query";
import { useEffect } from "react";
import { Controller, useForm, useWatch } from "react-hook-form";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { lab001Api } from "../api";
import type { Occupation, UserProfileForm } from "../types";

const occupations: { value: Occupation; label: string }[] = [
  { value: "STUDENT", label: "Student" },
  { value: "EMPLOYEE", label: "Employee" },
];

export function ProfileForm({ userId, onSaved }: { userId: number; onSaved: () => void }) {
  const queryClient = useQueryClient();
  const profile = useQuery({ queryKey: ["lab-001", "profile", userId], queryFn: () => lab001Api.getProfile(userId) });

  const form = useForm<UserProfileForm>({
    defaultValues: { name: "", occupation: "STUDENT", studentId: "" },
  });
  const occupation = useWatch({ control: form.control, name: "occupation" });

  useEffect(() => {
    if (profile.data) {
      form.reset({
        name: profile.data.name,
        occupation: profile.data.occupation,
        studentId: profile.data.studentId ?? "",
      });
    }
  }, [profile.data, form]);

  const save = useMutation({
    mutationFn: (values: UserProfileForm) =>
      lab001Api.updateProfile(userId, {
        name: values.name,
        occupation: values.occupation,
        // Send the Student ID only when Student is chosen.
        ...(values.occupation === "STUDENT" && { studentId: values.studentId }),
      }),
    onSuccess: (saved) => {
      queryClient.setQueryData(["lab-001", "profile", userId], saved);
      onSaved();
    },
  });

  if (profile.isPending) return <p className="text-muted-foreground">Loading profile…</p>;
  if (profile.isError) return <p className="text-destructive">Could not load profile: {profile.error.message}</p>;

  return (
    <Card>
      <CardHeader>
        <CardTitle>User profile</CardTitle>
      </CardHeader>
      <CardContent>
        <form className="grid gap-4" onSubmit={form.handleSubmit((values) => save.mutate(values))}>
          <div className="grid gap-1.5">
            <Label>User ID</Label>
            <p className="text-sm" data-testid="user-id">
              {profile.data.userId}
            </p>
          </div>

          <div className="grid gap-1.5">
            <Label htmlFor="name">Name</Label>
            <Input id="name" {...form.register("name", { required: "Name is required" })} />
            {form.formState.errors.name && (
              <p className="text-sm text-destructive">{form.formState.errors.name.message}</p>
            )}
          </div>

          <div className="grid gap-1.5">
            <Label htmlFor="occupation">Occupation</Label>
            <Controller
              control={form.control}
              name="occupation"
              render={({ field }) => (
                <Select
                  items={occupations}
                  value={field.value}
                  onValueChange={(value) => field.onChange(value as Occupation)}
                >
                  <SelectTrigger id="occupation" className="w-48" aria-label="Occupation">
                    <SelectValue />
                  </SelectTrigger>
                  <SelectContent>
                    {occupations.map((o) => (
                      <SelectItem key={o.value} value={o.value}>
                        {o.label}
                      </SelectItem>
                    ))}
                  </SelectContent>
                </Select>
              )}
            />
          </div>

          {occupation === "STUDENT" && (
            <div className="grid gap-1.5">
              <Label htmlFor="studentId">Student ID</Label>
              <Input id="studentId" className="w-48" {...form.register("studentId")} />
            </div>
          )}

          <div className="flex items-center gap-3">
            <Button type="submit" disabled={save.isPending}>
              {save.isPending ? "Saving…" : "Save profile"}
            </Button>
            {save.isSuccess && <span className="text-sm text-muted-foreground">Profile saved</span>}
            {save.isError && <span className="text-sm text-destructive">{save.error.message}</span>}
          </div>
        </form>
      </CardContent>
    </Card>
  );
}

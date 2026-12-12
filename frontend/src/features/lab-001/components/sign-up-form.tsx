"use client";

import { useMutation } from "@tanstack/react-query";
import { Controller, useForm, useWatch } from "react-hook-form";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select";
import { lab001Api } from "../api";
import type { Occupation, UserProfile, UserProfileForm } from "../types";

const occupations: { value: Occupation; label: string }[] = [
  { value: "STUDENT", label: "Student" },
  { value: "EMPLOYEE", label: "Employee" },
];

export function SignUpForm({ onSignedUp }: { onSignedUp: (user: UserProfile) => void }) {
  const form = useForm<UserProfileForm>({
    defaultValues: { name: "", occupation: "STUDENT", studentId: "" },
  });
  const occupation = useWatch({ control: form.control, name: "occupation" });

  const signUp = useMutation({
    mutationFn: (values: UserProfileForm) =>
      lab001Api.signUp({
        name: values.name,
        occupation: values.occupation,
        // Send the Student ID only when Student is chosen.
        ...(values.occupation === "STUDENT" && { studentId: values.studentId }),
      }),
    onSuccess: (created) => {
      form.reset();
      onSignedUp(created);
    },
  });

  return (
    <Card>
      <CardHeader>
        <CardTitle>Sign up</CardTitle>
      </CardHeader>
      <CardContent>
        <form className="grid gap-4" onSubmit={form.handleSubmit((values) => signUp.mutate(values))}>
          <div className="grid gap-1.5">
            <Label htmlFor="signup-name">Name</Label>
            <Input id="signup-name" {...form.register("name", { required: "Name is required" })} />
            {form.formState.errors.name && (
              <p className="text-sm text-destructive">{form.formState.errors.name.message}</p>
            )}
          </div>

          <div className="grid gap-1.5">
            <Label htmlFor="signup-occupation">Occupation</Label>
            <Controller
              control={form.control}
              name="occupation"
              render={({ field }) => (
                <Select
                  items={occupations}
                  value={field.value}
                  onValueChange={(value) => field.onChange(value as Occupation)}
                >
                  <SelectTrigger id="signup-occupation" className="w-48" aria-label="Sign-up occupation">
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
              <Label htmlFor="signup-student-id">Sign-up Student ID</Label>
              <Input id="signup-student-id" className="w-48" {...form.register("studentId")} />
            </div>
          )}

          <div className="flex items-center gap-3">
            <Button type="submit" disabled={signUp.isPending}>
              {signUp.isPending ? "Signing up…" : "Sign up"}
            </Button>
            {signUp.isError && <span className="text-sm text-destructive">{signUp.error.message}</span>}
          </div>
        </form>
      </CardContent>
    </Card>
  );
}

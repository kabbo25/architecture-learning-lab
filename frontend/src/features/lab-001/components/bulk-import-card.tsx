"use client";

import { useMutation } from "@tanstack/react-query";
import { useState } from "react";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import { lab001Api } from "../api";

export function BulkImportCard({ onImported }: { onImported: () => void }) {
  const [file, setFile] = useState<File | null>(null);

  const bulkImport = useMutation({
    mutationFn: (selected: File) => lab001Api.bulkImport(selected),
    onSuccess: onImported,
  });

  return (
    <Card>
      <CardHeader>
        <CardTitle>Bulk student import</CardTitle>
      </CardHeader>
      <CardContent className="grid gap-4">
        <div className="grid gap-1.5">
          <Label htmlFor="bulk-file">Excel file (Name, Occupation, Student ID)</Label>
          <Input id="bulk-file" type="file" accept=".xlsx" onChange={(e) => setFile(e.target.files?.[0] ?? null)} />
        </div>
        <div className="flex items-center gap-3">
          <Button onClick={() => file && bulkImport.mutate(file)} disabled={!file || bulkImport.isPending}>
            {bulkImport.isPending ? "Importing…" : "Import"}
          </Button>
          {bulkImport.isSuccess && (
            <span className="text-sm text-muted-foreground">Imported {bulkImport.data.imported} profiles</span>
          )}
          {bulkImport.isError && <span className="text-sm text-destructive">{bulkImport.error.message}</span>}
        </div>
      </CardContent>
    </Card>
  );
}

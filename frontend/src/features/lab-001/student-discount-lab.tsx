"use client";

import { CoursePurchase, useCalculation } from "./components/course-purchase";
import { ProfileForm } from "./components/profile-form";

const USER_ID = 101;
const COURSE_ID = 1;

export function StudentDiscountLab() {
  const calculation = useCalculation();

  return (
    <div className="grid gap-6 md:grid-cols-2">
      {/* A saved profile makes any previous price calculation stale. */}
      <ProfileForm userId={USER_ID} onSaved={() => calculation.reset()} />
      <CoursePurchase userId={USER_ID} courseId={COURSE_ID} calculation={calculation} />
    </div>
  );
}

export type Lab = {
  id: string;
  title: string;
  summary: string;
  href: string;
};

// Add new labs to the end of this list.
export const labs: Lab[] = [
  {
    id: "LAB-001",
    title: "Student Discount Bug",
    summary: "Former students continue receiving student discounts after changing their occupation.",
    href: "/labs/lab-001",
  },
];

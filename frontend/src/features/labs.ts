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
  {
    id: "LAB-002",
    title: "Background Job Processing",
    summary: "Software Framework Design, Lesson 01: jobs from different developers are tracked in the database.",
    href: "/labs/lab-002",
  },
  {
    id: "LAB-003",
    title: "Payment Processing Framework",
    summary: "Software Framework Design, Lesson 02: payment providers treat invalid amounts differently.",
    href: "/labs/lab-003",
  },
];

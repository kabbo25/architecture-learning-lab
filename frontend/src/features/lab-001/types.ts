export type Occupation = "STUDENT" | "EMPLOYEE";

export type UserProfile = {
  userId: number;
  name: string;
  occupation: Occupation;
  studentId: string | null;
};

export type UserProfileForm = {
  name: string;
  occupation: Occupation;
  studentId?: string;
};

export type Course = {
  courseId: number;
  title: string;
  price: number;
  currency: string;
};

export type PriceCalculation = {
  userId: number;
  courseId: number;
  currency: string;
  originalPrice: number;
  discount: number;
  payableAmount: number;
};

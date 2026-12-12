export type Provider = "bkash" | "stripe" | "paypal";

export type Currency = "BDT" | "USD";

export type PaymentResult = {
  status: "ACCEPTED" | "REJECTED";
  message: string;
};

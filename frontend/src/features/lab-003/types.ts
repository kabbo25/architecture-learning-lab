export type Provider = "bkash" | "stripe" | "paypal";

export type PaymentResult = {
  status: "ACCEPTED" | "REJECTED";
  message: string;
};

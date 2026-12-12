package dev.archlab.lab003.domain;

public record PaymentResult(Status status, String message) {

    public enum Status { ACCEPTED, REJECTED }

    public static PaymentResult accepted(String message) {
        return new PaymentResult(Status.ACCEPTED, message);
    }

    public static PaymentResult rejected(String message) {
        return new PaymentResult(Status.REJECTED, message);
    }
}

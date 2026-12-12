package dev.archlab.lab001.user;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserProfileRequest(
        @NotBlank @Size(max = 100) String name,
        @NotNull Occupation occupation,
        @Size(max = 20) String studentId
) {

    @AssertTrue(message = "Student ID is required for a student")
    public boolean isStudentIdProvidedForStudent() {
        return occupation != Occupation.STUDENT || (studentId != null && !studentId.isBlank());
    }
}

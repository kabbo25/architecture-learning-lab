package dev.archlab.lab001.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserProfileRequest(
        @NotBlank @Size(max = 100) String name,
        @NotNull Occupation occupation,
        @Size(max = 20) String studentId
) {
}

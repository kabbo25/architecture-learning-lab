package dev.archlab.lab001.user;

public record UserProfileResponse(Long userId, String name, Occupation occupation, String studentId) {

    static UserProfileResponse from(UserProfile profile) {
        return new UserProfileResponse(
                profile.getUserId(), profile.getName(), profile.getOccupation(), profile.getStudentId());
    }
}

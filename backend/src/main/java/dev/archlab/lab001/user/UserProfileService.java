package dev.archlab.lab001.user;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;

    public UserProfileService(UserProfileRepository userProfileRepository) {
        this.userProfileRepository = userProfileRepository;
    }

    @Transactional(readOnly = true)
    public UserProfileResponse getProfile(Long userId) {
        return UserProfileResponse.from(findProfile(userId));
    }

    @Transactional(readOnly = true)
    public List<UserProfileResponse> listProfiles() {
        return userProfileRepository.findAllByOrderByUserIdAsc().stream()
                .map(UserProfileResponse::from)
                .toList();
    }

    /** Business rule: a student must have a Student ID. Shared by update, sign-up and bulk import. */
    public void requireStudentIdForStudent(Occupation occupation, String studentId) {
        if (occupation == Occupation.STUDENT && (studentId == null || studentId.isBlank())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student ID is required for a student");
        }
    }

    @Transactional
    public UserProfileResponse signUp(SignUpRequest request) {
        requireStudentIdForStudent(request.occupation(), request.studentId());
        long nextUserId = userProfileRepository.findTopByOrderByUserIdDesc()
                .map(last -> last.getUserId() + 1)
                .orElse(1L);
        UserProfile profile = new UserProfile(nextUserId, request.name(), request.occupation(), request.studentId());
        return UserProfileResponse.from(userProfileRepository.save(profile));
    }

    @Transactional
    public UserProfileResponse updateProfile(Long userId, UserProfileRequest request) {
        requireStudentIdForStudent(request.occupation(), request.studentId());
        UserProfile profile = findProfile(userId);
        profile.setName(request.name());
        profile.setOccupation(request.occupation());
        profile.setStudentId(request.studentId());
        return UserProfileResponse.from(profile);
    }

    public UserProfile findProfile(Long userId) {
        return userProfileRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User " + userId + " not found"));
    }
}

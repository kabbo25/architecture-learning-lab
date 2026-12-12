package dev.archlab.lab001.user;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/lab-001/users")
public class UserProfileController {

    private final UserProfileService userProfileService;
    private final BulkImportService bulkImportService;

    public UserProfileController(UserProfileService userProfileService, BulkImportService bulkImportService) {
        this.userProfileService = userProfileService;
        this.bulkImportService = bulkImportService;
    }

    @GetMapping
    public List<UserProfileResponse> listProfiles() {
        return userProfileService.listProfiles();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserProfileResponse signUp(@Valid @RequestBody SignUpRequest request) {
        return userProfileService.signUp(request);
    }

    @PostMapping("/bulk-import")
    public BulkImportResponse bulkImport(@RequestParam("file") MultipartFile file) {
        return bulkImportService.importProfiles(file);
    }

    @GetMapping("/{userId}")
    public UserProfileResponse getProfile(@PathVariable Long userId) {
        return userProfileService.getProfile(userId);
    }

    @PutMapping("/{userId}")
    public UserProfileResponse updateProfile(@PathVariable Long userId,
                                             @Valid @RequestBody UserProfileRequest request) {
        return userProfileService.updateProfile(userId, request);
    }
}

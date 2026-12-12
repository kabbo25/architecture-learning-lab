package dev.archlab.lab001.purchase;

import dev.archlab.lab001.course.Course;
import dev.archlab.lab001.course.CourseService;
import dev.archlab.lab001.user.Occupation;
import dev.archlab.lab001.user.UserProfile;
import dev.archlab.lab001.user.UserProfileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PriceCalculationService {

    private static final BigDecimal STUDENT_DISCOUNT_RATE = new BigDecimal("0.20");

    private final UserProfileService userProfileService;
    private final CourseService courseService;

    public PriceCalculationService(UserProfileService userProfileService, CourseService courseService) {
        this.userProfileService = userProfileService;
        this.courseService = courseService;
    }

    @Transactional(readOnly = true)
    public PriceCalculationResponse calculate(PriceCalculationRequest request) {
        UserProfile user = userProfileService.findProfile(request.userId());
        Course course = courseService.findCourse(request.courseId());

        BigDecimal originalPrice = course.getPrice();
        BigDecimal discount = BigDecimal.ZERO;
        if (isStudent(user)) {
            discount = originalPrice.multiply(STUDENT_DISCOUNT_RATE);
        }
        discount = discount.setScale(2, RoundingMode.HALF_UP);

        return new PriceCalculationResponse(
                user.getUserId(),
                course.getCourseId(),
                course.getCurrency(),
                originalPrice,
                discount,
                originalPrice.subtract(discount));
    }

    private boolean isStudent(UserProfile user) {
        return user.getOccupation() == Occupation.STUDENT;
    }
}

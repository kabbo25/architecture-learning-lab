package dev.archlab.lab001.course;

import java.math.BigDecimal;

public record CourseResponse(Long courseId, String title, BigDecimal price, String currency) {

    static CourseResponse from(Course course) {
        return new CourseResponse(course.getCourseId(), course.getTitle(), course.getPrice(), course.getCurrency());
    }
}

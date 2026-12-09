package dev.archlab.lab001;

import dev.archlab.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * LAB-001 business rules: a 20% discount is given exclusively to students.
 * Runs against a real PostgreSQL (Testcontainers) migrated by Liquibase.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@DisplayName("LAB-001 Student discount")
class StudentDiscountTests {

    private static final String RAHIM = "/api/lab-001/users/101";
    private static final String CALCULATE = "/api/lab-001/purchases/price-calculation";
    private static final String RAHIM_BUYS_COURSE_1 = """
            { "userId": 101, "courseId": 1 }""";

    @Autowired
    MockMvc mockMvc;

    @BeforeEach
    void rahimStartsAsAStudent() throws Exception {
        saveRahim("""
                { "name": "Rahim", "occupation": "STUDENT", "studentId": "ST-101" }""");
    }

    @Test
    @DisplayName("Rahim's profile shows him as a student with student ID ST-101")
    void seededProfile() throws Exception {
        mockMvc.perform(get(RAHIM))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rahim"))
                .andExpect(jsonPath("$.occupation").value("STUDENT"))
                .andExpect(jsonPath("$.studentId").value("ST-101"));
    }

    @Test
    @DisplayName("The course costs BDT 1,000")
    void coursePrice() throws Exception {
        mockMvc.perform(get("/api/lab-001/courses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(1000.00))
                .andExpect(jsonPath("$.currency").value("BDT"));
    }

    @Test
    @DisplayName("A student pays BDT 800 after a BDT 200 student discount")
    void studentGetsDiscount() throws Exception {
        mockMvc.perform(post(CALCULATE).contentType(MediaType.APPLICATION_JSON).content(RAHIM_BUYS_COURSE_1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.originalPrice").value(1000.00))
                .andExpect(jsonPath("$.discount").value(200.00))
                .andExpect(jsonPath("$.payableAmount").value(800.00));
    }

    @Test
    @DisplayName("A previously entered student ID stays stored after occupation changes to Employee")
    void studentIdIsKept() throws Exception {
        saveRahim("""
                { "name": "Rahim", "occupation": "EMPLOYEE", "studentId": "ST-101" }""");

        mockMvc.perform(get(RAHIM))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.occupation").value("EMPLOYEE"))
                .andExpect(jsonPath("$.studentId").value("ST-101"));
    }

    @Test
    @DisplayName("Bug ticket: a former student who is now an Employee pays the full BDT 1,000")
    void formerStudentPaysFullPrice() throws Exception {
        // Same request the profile page sends after switching Occupation to Employee and saving.
        saveRahim("""
                { "name": "Rahim", "occupation": "EMPLOYEE", "studentId": "ST-101" }""");

        mockMvc.perform(post(CALCULATE).contentType(MediaType.APPLICATION_JSON).content(RAHIM_BUYS_COURSE_1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.originalPrice").value(1000.00))
                .andExpect(jsonPath("$.discount").value(0.00))
                .andExpect(jsonPath("$.payableAmount").value(1000.00));
    }

    @Test
    @DisplayName("A profile without an occupation is rejected")
    void occupationIsRequired() throws Exception {
        mockMvc.perform(put(RAHIM).contentType(MediaType.APPLICATION_JSON).content("""
                        { "name": "Rahim", "studentId": "ST-101" }"""))
                .andExpect(status().isBadRequest());
    }

    private void saveRahim(String body) throws Exception {
        mockMvc.perform(put(RAHIM).contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk());
    }
}

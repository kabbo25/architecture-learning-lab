package dev.archlab.lab001.user;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class BulkImportService {

    private final UserProfileRepository userProfileRepository;
    private final UserProfileService userProfileService;
    private final DataFormatter formatter = new DataFormatter();

    public BulkImportService(UserProfileRepository userProfileRepository, UserProfileService userProfileService) {
        this.userProfileRepository = userProfileRepository;
        this.userProfileService = userProfileService;
    }

    /** Imports rows of: Name | Occupation | Student ID (first row is the header). */
    @Transactional
    public BulkImportResponse importProfiles(MultipartFile file) {
        long nextUserId = userProfileRepository.findTopByOrderByUserIdDesc()
                .map(last -> last.getUserId() + 1)
                .orElse(1L);

        List<UserProfile> profiles = new ArrayList<>();
        try (InputStream in = file.getInputStream(); Workbook workbook = WorkbookFactory.create(in)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                String name = cell(row, 0);
                if (name == null) {
                    continue;
                }
                Occupation occupation = Occupation.valueOf(cell(row, 1).toUpperCase());
                String studentId = cell(row, 2);
                try {
                    userProfileService.requireStudentIdForStudent(occupation, studentId);
                } catch (ResponseStatusException e) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Row " + (i + 1) + ": " + e.getReason());
                }
                profiles.add(new UserProfile(nextUserId++, name, occupation, studentId));
            }
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Could not read the uploaded Excel file");
        }

        userProfileRepository.saveAll(profiles);
        return new BulkImportResponse(profiles.size());
    }

    private String cell(Row row, int index) {
        String value = row.getCell(index) == null ? "" : formatter.formatCellValue(row.getCell(index)).trim();
        return value.isEmpty() ? null : value;
    }
}

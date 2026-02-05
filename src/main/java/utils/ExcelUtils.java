

package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    // Adjust paths if your filenames differ. These work with: src/test/resources/testdata.xlsx
    private static final Path INPUT_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "test", "resources", "testdata.xlsx");

    private static final Path CREDS_PATH = Paths.get(
            System.getProperty("user.dir"), "src", "test", "resources", "generated_creds.xlsx");

    /**
     * Reads the entire sheet as a 2D Object array, ignoring the header row.
     * If the requested sheet is not found, falls back to the first sheet.
     */
    public static Object[][] getTestData(String sheetName) throws IOException {
        if (!Files.exists(INPUT_PATH)) {
            throw new IOException("Input workbook not found: " + INPUT_PATH.toAbsolutePath());
        }

        try (FileInputStream fis = new FileInputStream(INPUT_PATH.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("[ExcelUtils] Sheet '" + sheetName + "' not found. Using first sheet.");
                sheet = wb.getSheetAt(0);
            }

            int lastRow = sheet.getLastRowNum(); // 0-based
            if (lastRow < 1) {
                throw new IllegalStateException("No data rows found in sheet '" + sheet.getSheetName()
                        + "'. Need header + at least one data row.");
            }

            Row header = sheet.getRow(0);
            if (header == null) {
                throw new IllegalStateException("Header row (row 1) is missing in sheet '" + sheet.getSheetName() + "'.");
            }

            int colCount = header.getLastCellNum(); // number of cells in header
            Object[][] data = new Object[lastRow][colCount];
            DataFormatter fmt = new DataFormatter();

            // Start from row 1 (the second physical row), as row 0 is header
            for (int i = 1; i <= lastRow; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = (row != null)
                            ? row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)
                            : null;
                    String val = (cell == null) ? "" : fmt.formatCellValue(cell);
                    data[i - 1][j] = val; // store as String for stability
                }
            }
            return data;
        }
    }

    /**
     * Writes the latest credentials to a simple workbook: generated_creds.xlsx
     * Overwrites the file each time (single-row sheet named "Creds").
     */
    public static void writeCredentials(String email, String password) throws IOException {
        if (email == null || password == null) {
            throw new IllegalArgumentException("Email or Password cannot be null.");
        }

        // Ensure parent folders exist
        Files.createDirectories(CREDS_PATH.getParent());

        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("Creds");
            Row row = sheet.createRow(0);
            row.createCell(0, CellType.STRING).setCellValue(email);
            row.createCell(1, CellType.STRING).setCellValue(password);

            try (FileOutputStream fos = new FileOutputStream(CREDS_PATH.toFile())) {
                wb.write(fos);
            }
        }
    }

    /**
     * Reads back the credentials from generated_creds.xlsx (sheet "Creds", row 1).
     */
    public static String[] readGeneratedCredentials() throws IOException {
        if (!Files.exists(CREDS_PATH)) {
            throw new IOException("Generated credentials file not found: " + CREDS_PATH.toAbsolutePath());
        }

        try (FileInputStream fis = new FileInputStream(CREDS_PATH.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet("Creds");
            if (sheet == null) {
                // Be forgiving: use first sheet if "Creds" missing
                sheet = wb.getSheetAt(0);
            }

            Row row = sheet.getRow(0);
            if (row == null) {
                throw new IllegalStateException("No credentials row found in " + CREDS_PATH.getFileName());
            }

            DataFormatter fmt = new DataFormatter();
            String email = fmt.formatCellValue(row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
            String password = fmt.formatCellValue(row.getCell(1, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();

            if (email.isEmpty() || password.isEmpty()) {
                throw new IllegalStateException("Email/Password cells are empty in " + CREDS_PATH.getFileName());
            }
            return new String[]{ email, password };
        }
    }

    /**
     * Helper focused on your ZIP flow: reads Sheet1 → A2 as ZIP.
     * Uses DataFormatter (avoids "12345.0") and returns only digits.
     */
    public static String getZipFromSheet() throws IOException {
        if (!Files.exists(INPUT_PATH)) {
            throw new IOException("Input workbook not found: " + INPUT_PATH.toAbsolutePath());
        }

        try (FileInputStream fis = new FileInputStream(INPUT_PATH.toFile());
             Workbook wb = new XSSFWorkbook(fis)) {

            Sheet sheet = wb.getSheet("Sheet1");     // your file's actual sheet
            if (sheet == null) sheet = wb.getSheetAt(0);

            Row row = sheet.getRow(1);               // A2 (row index 1)
            if (row == null) {
                throw new IllegalStateException("Row 2 missing in sheet '" + sheet.getSheetName() + "'.");
            }

            DataFormatter fmt = new DataFormatter();
            String raw = fmt.formatCellValue(row.getCell(0, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK)).trim();
            if (raw.isEmpty()) {
                throw new IllegalStateException("ZipCode cell (A2) is empty.");
            }

            // Keep only digits (handles excel numeric formatting)
            String digits = raw.replaceAll("\\D+", "");
            if (digits.isEmpty()) {
                throw new IllegalStateException("ZipCode contains no digits: " + raw);
            }

            // Your sample ZIP is 6 digits (504208); keep full value
            return digits;
        }
    }
}

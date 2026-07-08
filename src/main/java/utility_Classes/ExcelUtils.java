package utility_Classes;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {
	private Workbook workbook;
    private Sheet sheet;

    // Constructor opens the file and loads the sheet into memory immediately
    public ExcelUtils(String filePath, String sheetName) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            this.workbook = WorkbookFactory.create(fis);
            this.sheet = this.workbook.getSheet(sheetName);
            if (this.sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in: " + filePath);
            }
        }
    }

    // Safely reads any cell type and returns it as a string
    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) return "";
            
            Cell cell = row.getCell(colNum);
            if (cell == null) return "";

            return new DataFormatter().formatCellValue(cell);
        } catch (Exception e) {
            return "";
        }
    }

    // Dynamic row calculation
    public int getRowCount() {
        return (sheet == null) ? 0 : sheet.getLastRowNum() + 1;
    }

    // Dynamic column calculation based on header row
    public int getColumnCount() {
        if (sheet == null || sheet.getRow(0) == null) return 0;
        return sheet.getRow(0).getLastCellNum();
    }

    // Closes the workbook memory asset cleanly
    public void close() throws IOException {
        if (workbook != null) {
            workbook.close();
        }
    }
}

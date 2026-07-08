package testData;

import java.io.IOException;
import org.testng.annotations.DataProvider;
import utility_Classes.ExcelUtils;

public class ExcelDataProvider {

	@DataProvider(name = "excelData")
    public Object[][] getExcelData() throws IOException {
        String excelPath = System.getProperty("user.dir") + "/src/main/resources/TestData/OrangeHRMData.xlsx";
        
        // Initialize utility instance
        ExcelUtils excel = new ExcelUtils(excelPath, "Sheet1");

        int totalRows = excel.getRowCount();       // Sees 2 total rows (Header + Data)
        int totalCols = excel.getColumnCount();    // Sees 2 columns (A and B)
        int testRows = totalRows - 1;              // Total rows to process is 1 (excluding header)

        // The DataProvider array should only hold 1 row of test data
        Object[][] data = new Object[testRows][totalCols];

        // Fill data matrix 
        for (int i = 0; i < testRows; i++) {
            for (int j = 0; j < totalCols; j++) {
                // i + 1 translates array index 0 to Excel row index 1 (which is Row 2)
                data[i][j] = excel.getCellData(i + 1, j); 
            }
        }

        excel.close(); // Release workbook reference safely
        return data;
    }
	
}

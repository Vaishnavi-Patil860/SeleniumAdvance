package DataProvider;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.*;

public class ConsecutiveFromExcel {

    Workbook workbook;
    Sheet sheet;

    int previous = -1;   // simple variable

    // Before execution
    @BeforeClass
    public void openExcel() throws IOException {
        FileInputStream fis =
                new FileInputStream("C:\\users\\91876\\OneDrive\\Documents\\SeleniumExcel\\sheet3.xlsx");

        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheetAt(0);

        System.out.println("After removing consecutive duplicates:");
    }

    // DataProvider
    @DataProvider(name = "numbers")
    public Object[][] getNumbers() {

        int rows = sheet.getLastRowNum();
        Object[][] data = new Object[rows][1];

        for (int i = 1; i <= rows; i++) {
            data[i - 1][0] =
                (int) sheet.getRow(i).getCell(0).getNumericCellValue();
        }
        return data;
    }

    // Test Method
    @Test(dataProvider = "numbers")
    public void removeDuplicate(int num) {

        if (num != previous) {
            System.out.println(num);
        }
        previous = num;
    }

    // 🔹 After execution
    @AfterClass
    public void closeExcel() throws IOException {
        workbook.close();
        System.out.println("Excel closed");
    }
}


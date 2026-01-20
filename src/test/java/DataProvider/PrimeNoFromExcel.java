package DataProvider;


	import java.io.FileInputStream;
	import java.io.IOException;

	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.testng.annotations.*;

	public class PrimeNoFromExcel {

	    Workbook workbook;
	    Sheet sheet;

	    // 🔹 Precondition
	    @BeforeClass
	    public void setup() throws IOException {
	        FileInputStream fis = new FileInputStream(
	                "C:\\users\\91876\\OneDrive\\Documents\\SeleniumExcel\\sheet1.xlsx");

	        workbook = new XSSFWorkbook(fis);
	        sheet = workbook.getSheetAt(0);

	        System.out.println("Excel loaded successfully");
	    }

	    // 🔹 DataProvider
	    @DataProvider(name = "excelData")
	    public Object[][] getData() {

	        int rows = sheet.getLastRowNum();
	        Object[][] data = new Object[rows][1];

	        for (int i = 1; i <= rows; i++) {
	            data[i - 1][0] =
	                    (int) sheet.getRow(i).getCell(0).getNumericCellValue();
	        }
	        return data;
	    }

	    // 🔹 Test Method
	    @Test(dataProvider = "excelData")
	    public void displayPrimeNumbers(int number) {

	        if (isPrime(number)) {
	            System.out.println("Prime number: " + number);
	        }
	    }

	    // 🔹 Prime Logic
	    public boolean isPrime(int num) {

	        if (num <= 1)
	            return false;

	        for (int i = 2; i <= Math.sqrt(num); i++) {
	            if (num % i == 0)
	                return false;
	        }
	        return true;
	    }

	    // 🔹 Postcondition
	    @AfterClass
	    public void closeExcel() throws IOException {
	        workbook.close();
	        System.out.println("Excel closed");
	    }
	}




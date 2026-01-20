package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadFromExcelFile  {

	    @Test(enabled=false)
	    public void readSingleData() throws IOException {

	        FileInputStream fis =
	                new FileInputStream("C:\\Users\\91876\\Downloads\\SeleniumBook.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet1");

	        String username = sh.getRow(0).getCell(0).toString();
	        String password = sh.getRow(0).getCell(1).toString();

	        System.out.println(username);
	        System.out.println(password);


	    }

	    @Test
	    public void readMultipleData() throws EncryptedDocumentException, IOException {

	        FileInputStream fis =
	                new FileInputStream("C:\\Users\\91876\\Downloads\\SeleniumBook.xlsx");
	       

	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet1");

	        int rows = sh.getPhysicalNumberOfRows();
	        int columns = sh.getRow(0).getPhysicalNumberOfCells();

	        String[][] data = new String[rows][columns];

	        System.out.println(rows + " ==== " + columns);

	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < columns; j++) {
	                data[i][j] = sh.getRow(i).getCell(j).toString();
	            }
	        }

	        for (int i = 0; i < rows; i++) {
	            for (int j = 0; j < columns; j++) {
	                System.out.print(data[i][j] + "  ");
	            }
	            System.out.println("");
	        }

	      
	    }

		public static Object getData(String string, String string2, int i, int j) {
			// TODO Auto-generated method stub
			return null;
		}
	}

package DDT;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


	public class oddeven {
	    public static void main(String[] args) throws Exception {

	        FileInputStream fis = new FileInputStream("src/test/resources/Book2.xlsx");

	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Login");

	        int row =  sh.getPhysicalNumberOfRows();
	        int coln = sh.getRow(0).getPhysicalNumberOfCells();

	        System.out.println("Row : " + row);
	        System.out.println("Columns : " + coln);

	        for (int i = 0; i < row; i++) {
	            for (int j = 0; j < coln; j++) {

	                String data = sh.getRow(i).getCell(j).toString();
	                System.out.print(data + "");
	            }
	            System.out.println();
	        }

	        wb.close();
	        fis.close();
	        
	        
	    }
	}

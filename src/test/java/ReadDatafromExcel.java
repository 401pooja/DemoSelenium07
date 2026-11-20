import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDatafromExcel {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis1 = new FileInputStream("./src/test/resources/Book1.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("Book1");
		Row r =sh.getRow(1);
		String prodname=r.getCell(4).getStringCellValue();
		System.out.println(prodname);
		
		}
		
	}



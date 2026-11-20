package GenericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String toReadDataFronExcel(String shettname,int rowno,int cellno) throws Throwable
	{
		FileInputStream fis1=new FileInputStream("./src/test/resources/Book1.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		String data=wb.getSheet(shettname).getRow(rowno).getCell(cellno).getStringCellValue();
		return data;
	}

	public String toReadDataFromExcelFile(String string, int i, int j) {
		// TODO Auto-generated method stub
		return null;
	}

}

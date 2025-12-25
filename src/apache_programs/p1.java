package apache_programs; //24/12/2021 excel to eclipse

import java.io.FileInputStream;
import java.io.FileNotFoundException;


public class p1 {

	public static void main(String[] args) throws Throwable {
		
		FileInputStream f=new FileInputStream("./data/excel.xlsx");
		workbook book = workbookFactory.create(f);
	   String d = book.getsheet("sheet1").getRow(1).getCell(0).getStringcellvalue();
	   System.out.println(d);
	   
	   
	}

}

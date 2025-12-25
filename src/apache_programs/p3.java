package apache_programs; //24/12/2021 excel to eclipse

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;


public class p3{

	public static void main(String[] args) throws Throwable {
		
		FileInputStream f=new FileInputStream("./data/excel.xlsx");
		
		workbook book = workbookFactory.create(f);
	    book.getsheet("sheet1").createRow(20).createCell(0).setcellvalue("deepa Sannidhi");
	   FileOutputStream f1 = new FileOutputStream("./data/excel.xlsx");
	   book.write(f1);
	   
	   
	} 

}

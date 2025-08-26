package cc.altius.base;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataExcelFile {
//    public static workbook;
//	public static void main(String[] args) {
//	
//		try {
//    //we need to read excel
//	FileInputStream file=new FileInputStream("excle file path");
//	
//	//Ms excel file
//	workbook =new XSSFWorkbook(file);
//	}catch(Exception e) {
//		
//		e.printStackTrace();//line numbers in your code where the error occurred.
//	}
//		//need to move into sheet 
//		XSSFSheet sheet =workbook.getsheet("sheet name");
//		
//		int row=sheet.getLastRowNum();//If your sheet has data in rows 0, 1, 2, and 3 → getLastRowNum() returns 3
//		
//		System.out.println(row);
//		int column=sheet.getRow(0).getLastCellNum();
//		//getRow(0): fetch the 1st row of excel sheet
//		//row 1 contain:username, password..
//		//getLastCellNum():This returns the total number of cells (columns) in that row.
//		
//		System.out.println(column);
//		String data [][]=new String[row][column];
//		for(int i=0; i<row;i++) {
//			
//			for(int j=0;j<column;j++) {
//				
//				
//				data[i][j]=sheet.getRow(i+1).getCell(j).toString();//Row 0 usually contains headers (like Username, Password),
//				//so actual data starts from row 1.
//
//                System.out.println(data+"    ");
//			}
//			
//			System.out.println();
//			
//		}
//		return data;
//		
//	}

}

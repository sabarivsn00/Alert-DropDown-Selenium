package FileOperator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class Excel {
	public static void main(String[] args) throws IOException {
		File A = new File("C:\\Users\\Santhiyasan\\eclipse-workspace\\Maven_Sabari\\target\\New XLSX Worksheet.xlsx");
		FileOutputStream B = new FileOutputStream(A);
		HSSFWorkbook C = new HSSFWorkbook();// Access the workbook
		HSSFSheet D = C.createSheet("Employees");// Access the Sheet in the workbook & rename it
		HSSFRow E = D.createRow(0);// Access Row in the sheet
		HSSFCell F = E.createCell(0);// Access Cell in the Sheet
		F.setCellValue("Gopi");
		List<String> G = new ArrayList<>();
		G.add("Malli");
		G.add("Lakshmi");
		G.add("Ashok");
		G.add("Silambu");
		G.add("NNR");
		G.add("Uday");
		for (int i = 0; i < G.size(); i++) {
			HSSFRow H = D.createRow(i + 1);// Access Row in the sheet
			HSSFCell I = H.createCell(0);// Access Cell in the Sheet
			I.setCellValue(G.get(i));
		}

		HSSFSheet D1 = C.createSheet("Employees-1");// Access the Sheet in the workbook & rename it
		HSSFRow E1 = D1.createRow(0);// Access Row in the sheet
		HSSFCell F1 = E1.createCell(0);// Access Cell in the Sheet
		F1.setCellValue("Gopi");
		List<String> G1 = new ArrayList<>();
		G1.add("Malli");
		G1.add("Lakshmi");
		G1.add("Ashok");
		G1.add("Silambu");
		G1.add("NNR");
		G1.add("Uday");
		for (int i = 0; i < G1.size(); i++) {
			HSSFCell I1 = E1.createCell(i + 1);// Access Cell in the Sheet
			I1.setCellValue(G1.get(i));
		}

		HSSFSheet D2 = C.createSheet("Employees-2");// Access the Sheet in the workbook & rename it
		HSSFRow E2 = D2.createRow(0);// Access Row in the sheet
		HSSFCell F2 = E2.createCell(0);// Access Cell in the Sheet
		F2.setCellValue("Gopi");
		List<String> G2 = new ArrayList<>();
		G2.add("Malli");
		G2.add("Lakshmi");
		G2.add("Ashok");
		G2.add("Silambu");
		G2.add("NNR");
		G2.add("Uday");
		for (int i = 0; i < G2.size(); i++) {
			HSSFRow H2 = D2.createRow(i + 1);
			HSSFCell I2 = H2.createCell(i + 1);// Access Cell in the Sheet
			I2.setCellValue(G2.get(i));
		}

		HSSFSheet D3 = C.createSheet("Employees-3");// Access the Sheet in the workbook & rename it
		HSSFRow E3 = D3.createRow(0);// Access Row in the sheet
		HSSFCell F3 = E3.createCell(0);// Access Cell in the Sheet
		F3.setCellValue("Gopi");
		List<String> G3 = new ArrayList<>();
		G3.add("Malli");
		G3.add("Lakshmi");
		G3.add("Ashok");
		G3.add("Silambu");
		G3.add("NNR");
		G3.add("Uday");
		for (int i = 0; i < G3.size(); i++) {
			HSSFRow H3 = D3.createRow((i + 1) * 2);
			HSSFCell I3 = H3.createCell((i + 1) * 2);// Access Cell in the Sheet
			I3.setCellValue(G3.get(i));

		}
		C.write(B);
		C.close();
		// File inputStream

		FileInputStream J = new FileInputStream(A);
		HSSFWorkbook K = new HSSFWorkbook(J);// Access the workbook
		HSSFSheet L = K.getSheet("Employees");// Access the Sheet in the workbook & rename it
		for (int j = 0; j < L.getPhysicalNumberOfRows(); j++) {
			HSSFRow M = L.getRow(j);// Access Row in the sheet
			HSSFCell N = M.getCell(0);// Access Cell in the Sheet
			System.out.println(N.getStringCellValue());
		}

	}

}

package com.crm.FileUtility;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

    public static String single(String sheetName, int rowNum, int cellNum) throws Exception {

        FileInputStream fis = new FileInputStream(
            "C:\\tanushree automation\\com.crm.HybridDDF\\src\\test\\resources\\Orange1.xlsx"
        );

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet(sheetName);

        if (sh == null) {
            throw new RuntimeException(
                "Sheet '" + sheetName + "' not found. Check Excel sheet name."
            );
        }

        Row row = sh.getRow(rowNum);
        Cell cell = row.getCell(cellNum);

        return cell.getStringCellValue();
    }
}




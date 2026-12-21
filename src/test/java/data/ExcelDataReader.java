package data;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelDataReader {

    public static Object[][] getData(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheetAt(0);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int lastColumn = sheet.getRow(0).getLastCellNum();

        DataFormatter formatter = new DataFormatter();
        Object[][] data = new Object[rowCount - 1][lastColumn];
        for (int i = 1; i < rowCount; i++) {
            for (int j = 0; j < lastColumn; j++) {
                Cell cell = sheet.getRow(i).getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                data[i - 1][j] = formatter.formatCellValue(cell);
            }
        }
        workbook.close();
        fis.close();
        return data;
    }
}

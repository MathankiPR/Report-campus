package Utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtils {

    private Workbook workbook;

    public ExcelUtils(String fileName) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (is == null) {
                throw new RuntimeException("Excel file not found: " + fileName);
            }
            workbook = new XSSFWorkbook(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load Excel file: " + fileName, e);
        }
    }

    public List<Object[]> getSheetData(String sheetName) {
        List<Object[]> data = new ArrayList<>();
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) throw new RuntimeException("Sheet not found: " + sheetName);

        Iterator<Row> rows = sheet.iterator();
        if (rows.hasNext()) rows.next(); // skip header

        DataFormatter formatter = new DataFormatter();

        while (rows.hasNext()) {
            Row row = rows.next();
            int cellCount = row.getLastCellNum();
            Object[] rowData = new Object[cellCount];

            for (int i = 0; i < cellCount; i++) {
                Cell cell = row.getCell(i);
                rowData[i] = formatter.formatCellValue(cell);
            }
            data.add(rowData);
        }

        return data;
    }
}

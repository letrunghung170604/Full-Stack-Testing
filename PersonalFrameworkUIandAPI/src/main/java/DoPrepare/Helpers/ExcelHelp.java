package DoPrepare.Helpers;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;

public class ExcelHelp {

    private Workbook wb;
    private Sheet sh;
    private String excelFilePath;
    private final Map<String, Integer> columns = new LinkedHashMap<>();
    private final DataFormatter dataFormatter = new DataFormatter();

    public void setExcelFile(String excelPath, String sheetName) throws Exception {
        File file = new File(excelPath);

        if (!file.exists()) {
            throw new RuntimeException("Excel file does not exist: " + excelPath);
        }

        try (FileInputStream fis = new FileInputStream(file)) {
            wb = WorkbookFactory.create(fis);
        }

        sh = wb.getSheet(sheetName);
        if (sh == null) {
            throw new RuntimeException("Sheet not found: " + sheetName);
        }

        this.excelFilePath = excelPath;
        columns.clear();

        Row headerRow = sh.getRow(0);
        if (headerRow == null) {
            throw new RuntimeException("Header row is missing in sheet: " + sheetName);
        }

        for (Cell headerCell : headerRow) {
            columns.put(dataFormatter.formatCellValue(headerCell).trim(), headerCell.getColumnIndex());
        }
    }

    public String getCellData(int rownum, int colnum) {
        if (sh == null) {
            return "";
        }

        Row currentRow = sh.getRow(rownum);
        if (currentRow == null) {
            return "";
        }

        Cell currentCell = currentRow.getCell(colnum);
        if (currentCell == null) {
            return "";
        }

        FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
        return dataFormatter.formatCellValue(currentCell, evaluator).trim();
    }

    public String getCellData(String columnName, int rownum) {
        Integer colnum = columns.get(columnName);
        if (colnum == null) {
            throw new RuntimeException("Column not found: " + columnName);
        }
        return getCellData(rownum, colnum);
    }

    public int getRowCount() {
        return sh == null ? 0 : sh.getLastRowNum();
    }

    public Map<String, String> getRowDataByTestCaseId(String testCaseId) {
        if (!columns.containsKey("testCaseId")) {
            throw new RuntimeException("Column 'testCaseId' not found.");
        }

        for (int i = 1; i <= getRowCount(); i++) {
            String currentTestCaseId = getCellData("testCaseId", i);

            if (testCaseId.equalsIgnoreCase(currentTestCaseId)) {
                Map<String, String> rowData = new LinkedHashMap<>();
                for (String columnName : columns.keySet()) {
                    rowData.put(columnName, getCellData(columnName, i));
                }
                return rowData;
            }
        }

        throw new RuntimeException("No data found for testCaseId: " + testCaseId);
    }

    public synchronized void setCellData(String text, int rownum, int colnum) throws Exception {
        Row row = sh.getRow(rownum);
        if (row == null) {
            row = sh.createRow(rownum);
        }

        Cell cell = row.getCell(colnum);
        if (cell == null) {
            cell = row.createCell(colnum);
        }

        cell.setCellValue(text);

        try (FileOutputStream fileOut = new FileOutputStream(excelFilePath)) {
            wb.write(fileOut);
            fileOut.flush();
        }
    }

    public void closeWorkbook() {
        try {
            if (wb != null) {
                wb.close();
            }
        } catch (Exception e) {
            System.out.println("Exception while closing workbook: " + e.getMessage());
        }
    }
}
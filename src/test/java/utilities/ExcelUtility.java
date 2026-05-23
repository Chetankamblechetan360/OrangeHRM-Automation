package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility
{
    FileInputStream fi;
    XSSFWorkbook wb;
    XSSFSheet sh;

    public ExcelUtility(String path) throws IOException
    {
        fi = new FileInputStream(path);

        wb = new XSSFWorkbook(fi);

        sh = wb.getSheet("Sheet1");
    }

    public int getRowCount()
    {
        return sh.getLastRowNum();
    }

    public int getCellCount()
    {
        return sh.getRow(0).getLastCellNum();
    }

    public String getCellData(int row, int cell)
    {
        return sh.getRow(row).getCell(cell).toString();
    }
}
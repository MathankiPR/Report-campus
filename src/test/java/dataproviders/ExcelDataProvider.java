package dataproviders;

import Utils.ExcelUtils;
import org.testng.annotations.DataProvider;
import java.util.List;

public class ExcelDataProvider {

    @DataProvider(name = "feeCategoryData")
    public Object[][] getFeeCategoryData() {
        ExcelUtils excel = new ExcelUtils("TestData1.xlsx");
        List<Object[]> data = excel.getSheetData("FeeCategory");
        return data.toArray(new Object[0][]);
    }

    @DataProvider(name = "leaveTypeData")
    public Object[][] getLeaveTypeData() {
        ExcelUtils excel = new ExcelUtils("TestData1.xlsx");
        List<Object[]> data = excel.getSheetData("LeaveType");
        return data.toArray(new Object[0][]);
    }
}

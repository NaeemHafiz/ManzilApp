package testdata;

import org.testng.annotations.DataProvider;

import static testdata.TemplateDataProvider.generateRandomTemplate;

public class SettingsDataProvider {
    public static String addedFullName;
    // --------------------------
    //
    // --------------------------
    @DataProvider(name = "addFullName")
    public Object[][] getAddTemplateData() {
        addedFullName = generateRandomTemplate();
        return new Object[][]{
                {addedFullName}
        };
    }

}

package com.testek.projects.dataprovider.providers;

import com.testek.datadriven.BaseProvider;
import com.testek.projects.dataprovider.DataPath;
import com.testek.projects.dataprovider.model.CXDocumentCreationModel;
import com.testek.projects.dataprovider.model.CreateProductModel;
import com.testek.utils.configloader.JsonUtils;
import org.testng.annotations.DataProvider;

import java.lang.reflect.Method;

public class CreateDocumentProvider extends BaseProvider {
    JsonUtils jsonUtils = JsonUtils.getInstance();


    @DataProvider(name = "CX_Document_Create_Menu")
    public  Object[][] CX_Document_Create_Menu (Method method) {

        var dataList = jsonUtils.readDataTestFromJSON(DataPath.DATA_CREATE_DOCUMENT_CX, method.getName());

        // Using Model Class and Data From Json file
        CXDocumentCreationModel templateModel = new CXDocumentCreationModel();
        return updateDataModel(templateModel, dataList);
    }
}

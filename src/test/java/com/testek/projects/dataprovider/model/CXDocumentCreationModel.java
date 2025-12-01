package com.testek.projects.dataprovider.model;

import com.testek.datadriven.BaseModel;
import com.testek.datadriven.DataModel;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@ToString
public class CXDocumentCreationModel extends BaseModel {
    public DataModel parent;
    public DataModel title;
    public DataModel author;
    public DataModel status;
    public DataModel template;

    public CXDocumentCreationModel() {
        super();
        parent = createDataModelObj("DocumentParent");
        title = createDataModelObj("DocumentTitle");
        author = createDataModelObj("DocumentAuthor");
        status = createDataModelObj("DocumentStatus");
        template= createDataModelObj("TemplateName");
    }
}

package com.testek.projects.pages.vcs.objects;

import com.testek.projects.pages.locator.BaseLocator;
import com.testek.projects.pages.objects.BaseObjects;
import com.testek.projects.pages.vcs.locator.DashboardLocator;
import lombok.Getter;
import org.openqa.selenium.WebElement;

@Getter
public class DashboardObjects extends BaseObjects {

    @Getter
    public static DashboardObjects instance = new DashboardObjects();

    private final DashboardLocator dashboardLocators;

    private DashboardObjects() {
        dashboardLocators = DashboardLocator.getInstance();
    }

    public WebElement findLogoEle() {
        return findWebElement(dashboardLocators.getImgLogo());
    }

    public WebElement findSearchMenuEle() {
        return findWebElement(getXPathDynamicStr(dashboardLocators.getEdtSearchMenu(), getLanguageValue("CX.SearchMenu")));
    }

    public WebElement findAddButtonEle() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_MAT_ICON_TEXT_FORM, "add"));
    }

    public WebElement findKnowledgeEle() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_SPAN_TEXT_FORM, getLanguageValue("CX.Knowledge")));
    }

    public WebElement findTrainingEle() {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_SPAN_TEXT_FORM, getLanguageValue("CX.Training")));
    }

    public WebElement findExactlyDocumentEle(String documentName) {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, documentName));
    }

    public WebElement findContainDocumentEle(String documentName) {
        return findWebElement(getXPathDynamicStr(BaseLocator.DYNAMIC_P_TEXT_FORM, documentName));
    }

    //Detail Document Elements
    public WebElement findDocumentStatusEle() {
        return findWebElement(dashboardLocators.getLblDocumentStatus());
    }

    public WebElement findDocumentAuthorEle() {
        return findWebElement(dashboardLocators.getLblDocumentAuthor());
    }

    public WebElement findDocumentTitleEle() {
        return findWebElement(dashboardLocators.getLblDocumentTitle());
    }


}
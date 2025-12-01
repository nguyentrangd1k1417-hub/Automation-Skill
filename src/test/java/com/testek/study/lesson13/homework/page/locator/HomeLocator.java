package com.testek.study.lesson13.homework.page.locator;

import com.testek.projects.pages.locator.BaseLocator;
import lombok.Getter;

@Getter
public class HomeLocator extends BaseLocator {
    @Getter
    public static HomeLocator instance = new HomeLocator();

    private HomeLocator() {
    }
    String lblHeader = "//div[@id='about-me']/h2";
}

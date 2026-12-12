package com.researchhub.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private final WebDriver driver;

    private final By signOutButton = By.cssSelector("button[title*='Sign Out']");
    private final By loggedInToast = By.xpath("//*[contains(text(),'Logged in successfully')]");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardLoaded() {
        return !driver.findElements(signOutButton).isEmpty();
    }

    public boolean isLoginToastVisible() {
        return !driver.findElements(loggedInToast).isEmpty();
    }

    public void logout() {
        driver.findElement(signOutButton).click();
    }
}

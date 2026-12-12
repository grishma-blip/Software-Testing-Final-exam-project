package com.researchhub.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WelcomePage {
    private final WebDriver driver;

    private final By emailInput = By.cssSelector("input[placeholder='you@university.edu']");
    private final By passwordInput = By.cssSelector("input[placeholder='••••••••']");
    private final By fullNameInput = By.cssSelector("input[placeholder='e.g. Dr. Connor']");
    private final By submitButton = By.cssSelector("form button[type='submit']");
    private final By signInTab = By.xpath("//button[normalize-space()='Sign In']");
    private final By createAccountTab = By.xpath("//button[normalize-space()='Create Account']");
    private final By errorMessage = By.xpath("//*[contains(text(),'Please fill in all required fields.')]");
    private final By quickLoginResearcherBtn = By.xpath("//button[contains(.,'Research Fellow')]");
    private final By themeToggle = By.xpath("//span[contains(.,'Theme:')]");

    public WelcomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterEmail(String email) {
        WebElement el = driver.findElement(emailInput);
        el.clear();
        el.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement el = driver.findElement(passwordInput);
        el.clear();
        el.sendKeys(password);
    }

    public void submitForm() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].noValidate = true;", driver.findElement(By.tagName("form")));
        driver.findElement(submitButton).click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        submitForm();
    }

    public void switchToCreateAccount() {
        driver.findElement(createAccountTab).click();
    }

    public void switchToSignIn() {
        driver.findElements(signInTab).stream()
                .reduce((first, second) -> second)
                .ifPresent(WebElement::click);
    }

    public boolean isFullNameFieldDisplayed() {
        return !driver.findElements(fullNameInput).isEmpty()
                && driver.findElement(fullNameInput).isDisplayed();
    }

    public boolean isErrorMessageDisplayed() {
        return !driver.findElements(errorMessage).isEmpty()
                && driver.findElement(errorMessage).isDisplayed();
    }

    public void clickQuickLoginResearcher() {
        driver.findElement(quickLoginResearcherBtn).click();
    }

    public void toggleTheme() {
        driver.findElement(themeToggle).click();
    }

    public String getCurrentTheme() {
        return driver.findElement(By.tagName("html")).getAttribute("data-theme");
    }

    public boolean isLoginEmailDisplayed() {
        return !driver.findElements(emailInput).isEmpty();
    }
}

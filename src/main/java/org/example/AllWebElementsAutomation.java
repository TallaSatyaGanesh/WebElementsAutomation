package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.Set;

public class AllWebElementsAutomation {

    static WebDriver driver;
    static WebDriverWait wait;
    static Actions actions;

    public static void main(String[] args) throws InterruptedException {
        setupBrowser();

        handleTextInputsAndStates();
        handleRadioAndCheckboxes();
        handleDropdownsAndPickers();
        handleJavaScriptAlerts();
        handleChildWindows();
        handleMouseActions();
        handleDynamicWebTable();
        handleIFrame();
        handleExplicitWaits();

        tearDownBrowser();
    }

    // 0. Browser Initialization
    public static void setupBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
        driver.get("file:///C:/Users/talla/Downloads/selenium-web-elements-lab/selenium-web-elements-lab/index.html");
        System.out.println("1. Browser Launched & Practice Lab Loaded.");
    }

    // 1. Text Boxes, Disabled/Read-Only States & Submit Button
    public static void handleTextInputsAndStates() {
        driver.findElement(By.id("full-name")).sendKeys("Ravi Kumar");
        driver.findElement(By.name("userEmail")).sendKeys("ravi.qa@example.com");
        driver.findElement(By.cssSelector("input.pwd-field")).sendKeys("Secret@123");

        boolean isDisabledEditable = driver.findElement(By.id("disabled-input")).isEnabled();
        String empId = driver.findElement(By.id("readonly-input")).getAttribute("value");
        System.out.println("2. Inputs Verified -> Disabled enabled: " + isDisabledEditable + " | Readonly ID: " + empId);

        driver.findElement(By.id("comments-box")).sendKeys("Testing modular functions.");
        driver.findElement(By.id("submit-inputs-btn")).click();
    }

    // 2. Radio Buttons & Checkboxes
    public static void handleRadioAndCheckboxes() {
        WebElement maleRadio = driver.findElement(By.id("radio-male"));
        if (!maleRadio.isSelected()) {
            maleRadio.click();
        }

        driver.findElement(By.id("chk-selenium")).click();
        driver.findElement(By.id("chk-cypress")).click();
        System.out.println("3. Radio Button & Checkboxes Selected.");
    }

    // 3. Single Select, Multi-Select Dropdowns, Date Picker & Range Slider
    public static void handleDropdownsAndPickers() {
        Select countryDropdown = new Select(driver.findElement(By.id("country-select")));
        countryDropdown.selectByVisibleText("India");

        Select multiSkills = new Select(driver.findElement(By.id("skills-multi")));
        if (multiSkills.isMultiple()) {
            multiSkills.selectByValue("Java");
            multiSkills.selectByValue("SQL");
        }

        driver.findElement(By.id("dob-picker")).sendKeys("1999-08-20");

        WebElement slider = driver.findElement(By.id("exp-slider"));
        actions.dragAndDropBy(slider, 35, 0).perform();

        driver.findElement(By.id("verify-selection-btn")).click();
        System.out.println("4. Dropdowns, Date & Slider Handled.");
    }

    // 4. JavaScript Simple, Confirm & Prompt Alerts
    public static void handleJavaScriptAlerts() {
        driver.findElement(By.id("alert-btn")).click();
        driver.switchTo().alert().accept();

        driver.findElement(By.id("confirm-btn")).click();
        driver.switchTo().alert().dismiss();

        driver.findElement(By.id("prompt-btn")).click();
        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("HCL QA Engineer");
        prompt.accept();
        System.out.println("5. All 3 JavaScript Alerts Handled.");
    }

    // 5. Multiple Windows / Child Popup Switching
    public static void handleChildWindows() {
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.id("open-window-btn")).click();

        Set<String> allWindows = driver.getWindowHandles();
        for (String win : allWindows) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                System.out.println("6. Child Window Heading: " + driver.findElement(By.id("popup-heading")).getText());
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);
    }

    // 6. Mouse Actions (Hover, Double Click, Right Click, Drag & Drop)
    public static void handleMouseActions() {
        WebElement hoverBox = driver.findElement(By.id("hover-trigger"));
        WebElement hoverLink = driver.findElement(By.id("hover-sub-link"));
        actions.moveToElement(hoverBox).click(hoverLink).perform();

        actions.doubleClick(driver.findElement(By.id("dbl-click-btn"))).perform();
        actions.contextClick(driver.findElement(By.id("right-click-btn"))).perform();

        WebElement src = driver.findElement(By.id("drag-source"));
        WebElement dest = driver.findElement(By.id("drop-target"));
        actions.dragAndDrop(src, dest).perform();
        System.out.println("7. Mouse Hover, Double Click, Right Click & Drag-and-Drop Completed.");
    }

    // 7. Dynamic Web Table XPath Traversal
    public static void handleDynamicWebTable() {
        driver.findElement(By.xpath("//table[@id='employee-table']//tr[td[text()='Sneha Reddy']]//button")).click();
        String result = driver.findElement(By.id("table-result")).getText();
        System.out.println("8. Web Table Action Result: " + result);
    }

    // 8. IFrame Switching
    public static void handleIFrame() {
        driver.switchTo().frame("practice-iframe");
        driver.findElement(By.id("iframe-input")).sendKeys("Inside IFrame");
        driver.findElement(By.id("iframe-btn")).click();
        driver.switchTo().defaultContent();
        System.out.println("9. IFrame Interaction Completed.");
    }

    // 9. Explicit Wait Synchronization
    public static void handleExplicitWaits() {
        driver.findElement(By.id("delayed-btn")).click();
        WebElement loadedMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("delayed-element")));
        System.out.println("10. Explicit Wait Result: " + loadedMsg.getText());
    }

    // 10. Cleanup & Close Browser
    public static void tearDownBrowser() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
        System.out.println("11. Execution Finished & Browser Closed.");
    }
}
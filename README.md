# Selenium Web Elements Practice Lab Automation

An end-to-end QA automation framework built with **Java**, **Selenium WebDriver**, and **Maven** in **IntelliJ IDEA**. This project automates interactions across a custom practice web application (`index.html`) containing all standard and complex HTML web elements.


## Automated Modules & Web Elements
* **Text Inputs & Element States:** Text boxes, password fields, disabled field verification (`isEnabled()`), and read-only value extraction (`getAttribute("value")`).
* **Selections & Pickers:** Radio buttons (`isSelected()`), checkboxes, single-select & multi-select dropdowns (`Select` class), date pickers, and range sliders.
* **JavaScript Alerts & Windows:** Simple, Confirm, and Prompt alerts (`switchTo().alert()`), plus multi-window/popup switching (`getWindowHandles()`).
* **Advanced Mouse Actions:** Hover menus (`moveToElement()`), double-click (`doubleClick()`), right-click (`contextClick()`), and drag-and-drop (`dragAndDrop()`) via the `Actions` class.
* **Dynamic Web Tables:** Relative XPath traversal to locate and trigger row-specific actions dynamically.
* **IFrames & Synchronization:** Context switching into embedded frames (`switchTo().frame()`) and handling delayed elements cleanly using `WebDriverWait` and `ExpectedConditions`.

## Project Structure
```text

WebElementsAutomation/
├── pom.xml                                                 # Maven dependencies (Selenium Java)
├── index.html                                              # Practice webpage with all web elements
└── src/main/java/org/example/AllWebElementsAutomation.java # Modular Selenium automation suite



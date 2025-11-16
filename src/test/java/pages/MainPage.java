package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MainPage extends AbstractPage{

    private static final String PAGE_URL = "https://www.saucedemo.com/inventory.html";

    @FindBy(xpath = "//div[@class='app_logo']")
    private WebElement dashboardTitle;

    public MainPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Override
    public MainPage openPage() {
        driver.navigate().to(PAGE_URL);
        return this;
    }

    public String getDashboardTitle(){
        return dashboardTitle.getText();
    }
}

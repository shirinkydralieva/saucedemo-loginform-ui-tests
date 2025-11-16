package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends AbstractPage{

    private static final String PAGE_URL = "https://www.saucedemo.com/";

    @FindBy(xpath = "//input[@id='user-name']")
    private WebElement username;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement password;

    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//h3[@data-test='error']")
    private WebElement errorMessage;


    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }


    @Override
    public LoginPage openPage() {
        driver.get(PAGE_URL);
        return this;
    }

    public LoginPage typeUsername(String username){
        this.username.sendKeys(username);
        return this;
    }

    public LoginPage typePassword(String password){
        this.password.sendKeys(password);
        return this;
    }

    public LoginPage clearUsername(){
        username.clear();
        /*try {
            Thread.sleep(5000);
        } catch (InterruptedException e){
            System.out.println("-");
        }*/
        return this;
    }

    public LoginPage clearPassword(){
        password.clear();
       /* try {
            Thread.sleep(5000);
        } catch (InterruptedException e){
            System.out.println("-");
        }*/
        return this;
    }

    public LoginPage submitLogin(){
        loginButton.submit();
        /*try {
            Thread.sleep(5000);
        } catch (InterruptedException e){
            System.out.println("-");
        }*/
        return this;
    }

    public MainPage loginAsValidUser(String username, String password){
        this.username.sendKeys(username);
        this.password.sendKeys(password);
        loginButton.click();
        return new MainPage(driver);
    }

    public String getErrorMessage(){
        return errorMessage.getText();
    }

}

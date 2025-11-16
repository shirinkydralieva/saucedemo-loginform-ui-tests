package driver;

import org.openqa.selenium.WebDriver;

public class ThreadLocalDriver {
    public static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static void setDriver(){
        DriverManager driverManager = DriverManagerFactory.getManager();
        WebDriver driver = driverManager.createDriver();
        driverThreadLocal.set(driver);
    }

    public static WebDriver getDriver(){
        return driverThreadLocal.get();
    }

    public static void quitDriver(){
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }
}

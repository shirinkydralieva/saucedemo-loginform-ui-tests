package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeDriverManager implements DriverManager{

    @Override
    public WebDriver createDriver() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("-inprivate");
        options.addArguments("--start-maximized");
        return new EdgeDriver(options);
    }

}

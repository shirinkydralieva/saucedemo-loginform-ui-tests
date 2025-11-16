package hooks;

import driver.ThreadLocalDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    @Before
    public void setupDriver(Scenario scenario){
        ThreadLocalDriver.setDriver();
    }

    @After
    public void tearDownDriver(Scenario scenario){
        ThreadLocalDriver.quitDriver();
    }

}

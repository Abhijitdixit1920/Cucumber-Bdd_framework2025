package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void setup() {
        // Executed before each scenario (if you need global setup)
    }

    @After
    public void tearDown() {
        if (utils.DriverFactory.driver != null) {
            utils.DriverFactory.driver.quit();
        }
    }
}

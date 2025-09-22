import org.example.base.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class BaseTest {
    protected static WebDriver driver;


    @BeforeClass
    public static void setUp() {
        driver = WebDriverFactory.getDriver();
        driver.manage().window().maximize();
    }


    @AfterClass
    public static void tearDown() {
        WebDriverFactory.quitDriver();
    }
}
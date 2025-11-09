package core;

import org.openqa.selenium.Cookie;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;
import java.util.Set;

public class BaseTest {
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser){
        DriverManager.initDriver(browser);
        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().get("https://gist.github.com/");

    }



    @AfterMethod(alwaysRun = true)
    public  void tearDown(){
//        try {
//            Thread.sleep(40000); // tunggu 10 detik sebelum close
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
        DriverManager.quitDriver();
    }
}

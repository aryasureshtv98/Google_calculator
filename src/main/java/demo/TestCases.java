package demo;

import java.security.Key;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;


public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest()
    {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    
    public  void testCase01() throws InterruptedException{
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.google.com");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("calculator");
        searchBox.submit();
        Thread.sleep(20000);
        if(driver.getCurrentUrl().contains("calculator"))
        {
            System.out.println("The calculator is displayed");
        }
        else
        {
            System.out.println("The calculator is not loaded");
        }
        WebElement resultField=driver.findElement(By.className("BRpYC"));
        if(resultField.getText().contains("0"))
        {
            System.out.println("The  initial display shows zero(0).");
        }
        else
        {
            System.out.println("The  initial display doesnot shows zero(0).");
        }
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException
    {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("calculator");
        searchBox.submit();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[text()='5']")).click();
        driver.findElement(By.xpath("//div[@aria-label='plus']")).click();
        driver.findElement(By.xpath("//div[text()='7']")).click();
        driver.findElement(By.xpath("//div[@aria-label='equals']")).click();
        String additionResult = driver.findElement(By.id("cwos")).getText();
        System.out.println("Addition Result: " + additionResult);
        if (additionResult.equals("12")) 
        {
            System.out.println("Addition Test Passed");
        } 
        else 
        {
            System.out.println("Addition Test Failed");
        }
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@jsname='SLn8gc']")).click();
        driver.findElement(By.xpath("//div[text()='1']")).click();
        driver.findElement(By.xpath("//div[text()='5']")).click();
        driver.findElement(By.xpath("//div[@aria-label='minus']")).click();
        driver.findElement(By.xpath("//div[text()='8']")).click();
        driver.findElement(By.xpath("//div[@aria-label='equals']")).click();
        String subtractionResult = driver.findElement(By.id("cwos")).getText();
        System.out.println("Subtraction Result: " + subtractionResult);
        if (subtractionResult.equals("7")) 
        {
            System.out.println("Subtraction Test Passed");
        } 
        else 
        {
            System.out.println("Subtraction Test Failed");
        }
        System.out.println("End Test case: testCase02");
    }

    public void testCase03() throws InterruptedException
    {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("calculator");
        searchBox.submit();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[text()='1']")).click();
        driver.findElement(By.xpath("//div[text()='0']")).click();
        driver.findElement(By.xpath("//div[@aria-label='multiply']")).click();
        driver.findElement(By.xpath("//div[text()='3']")).click();
        driver.findElement(By.xpath("//div[@aria-label='equals']")).click();
        String multiplicationResult = driver.findElement(By.id("cwos")).getText();
        System.out.println("Multiplication Result: " + multiplicationResult);
        if (multiplicationResult.equals("30")) 
        {
            System.out.println("Multiplication Test Passed");
        } 
        else 
        {
            System.out.println("Multiplication Test Failed");   
        }
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@jsname='SLn8gc']")).click();
        String clearedDisplay = driver.findElement(By.id("cwos")).getText();
        System.out.println("Display after AC: '" + clearedDisplay + "'");
        if (clearedDisplay.equals("0")) 
        {
            System.out.println("AC Button Test Passed");
        } 
        else 
        {
            System.out.println("AC Button Test Failed");
        }
        System.out.println("End Test case: testCase03");
    }

    public void testCase04() throws InterruptedException
    {
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.google.com/");
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("calculator");
        searchBox.submit();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[text()='2']")).click();
        driver.findElement(By.xpath("//div[text()='0']")).click();
        driver.findElement(By.xpath("//div[@aria-label='divide']")).click();
        driver.findElement(By.xpath("//div[text()='4']")).click();
        driver.findElement(By.xpath("//div[@aria-label='equals']")).click();
        String divisionResult = driver.findElement(By.id("cwos")).getText();
        System.out.println("Division Result: " + divisionResult);
        if (divisionResult.equals("5")) 
        {
            System.out.println("Division Test Passed");
        } 
        else 
        {
            System.out.println("Division Test Failed");  
        }
        System.out.println("End Test case: testCase04");
    }


}

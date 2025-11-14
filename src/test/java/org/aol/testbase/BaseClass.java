package org.aol.testbase;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import com.google.common.io.Files;

public class BaseClass 
{
	static public WebDriver driver;
	public Logger logger;
	public Properties properties;

	//setUp Method - Auto-detects OS, reads browser from config.properties
	@BeforeClass(groups = {"sanity", "regression", "master"})
	public void setup() throws IOException 
	{
		// Loading properties file from classpath (works on all platforms and environments)
		InputStream inputStream = getClass().getClassLoader().getResourceAsStream("config.properties");
		if (inputStream == null) {
			throw new IOException("Unable to find config.properties in classpath");
		}
		properties = new Properties();
		properties.load(inputStream);
		inputStream.close();

		// Loading log4j
		logger = LogManager.getLogger(this.getClass());

		// Get browser from config.properties
		String br = properties.getProperty("browser", "chrome"); // default to chrome if not specified
		logger.info("Browser from config: " + br);
		System.out.println("Browser from config: " + br);

		// Auto-detect OS
		String osName = System.getProperty("os.name").toLowerCase();
		String detectedOS = "unknown";
		
		if (osName.contains("win")) {
			detectedOS = "windows";
		} else if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
			detectedOS = "linux";
		} else if (osName.contains("mac")) {
			detectedOS = "mac";
		}
		
		logger.info("Detected OS: " + detectedOS);
		System.out.println("Detected OS: " + detectedOS);

		// Setting Execution Environment
		if(properties.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			DesiredCapabilities capabilities=new DesiredCapabilities();
			//Setting Os based on auto-detection
			if(detectedOS.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WINDOWS);
			}
			else if(detectedOS.equalsIgnoreCase("linux"))
			{
				capabilities.setPlatform(Platform.LINUX);
			}
			else if (detectedOS.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No matching os");
				return;
			}
			//Setting browser
			switch(br.toLowerCase())
			{
			case "chrome": capabilities.setBrowserName("chrome"); break;
			case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
			case "firefox": capabilities.setBrowserName("firefox"); break;
			default: System.out.println("No matching browser"); return;
			}
			driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
		}
		//Setting Local Env.
		if(properties.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			//Setting linux headless mode
			if (detectedOS.equalsIgnoreCase("linux") && br.equalsIgnoreCase("chrome")) 
			{
				System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
				ChromeOptions options = new ChromeOptions(); 
				options.addArguments("--headless");
				options.addArguments("--no-sandbox");
				options.addArguments("--disable-dev-shm-usage");
				options.addArguments("--remote-allow-origins=*");
				options.addArguments("--disable-gpu"); // Applicable to Windows OS only
				options.addArguments("--window-size=1920,1080");
				driver = new ChromeDriver(options);
			}
			else 
			{
				switch(br.toLowerCase()) 
				{ 
				case "chrome" : driver=new ChromeDriver(); break;
				case "edge" : driver=new EdgeDriver(); break; 
				case "firefox": driver=new FirefoxDriver(); break; 
				default : System.out.println("Invalid browser name.."); 
				return; 
				}
			}
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		System.out.println("country code is :"+properties.getProperty("countryCode"));
		driver.get(properties.getProperty("appURL1")+properties.getProperty("countryCode")+properties.getProperty("appURL2"));
		driver.manage().window().maximize();
	}
	@AfterClass(groups = {"sanity", "regression", "master"})
	public void tearDown() 
	{
		if (driver != null) 
		{
			driver.quit();
		}
	}
	
	@BeforeTest(groups = {"sanity", "regression", "master"}) 
	public void setUp1() throws InterruptedException 
	{ 
		Thread.sleep(2000); 
	}

	@AfterTest(groups = {"sanity", "regression", "master"}) 
	public void tearDown2() throws InterruptedException 
	{ 
		Thread.sleep(2000); 
	}

	// Random String Methods
	public String randomString() 
	{
		return RandomStringUtils.randomAlphabetic(5);
	}

	public String randomNumber(int len) 
	{
		return RandomStringUtils.randomNumeric(len);
	}

	public String randomAlphaNumeric() {
		String str = RandomStringUtils.randomAlphabetic(3);
		String num = RandomStringUtils.randomNumeric(3);
		return (str + "@" + num);
	}

	public String randomDate() 
	{
		int number = (int) (Math.random() * 30 + 1);
		String date = String.valueOf(number);
		return date;
	}

	public String randomHour() 
	{
		int number = (int) (Math.random() * 12 + 1);
		String hour = String.valueOf(number);
		return hour;
	}

	public String randomMinute() 
	{
		int number = (int) (Math.random() * 60 + 1);
		String minute = String.valueOf(number);
		return minute;
	}

	public int randomNumber() 
	{
		Random r = new Random();
		int result = r.nextInt(100-10) + 10;
		return result;
	}

	public String randomGmail() 
	{
		String str = RandomStringUtils.randomAlphabetic(3);
		return (str + "@" + "yopmail" + '.' + "com");
	}

	public String randomUrl() 
	{
		String str1 = RandomStringUtils.randomAlphabetic(5);
		return ("https://www."+str1 +".com");
	}

	// Capture screenshot
	public String captureScreen(String tname) {
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String destFilePath = System.getProperty("user.dir") + "//screenshots//" + tname + "_" + timeStamp + ".png";
		File destFile = new File(destFilePath);
		try {
			Files.copy(sourceFile, destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destFilePath;
	}

	public void switchToWindow() 
	{
		for (String winHandle : driver.getWindowHandles()) 
		{
			driver.switchTo().window(winHandle);
		}
	}
	public void scrollIntoView(WebElement element) 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Scrolling down the page till the element is found
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}
	public void scrollVerticallFromTopToBottom(WebElement element) 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}
	public void scrollVerticallFromBottomToTop(WebElement element) 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
	}
	public void scrollHorizontallyIntoView(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollLeft += 1000;", element); // Scrolls right by 1000 pixels
	}
	public void scrollHorizontallyRightToLeft(WebElement element) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollLeft -= 1000;", element); // Scrolls right by 1000 pixels
	}
	
	public void clickOnElement(WebElement element) 
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
	}
	
	public void clickUsingActionsClass(WebElement element) 
	{
		Actions action = new Actions(driver);
		action.moveToElement(element).click().perform();
	}
	public void locateFrame(int index)
	{
		driver.switchTo().frame(index);
	}
	public void locateFrame(WebElement element)
	{
		driver.switchTo().frame(element);
	}
	
	
}
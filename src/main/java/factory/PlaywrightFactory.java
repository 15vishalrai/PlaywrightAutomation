package factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {
	
	Playwright playwrright;
	Browser browser;
	BrowserContext context;
	Page page;
	
	Properties prop;
	
	private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
	private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
	private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
	private static ThreadLocal<Page> tlPage = new ThreadLocal<>();
	
	
	//Here all the getter method will give me the instance to set the instance in setter method
	
	public static Playwright getPlaywright() { 
		return tlPlaywright.get();
	}
	public static Browser getBrowser() {
		return tlBrowser.get();
	}
	
	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}
	
	public static Page getPage() {
		return tlPage.get();
				
	}
	
	public Page initBrowser(Properties prop) {
		
	
		String browserName = prop.getProperty("browser").trim();
		tlPlaywright.set(Playwright.create()); //setting thread local Playwright instance here
		
		switch(browserName.toLowerCase()) {
		case "chromium":
			tlBrowser.set(tlPlaywright.get().chromium().launch(new LaunchOptions().setHeadless(false)));
			break;
			
		case "firefox":
			tlBrowser.set(tlPlaywright.get().firefox().launch(new LaunchOptions().setHeadless(false)));
			break;
		case "chrome":
			tlBrowser.set(tlPlaywright.get().chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false)));
			break;
			
		case "edge":
			tlBrowser.set(tlPlaywright.get().chromium().launch(new LaunchOptions().setChannel("msedge").setHeadless(false)));
			break;
			
		default:
			System.out.println("Please provide correct browser");
		
		}
		
		tlBrowserContext.set(getBrowser().newContext());
		tlPage.set(getBrowserContext().newPage());
		getPage().navigate(prop.getProperty("url").trim());
		
		
		return getPage();
		}
	
	public Properties init_props() {
		try {
			FileInputStream ip = new FileInputStream("./src/test/resources/config/config.properties");
			prop = new Properties(); 
			prop.load(ip);
			}catch (FileNotFoundException e) {
				e.printStackTrace();
			}catch (IOException e) {
				e.printStackTrace();
			}
		
		return prop;
	}
	
	public static String takeScreenshot() {
		String path = System.getProperty("user.dir") + "/screenshot/" + System.currentTimeMillis() + ".png";
		//getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		
		byte[] buffer = getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		String base64Path = Base64.getEncoder().encodeToString(buffer);
		
		return base64Path;
	}
	

}

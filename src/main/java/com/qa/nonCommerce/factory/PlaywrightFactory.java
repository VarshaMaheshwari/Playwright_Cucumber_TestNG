package com.qa.nonCommerce.factory;

import com.microsoft.playwright.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.nio.file.Paths;
import java.util.Base64;

public class PlaywrightFactory {

    Playwright playwright;
    Browser browser;
    BrowserContext browserContext;
    Page page;
    String url = "https://demo.nopcommerce.com/login";
    Properties prop;
   String browserName;

    public Properties init_properties()  {
        try {
            FileInputStream fis= new FileInputStream("./src/test/resources/config/config.properties");
            prop= new Properties();
            prop.load(fis);
        } catch (FileNotFoundException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();

        }
        return prop;
    }

    public Page initBrowser(Properties prop){
        browserName= prop.getProperty("browser").trim();
        System.out.println("Given browser name is:" + browserName);
        playwright= Playwright.create();

        switch(browserName.toLowerCase()) {
            case "chromium":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "safari":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "chrome":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
                break;
            default:
                System.out.println(browserName+ "not found, please enter valid browserName");
                break;
        }

        browserContext = browser.newContext();
        page = browserContext.newPage();
        url=prop.getProperty("url").trim();
        page.navigate(url);
 page.screenshot(new Page.ScreenshotOptions().setFullPage(true));

        return page;
    }





}

package com.qa.nonCommerce.tests;

import com.microsoft.playwright.Page;
import com.qa.nonCommerce.pages.LoginPage;
import com.qa.nonCommerce.factory.PlaywrightFactory;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import java.util.Properties;

public class BaseTest {

    PlaywrightFactory pFactory;
    Page page;
    Properties prop;
    LoginPage loginPage;

    @BeforeTest
    public void setup(){
         pFactory = new PlaywrightFactory();
         prop= pFactory.init_properties();
        page=pFactory.initBrowser(prop);
        loginPage = new LoginPage(page);

    }
    @AfterTest
    public void tearDown(){
        page.context().browser().close();
    }

}

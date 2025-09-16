package com.qa.nonCommerce.tests;

import com.microsoft.playwright.Page;
import com.qa.nonCommerce.appConstants.AppConstants;
import com.qa.nonCommerce.pages.HomePage;
import com.qa.nonCommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTests extends BaseTest {
    Page page;
    HomePage homePage;
    String emailId="neodagra@gmail.com";
    String pwd="Test@1234";


    @Test
    public void homePageNavigationTest(){
        homePage = loginPage.doLogin(emailId,pwd);
        String actHomePgTitle=homePage.getHomePageTitle();
        Assert.assertEquals(actHomePgTitle, AppConstants.HOME_PAGE_TITLE );
    }
}

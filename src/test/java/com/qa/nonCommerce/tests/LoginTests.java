package com.qa.nonCommerce.tests;

import com.microsoft.playwright.Page;
import com.qa.nonCommerce.appConstants.AppConstants;
import com.qa.nonCommerce.pages.HomePage;
import com.qa.nonCommerce.factory.PlaywrightFactory;
import com.qa.nonCommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.security.PublicKey;

public class LoginTests extends BaseTest {
    PlaywrightFactory pFactory;
    Page page;
    String emailId="neodagra@gmail.com";
    String pwd="Test@1234";
    String expLoginPgTitle="nopCommerce demo store. Login";
    HomePage homePage;

    @Test
    public void verifyLoginPgTitle(){
        String actLoginPgTitle= loginPage.getLoginPageTitle();
        Assert.assertEquals(actLoginPgTitle, AppConstants.LOGIN_TITLE);
    }


    @Test
    public void verifyLoginwValidCreds(){
      homePage=loginPage.doLogin(emailId,pwd);
      String actHomePgTitle= homePage.getHomePageTitle();
      Assert.assertEquals(actHomePgTitle, AppConstants.HOME_PAGE_TITLE,"Expected Homepage title not found");
    }

    @Test
    public void isForgotPwdExists(){
       Assert.assertTrue( loginPage.isForgotPwdLnkExists());
    }

    @Test
    public void selectRememberMe(){
        loginPage.checkRememberMe();
        Assert.assertTrue(loginPage.isRememberMeChecked());
    }
}

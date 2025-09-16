package com.qa.nonCommerce.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

   private Page page;

    //1. String Locators - Object Repository
    private String loctEmail ="//input[@id='Email']";
    private String loctPassword= "//input[@id='Password']";
    private String loctLogIn= "//button[normalize-space()='Log in']";
    private String loctRememberMe="//input[@id='RememberMe']";
    private String loctForgotPwd="//a[normalize-space()='Forgot password?']";
    private String loctMyAccount= "//a[@class='ico-account']";

    //2. Page constructor
    public LoginPage(Page page){
        this.page=page;
    }

    //3. page actions/methods

    public String getLoginPageTitle(){
        String loginPgTitle= page.title();
        return loginPgTitle;

    }


    public HomePage doLogin(String emailId, String pwd){
        page.locator(loctEmail).fill(emailId);
        page.locator(loctPassword).fill(pwd);
        page.locator(loctLogIn).click();
        if (page.locator(loctMyAccount).isVisible()) {
            System.out.println("User successfully logged in");
        }
        return new HomePage(page);
    }

    public void checkRememberMe (){
        page.locator(loctRememberMe).check();
    }
    public boolean isRememberMeChecked(){
//        page.locator(loctRememberMe, new Page.LocatorOptions().)
        return page.locator(loctRememberMe).isChecked();

    }

    public void clickForgorPwd(){
    page.locator(loctForgotPwd).click();
    }

    public boolean isForgotPwdLnkExists(){
       return page.locator(loctForgotPwd).isVisible();
    }








}

package com.qa.nonCommerce.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    Page page;
    private String loctMyAccount= "//a[@class='ico-account']";
    private String loctSearchBox="#small-searchterms";
    private String loctSearchButton ="//button[normalize-space()='Search']";

    public HomePage(Page page) {
        this.page=page;
    }

    public String getHomePageTitle(){
        String homePgTitle= page.title();
        return homePgTitle;
    }

    public boolean isMyAccountLinkVisible(){
       return page.locator(loctMyAccount).isVisible();
    }

    public boolean isSearchBoxExists(){
      return  page.locator(loctSearchBox).isVisible();
    }

    public void doSearch(String productName){

    }
}

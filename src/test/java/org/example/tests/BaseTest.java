package org.example.tests;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import org.example.PlaywrightFactory;
import org.example.core.Config;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {


    protected Page page;

    @BeforeMethod
    public void setUp(){
        PlaywrightFactory.init();
        page = PlaywrightFactory.getPage();

        page.navigate(Config.get("baseUrl"),
                new Page.NavigateOptions()
                        .setTimeout(60000)
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

    }

    @AfterMethod
    public void tearDown(){
        PlaywrightFactory.cleanup();
    }

}

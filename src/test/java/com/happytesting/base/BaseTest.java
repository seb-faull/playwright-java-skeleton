package com.happytesting.base;

import com.happytesting.config.ConfigLoader;
import com.happytesting.core.PlaywrightFactory;
import com.happytesting.utils.LoggerUtil;
import com.microsoft.playwright.Page;
import org.testng.annotations.*;

public abstract class BaseTest {
    protected Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browser = ConfigLoader.get("browsers.chrome");
        PlaywrightFactory.initBrowser(browser);
        page = PlaywrightFactory.getPage();
        LoggerUtil.info("Navigating to: " + ConfigLoader.get("baseUrl"));
        page.navigate(ConfigLoader.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        PlaywrightFactory.close();
    }
}

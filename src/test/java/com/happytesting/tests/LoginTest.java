package com.happytesting.tests;

import com.happytesting.base.BaseTest;
import com.happytesting.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void loginTitleTest() {
        LoginPage loginPage = new LoginPage(page);
        Assert.assertEquals(loginPage.getTitle(), "Example Domain");
    }
}

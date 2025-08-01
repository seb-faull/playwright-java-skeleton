package com.happytesting.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private final Page page;

    private final String usernameSelector = "#username";
    private final String passwordSelector = "#password";
    private final String loginButtonSelector = "#loginBtn";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {
        page.fill(usernameSelector, username);
        page.fill(passwordSelector, password);
        page.click(loginButtonSelector);
    }

    public String getTitle() {
        return page.title();
    }
}

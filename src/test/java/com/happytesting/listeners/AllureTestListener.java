package com.happytesting.listeners;

import io.qameta.allure.testng.AllureTestNg;
import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlSuite;

import java.util.List;

public class AllureTestListener extends AllureTestNg implements IAlterSuiteListener {
    public void alter(List<XmlSuite> suites) {
        // Hook for future extensions
    }
}

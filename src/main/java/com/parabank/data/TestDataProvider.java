package com.parabank.data;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"john","demo","success"},
            {"invalid","demo","failure"},
            {"john","invalid","failure"}
        };
    }

    @DataProvider(name = "transferData")
    public Object[][] transferData() {
        return new Object[][] {
            {"100.00","10.00"},
            {"abc","10.00"},
            {"1000000","10.00"}
        };
    }

    @DataProvider(name = "billPayData")
    public Object[][] billPayData() {
        return new Object[][] {
            {"Electric Co","Street 1","123456","123456","50.00"}
        };
    }
}

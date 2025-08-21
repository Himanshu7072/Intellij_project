package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "searchData")
    public Object[][] searchData() {
        return new Object[][] {
                {"laptop"},
                {"headphones"},
                {"mobile phone"}
        };
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                {"himanshuvnsm1@gmail.com", "validPassword"},   // placeholder
                {"7052358422", "wrongPassword"}          // invalid
        };
    }
}

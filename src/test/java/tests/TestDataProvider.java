package tests;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        return new Object[][] {
                {"tomsmith", "SuperSecretPassword!", "successful"},
                {"wrongUser", "SuperSecretPassword!", "failed"},
                {"tomsmith", "wrongPassword", "failed"}
        };
    }
}

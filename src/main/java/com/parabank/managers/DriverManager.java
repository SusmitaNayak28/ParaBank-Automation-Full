package com.parabank.managers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import com.parabank.utils.ConfigReader;

import java.time.Duration;

public class DriverManager {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (tlDriver.get() == null) {
            String browser = System.getProperty("browser", ConfigReader.getProperty("browser")).toLowerCase();
            switch (browser) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    tlDriver.set(new ChromeDriver());
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    tlDriver.set(new FirefoxDriver());
                    break;
                default:
                    WebDriverManager.chromedriver().setup();
                    tlDriver.set(new ChromeDriver());
            }
            int implicit = 10;
            try {
                implicit = Integer.parseInt(ConfigReader.getProperty("implicit.wait"));
            } catch (Exception ignored) {}
            tlDriver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));
            tlDriver.get().manage().window().maximize();
        }
        return tlDriver.get();
    }

    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}

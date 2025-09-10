package com.euroTech.utilities;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class Driver {
    private Driver() {
    }

    private static InheritableThreadLocal<WebDriver> driverPool=new InheritableThreadLocal<>();

    public static WebDriver get() {
        if (driverPool.get() == null) {

            String browser =System.getProperty("browser") != null ? browser=System.getProperty("browser") : ConfigurationReader.get("browser"); //değiştir

            switch (browser.toLowerCase()) {
                case "chrome":
                    driverPool.set(new ChromeDriver());     // ==> driverPool için bunu ayarla
                    break;
                case "chrome-headless":
                    driverPool.set(new ChromeDriver(new ChromeOptions().addArguments("--headless")));
                    break;
                case "firefox":
                    driverPool.set(new FirefoxDriver());
                    break;
                case "firefox-headless":
                    driverPool.set(new FirefoxDriver(new FirefoxOptions().addArguments("--headless")));
                    break;
                case "edge":
                    if (!System.getProperty("os.name").toLowerCase().contains("windows")) {
                        throw new WebDriverException("Your OS doesn't support Edge");
                    }
                    driverPool.set(new EdgeDriver());
                    break;
                case "safari":
                    if (!System.getProperty("os.name").toLowerCase().contains("mac")) {
                        throw new WebDriverException("Your OS doesn't support Safari");
                    }
                    driverPool.set(new SafariDriver());
                    break;
                case "remote_chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setCapability("platformName", Platform.ANY);

                    try{
                        driverPool.set(new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),chromeOptions));
                        //driverPool.set(new RemoteWebDriver(new URL("http://35.173.191.230:4444/wd/hub"),chromeOptions));
                    }catch (MalformedURLException e){
                        e.printStackTrace();
                    }

                    break;
                case "remote_firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    firefoxOptions.setCapability("platformName", Platform.ANY);

                    try{
                        driverPool.set(new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),firefoxOptions));
                        //driverPool.set(new RemoteWebDriver(new URL("http://35.173.191.230:4444/wd/hub"),firefoxOptions));
                    }catch (MalformedURLException e){
                        e.printStackTrace();
                    }
                    break;
                case "remote_chrome_headless":
                    ChromeOptions chromeHeadless = new ChromeOptions();
                    chromeHeadless.addArguments("--headless");
                    chromeHeadless.addArguments("--disable-gpu");
                    chromeHeadless.addArguments("--window-size=1920,1080");
                    try {
                        driverPool.set(new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), chromeHeadless));
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    }
                    break;

                case "remote_firefox_headless":   //hic bir browser acmadan teslerin calismasi islemleri arka planda yurut
                    FirefoxOptions firefoxHeadless = new FirefoxOptions();
                    firefoxHeadless.addArguments("--headless");
                    firefoxHeadless.addArguments("--width=1920");
                    firefoxHeadless.addArguments("--height=1080");
                    try {
                        driverPool.set(new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), firefoxHeadless));
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    }
            }
        }
        return driverPool.get();
    }

    public static void closeDriver(){
        if (driverPool != null){
            driverPool.get().quit();
            driverPool.remove();
        }
    }
}

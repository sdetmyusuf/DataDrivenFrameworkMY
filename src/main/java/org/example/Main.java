package org.example;

import basepackage.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
//        WebDriver driver = null;
//        try {
//            // Optionally set default browser: DriverManager.setDefaultBrowser(DriverManager.Browser.CHROME);
//            driver = DriverManager.getDriver();
//            driver.get("https://www.google.com");
//
//            for (int i = 1; i <= 5; i++) {
//                System.out.println("i = " + i);
//            }
//        } finally {
//            DriverManager.quitDriver();
//        }
        int count =2;
        int tes = 0;
        tes = tes+ 1+String.valueOf(2).length();
        System.out.println("Test print "+tes);
        BaseClass base = new BaseClass();

    }
}
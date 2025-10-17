package com.java.programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MainTest {

    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {
        
        driver = new ChromeDriver();

       SubClass subClass = new SubClass(driver);

       subClass.open();

       //Thread.sleep(5000);

       subClass.search("prem");


    }



}

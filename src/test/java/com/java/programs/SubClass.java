package com.java.programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SubClass {

    WebDriver driver;

    public SubClass(WebDriver driver) {

        this.driver = driver;

    }

    void open() {

        driver.get("https://google.com");
    }

    

    void search(String str){
        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys(str);

    }

}

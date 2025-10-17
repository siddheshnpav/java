package com.java.programs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class shareVB {



    public static void main(String[] args) {
        
        final String passwd = "a2K[lJbyOIjIX-Ak8;]S";

        ChromeOptions option = new ChromeOptions();

       // option.addArguments("--headless");

        WebDriver driver = new ChromeDriver(option);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get("https://share.virusbulletin.com/index.php/s/hmwwNNE9Q1qvXKJ?path=%2F");

        driver.findElement(By.cssSelector("#password")).sendKeys(passwd);
        driver.findElement(By.cssSelector("button#password-submit")).click();

      //  String text = driver.findElement(By.xpath("//td/span[@data-original-title='July 28, 2025 12:01 PM']")).getText();

        List<WebElement> lastUpdatedText = driver.findElements(By.cssSelector(".date"));

       // System.out.println(text);

        // if(!text.equalsIgnoreCase("2 months ago")){

        //     System.out.println("New Logs added");
        // }else{

        //     System.out.println("No any changes");
        // }

        for(WebElement text : lastUpdatedText){

           System.out.println(text.getText());

        }


        driver.quit();
    }
}

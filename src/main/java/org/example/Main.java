package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String URL = "https://demoqa.com";

        driver.get(URL);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        ElementAction elementAction = new ElementAction(driver, wait);

//        WebElement element = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//h5[text()='Elements']")));
  //      js.executeScript("arguments[0].scrollIntoView(true);", element);
//        assert element != null;
//        element.click();

        System.out.println("Нажимаю элемент через метод отельного класса");
        elementAction.clickElement(By.xpath("//h5[text()='Elements']"));
//      System.out.println("Нажал");
//
//
//        WebElement checkBoxElement = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//span[@class='text' and text()='Check Box']")));
//        js.executeScript("arguments[0].focus();", checkBoxElement);
//        js.executeScript("arguments[0].click();", checkBoxElement);

         System.out.println("Нажимаю чекбокс через метод отельного класса");
         elementAction.clickElement(By.xpath("//span[@class='text' and text()='Check Box']"));
         System.out.println("Нажал");

//        WebElement uncheckBoxElement = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//span[@class='rct-title']")));
//        js.executeScript("arguments[0].click();", uncheckBoxElement);

         System.out.println("Нажимаю АНчекбоксЭлемент через метод отельного класса");
         elementAction.clickElement(By.xpath("//span[@class='rct-title']"));
         System.out.println("Нажал");
//
//        WebElement arrowDropDown = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//*[@id=\"tree-node\"]/ol/li/span/button")));
//        js.executeScript("arguments[0].click();", arrowDropDown);

         System.out.println("Нажимаю главную стрелку через метод отельного класса");
         elementAction.clickElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/span/button"));
         System.out.println("Нажал");
//
        Thread.sleep(4000);
//
//        System.out.println("Нажимаю вложенную стрелку 1");
//        WebElement nestedArrowDropDown1 = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[1]/span/button")));
//        js.executeScript("arguments[0].click();", nestedArrowDropDown1);
//        System.out.println("Нажал вложенную стрелку 1");

        System.out.println("Нажимаю вложеннуюСтрелку1 через метод отельного класса");
        elementAction.clickElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[1]/span/button"));
        System.out.println("Нажал");
//
//        System.out.println("Нажимаю вложенную стрелку 2");
//        WebElement nestedArrowDropDown2 = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[2]/span/button")));
//        js.executeScript("arguments[0].click();", nestedArrowDropDown2);
//        System.out.println("Нажал вложенную стрелку 2");

        System.out.println("Нажимаю вложеннуюСтрелку2 через метод отельного класса");
        elementAction.clickElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[2]/span/button"));
        System.out.println("Нажал");
//
//        System.out.println("Нажимаю вложенную стрелку 3");
//        WebElement nestedArrowDropDown3 = wait.until(ExpectedConditions
//                .visibilityOfElementLocated(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[3]/span/button")));
//        js.executeScript("arguments[0].click();", nestedArrowDropDown3);
//        System.out.println("Нажал вложенную стрелку 3");

        System.out.println("Нажимаю вложеннуюСтрелку3 через метод отельного класса");
        elementAction.clickElement(By.xpath("//*[@id=\"tree-node\"]/ol/li/ol/li[3]/span/button"));
        System.out.println("Нажал");

        Thread.sleep(5000);
        driver.close();


    }
}
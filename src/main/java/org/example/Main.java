package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        WebDriver chrome = new ChromeDriver();
        Actions action = new Actions(chrome);
        WebDriverWait waiting = new WebDriverWait(chrome, Duration.ofSeconds(2));
        chrome.manage().window().maximize();

        chrome.get("https://patifon.ua/");

        WebElement searchField = chrome.findElement(By.id("search-input"));
        searchField.sendKeys("Samsung" + Keys.ENTER);

        WebElement addToCart1 = waiting.until (ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Samsung A566 Galaxy A56 8/256Gb (Awesome Light Gray) EU  - Міжнародний']//ancestor::div[@class='product']//*[@class='icon-cart']")));
        addToCart1.click(); // додаємо телефон в кошик одразу, не відкриваючи сторінку телефона
        WebElement closeCart1 = waiting.until (ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'mfp-close')]")));
        Thread.sleep(2000); // знаю, що не треба, просто надто швидко закривався кошик
        closeCart1.click();
// тут можна було б не мудохатись, а використати команду navigate.back або navigate.refresh?

        WebElement catalog = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'header__catalog') and contains(., 'Каталог товарів')]")));
        action.moveToElement(catalog).perform(); //просто було цікаво мувами по меню попереходити, а не кліками
        WebElement catalog1 = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'nav__link') and contains(., 'Телевізори, фото, відео')]")));
        action.moveToElement(catalog1).perform();
        WebElement catalog1tv = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'televizorivideopleeri/televizori')]")));
        action.moveToElement(catalog1tv).click().perform(); //тут треба порада стосовно xpath і розумію, що назви елементів дибільні, але вже як є
        WebElement tvLG = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Телевізор LG 43UR75006LK']//ancestor::div[@class='product']//*[@class='icon-cart']")));
        tvLG.click();
        WebElement contBuying = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='button' and @href='/checkout']"))); // чи норм xpath з використанням href?
        contBuying.click();

        WebElement userName = chrome.findElement(By.id("order-user_name"));
        userName.sendKeys("Михайло");
        WebElement lastName = chrome.findElement(By.id("order-last_name"));
        lastName.sendKeys("Дем'янович");
        WebElement phoneNumber = chrome.findElement(By.id("order-telephone"));
        phoneNumber.sendKeys("0988641210");

        WebElement regionSelect = waiting.until(ExpectedConditions.elementToBeClickable(By.id("order-postregion")));
        new Select(regionSelect).selectByVisibleText("Рівненська");

        waiting.until(ExpectedConditions.textToBePresentInElementLocated(By.id("order-postcity"), "Рівне"));
        WebElement citySelect = waiting.until(ExpectedConditions.elementToBeClickable(By.id ("order-postcity")));
        new Select(citySelect).selectByVisibleText("Рівне");

        waiting.until(ExpectedConditions.textToBePresentInElementLocated(By.id("order-postaddress"), "Відділення №37"));
        WebElement warehouseSelect = waiting.until(ExpectedConditions.elementToBeClickable(By.id("order-postaddress")));
        new Select(warehouseSelect).selectByVisibleText("Відділення №37 (до 30 кг на одне місце ): вул. Соборна, 275");

        WebElement paymentType = waiting.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='Order[payment_type]']/following-sibling::label[contains(.,'Оплата на карту (без комісії)')]")));
        paymentType.click();


    }
}

      //  WebElement addToCart = chrome.findElement(By.xpath("//a[contains(@onclick, '135448')]"));
       // JavascriptExecutor js = (JavascriptExecutor) chrome;
       // js.executeScript("arguments[0].click();", addToCart);



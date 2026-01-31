
package com.tqa.robot;

import java.awt.Robot;
import java.awt.event.InputEvent;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RobotMouseTest {

    @Test
    void robotMovementTest() throws Exception {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com");

        Thread.sleep(3000); // Wait for browser

        Robot robot = new Robot();
        robot.setAutoDelay(1000);

        // Big visible movements
        robot.mouseMove(100, 100);
        robot.mouseMove(500, 200);
        robot.mouseMove(800, 400);

        // Click
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);

        Thread.sleep(3000);
        driver.quit();
    }
}

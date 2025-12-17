package com.sauce.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnStep {
WebDriver driver;
	public void login(){
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//*[@id='user-name']")).sendKeys("visual_user");
		driver.findElement(By.xpath("//*[@type='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//*[@name='login-button']")).click();
		driver.findElement(By.xpath("(//*[@type='button'])[1]")).click();
	    boolean Logout = driver.findElement(By.xpath("//*[@id='logout_sidebar_link']")).isDisplayed();
		System.out.println("Logout btn is visible: "+Logout);
		
	}
	
	public static void main(String[] args) {
		LearnStep obj = new LearnStep();
		obj.login();
			
	}
	
}

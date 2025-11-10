package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class Runner extends Base_Class {

	public static void main(String[] args) {
   
		launchBrowser("chrome");
		launchUrl("https://www.google.com/?zx=1762427496198&no_sw_cr=1");
		WebElement element = driver.findElement(By.name("rose"));
		passInput(element, "Rose");
		
		
			
	}

	
		
	}

	

	



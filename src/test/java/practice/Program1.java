package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Program1 {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

		driver.findElement(By.id("datepicker")).click();

		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ui-datepicker-div")));

		String aMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String aYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

		while(!(aMonth.equals("August") && aYear.equals("2026")))
		{
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			aMonth  = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			aYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

		}

		driver.findElement(By.xpath("//a[text()='18']")).click();
	}  


}



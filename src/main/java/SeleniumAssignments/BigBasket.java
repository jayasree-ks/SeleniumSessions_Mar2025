package SeleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class BigBasket {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
		
		By menu = By.xpath("//button[@id='headlessui-menu-button-:Ramkj6:']");
		WebElement CategMenu = driver.findElement(menu);
		CategMenu.click();
		
		displayofallcategories();
	}
	
	public static void displayofallcategories() throws InterruptedException {
		Actions act = new Actions(driver);
		
		List<WebElement> categList = driver.findElements(By.xpath("//*[@id='headlessui-menu-items-:Rimkj6:']/nav/ul[1]/li/a"));
		
		for(WebElement e:categList) {
			String text = e.getText();
			System.out.println("******"+text+"******");
			act.moveToElement(e).perform();			
			Thread.sleep(1000);
			
			List<WebElement> categList2 = driver.findElements(By.xpath("//*[@id='headlessui-menu-items-:Rimkj6:']/nav/ul[2]/li/a"));
			for(WebElement i: categList2) {
				String text2 = i.getText();
				System.out.println("***"+text2+"***");
				act.moveToElement(i).perform();
				
				List<WebElement> categList3 = driver.findElements(By.xpath("//*[@id='headlessui-menu-items-:Rimkj6:']/nav/ul[3]/li/a"));
				for(WebElement x: categList3) {
					String text3 = x.getText();
					System.out.println(text3);
					
			  }
			}
		}
			
	}
		
		
//		driver.findElement(menuLevel1).click();
//		Thread.sleep(1000);
		
		
	//	for(int i=0; i<)
		
	}



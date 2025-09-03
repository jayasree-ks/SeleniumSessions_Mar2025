package SeleniumAssignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonSearch {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		
		Thread.sleep(4000);
		
		By searchlocator = By.id("twotabsearchtextbox");
		By suggestionslocator = By.xpath("//div[@id=\"sac-autocomplete-results-container\"]//div[contains(@aria-label,'indoor plants')]");
				
				
		doSearch(searchlocator, "indoor plants", suggestionslocator,"live");
	}

	public static void doSearch(By searchlocator, String searchtext, By suggestionslocator, String suggestionsValue) throws InterruptedException {
			driver.findElement(searchlocator).sendKeys(searchtext);
			
			Thread.sleep(4000);
            
           List<WebElement> suggList = driver.findElements(suggestionslocator);
           System.out.println("total number of suggestions: " +suggList.size());
           
           for (WebElement e : suggList) {
   			String text = e.getText();
   			System.out.println(text);
   			if (text.contains(suggestionsValue)) {
   				e.click();
   				break;
   			}
   		}
           

	}

}

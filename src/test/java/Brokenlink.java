import java.io.IOException;
import java.net.URL;
import java.net.http.HttpConnectTimeoutException;
import java.time.Duration;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Brokenlink {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/status_codes");
		
		List<WebElement> we=driver.findElements(By.tagName("a"));
		
		for(WebElement link:we)
		{
			String url=link.getAttribute("href");
			System.out.println(url);
			if(url==null || url.isEmpty())
			{
				continue;
			}
			URL url1=new URL(url);
			
			HttpsURLConnection connection=(HttpsURLConnection)url1.openConnection();
			
		connection.setConnectTimeout(5000);
		connection.connect();
		
		int responsecode=connection.getResponseCode();
		if(responsecode==400)
		{
			System.out.println("broken link");
		}
		else
		{
			System.out.println("Not broken link");
		}
		
	}

}
}

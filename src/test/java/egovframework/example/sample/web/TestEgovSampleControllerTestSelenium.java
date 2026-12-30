package egovframework.example.sample.web;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * [게시판] 셀레늄 단위 테스트
 *
 * @author 이백행
 * @since 2024.09.03
 */
class TestEgovSampleControllerTestSelenium {

	@Test
	void test() {
		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--headless", "--window-size=1440,1000"));
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			driver.get("http://127.0.0.1:8080/egovframe-web-sample/");
			driver.findElement(By.cssSelector("button[onclick*='sampleCreate']")).click();

			String now = LocalDateTime.now().toString();
			String description = "test 이백행 설명 " + now;
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("test 이백행 카테고리명 " + now);
			new Select(driver.findElement(By.id("useYn"))).selectByValue("N");
			driver.findElement(By.id("description")).sendKeys(description);
			driver.findElement(By.id("regUser")).sendKeys("test");
			driver.findElement(By.cssSelector("button[onclick*='sampleAdd']")).click();
			wait.until(ExpectedConditions.alertIsPresent()).accept();

			By firstDescription = By.cssSelector("#content_pop .sample-list-table tbody > tr:first-child > td:nth-child(4)");
			assertEquals(description, wait.until(ExpectedConditions.visibilityOfElementLocated(firstDescription)).getText().trim(),
					"게시판 등록 화면 실패");
		} finally {
			driver.quit();
		}
	}
}

package Fileconvert;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Fileconvert {
	
	ChromeDriver driver ;
	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ilovepdf.com/index.php");
	}
	@Test(groups="Pdf_Word")
	public void Pdf_Word() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='PDF to Word']")));
		WebElement pdfword = driver.findElement(By.xpath("//a[@title='PDF to Word']"));
		pdfword.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='pickfiles']")));
		WebElement selectpdf = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectpdf.click();
		fileUpload("C:\\Users\\RAHUL\\Downloads\\VI SCIE.pdf");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='processTask']")));
		WebElement convert = driver.findElement(By.xpath("//button[@id='processTask']"));
		convert.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='download']")));
		WebElement download = driver.findElement(By.xpath("//div[@id='download']"));
		download.click();
		File p = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(p, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(200);
		System.out.println("Downloaded file");
	}
	
	private void fileUpload(String filepath) throws Exception {
		StringSelection str = new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
	    Thread.sleep(1000);
		Robot robo = new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.delay(1000);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		robo.delay(1000);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
	}
	@Test (groups="Word_Pdf")
	public void Word_Pdf() throws Exception {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Word to PDF']")));
		WebElement wordpdf = driver.findElement(By.xpath("//a[@title='Word to PDF']"));
		wordpdf.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='pickfiles']")));
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\Cover Letter.docx");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id='processTask']")));
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='download']")));
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		Thread.sleep(2000);
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		System.out.println("Downloaded file");
	}
	@Test (groups="PDF_PPT")
	public void pdf_Ppt() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement wordpdf = driver.findElement(By.xpath("//a[@title='PDF to PowerPoint']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\luminar\\Method overriding.pdf");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(2000);
		System.out.println("Downloaded file");
	}
	
	@Test (groups="PDF_Excel")
	public void pdf_excel() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement wordpdf = driver.findElement(By.xpath("//*[@title='PDF to Excel']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\luminar\\Method overriding.pdf");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(2000);
		System.out.println("Downloaded file");
	}
	
	@Test (groups="PPT_PDF")
	public void pPT_PDF() throws Exception {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		js.executeScript("window.scrollBy(0,200)");
		WebElement wordpdf = driver.findElement(By.xpath("//a[@title='PowerPoint to PDF']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Downloads\\INTRODUCTION JAVA.pptx");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(3000);
		System.out.println("Downloaded file");
	}
	
	@Test (groups="Excel_PDF")
	public void Excel_PDF() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement wordpdf = driver.findElement(By.xpath("//*[@title='Excel to PDF']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\luminar\\rediff_report.xlsx");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(2000);
		System.out.println("Downloaded file");
	}
	
	@Test (groups="JPG_PDF")
	public void JPG_PDF() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement wordpdf = driver.findElement(By.xpath("//*[@title='JPG to PDF']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\luminar\\Schema_page-0001.jpg");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		Thread.sleep(200);
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(2000);
		System.out.println("Downloaded file");
	
	}
	
	@Test (groups="PDF_JPG")
	public void PDF_JPG() throws Exception {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement wordpdf = driver.findElement(By.xpath("//*[@title='PDF to JPG']"));
		wordpdf.click();
		WebElement selectword = driver.findElement(By.xpath("//a[@id='pickfiles']"));
		selectword.click();
		fileUpload("C:\\Users\\RAHUL\\Desktop\\luminar\\Method overriding.pdf");
		WebElement convertword = driver.findElement(By.xpath("//button[@id='processTask']"));
		convertword.click();
		WebElement downloadpdf = driver.findElement(By.xpath("//div[@id='download']"));
		downloadpdf.click();
		File w = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(w, new File("C:\\Users\\RAHUL\\Desktop\\luminar\\download.png"));
		Thread.sleep(2000);
		System.out.println("Downloaded file");
	}
	@AfterMethod(alwaysRun=true)
	public void close() throws Exception {
		Thread.sleep(400);
		driver.close();
	}



}

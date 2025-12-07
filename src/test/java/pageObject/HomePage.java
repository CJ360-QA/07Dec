package pageObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import actionDriver.Impl;

public class HomePage extends CommonPage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='text']/following::button[text()='text']")
	WebElement input;
	@FindBy(xpath = "//a[@name='txt']/following-sibling::div[@id='text' and @name='text']")
	WebElement box2;
	@FindBy(xpath = "//img[contains(@id, 'text')]/preceding::span[starts-with(text(), 'it')]")
	WebElement txt2;
	@FindBy(xpath = "//select[normalize-space()='tss']/preceding-sibling::option[@id='text']")
	WebElement sel;
	@FindBy(xpath = "(//label[@id='text'])[2]")
	WebElement index;
	@FindBy(xpath = "//li[@id='text']/parent::a/[preceding::div[@id='text']")
	WebElement par;
	@FindBy(xpath = "//h2[@id='text']/ancestor::*")
	WebElement star;
	@FindBy(xpath = "//table[@id='rs']/tbody/tr")
	WebElement rows;
	@FindBy(xpath = "//table[@id='rd']/thead/tr/th")
	WebElement header;
	@FindBy(xpath = "//table[@id='text']/tbody/tr[2]/td[3]")
	WebElement data;
	@FindBy(xpath = "//span[@id='text']/child::*")
	WebElement child;
	@FindBy(xpath = "//div[@name='txt']/descendant::*")
	WebElement des;
	@FindBy(xpath = "span[id='text']")
	WebElement span;

	public void isVerified() {
		Impl a = new Impl();
		a.isVisible(input);
		a.isVisible(sel);
	}

	public LoginPage login(String txt, String pass) {

		int attempt = 0;
		int retry = 3;
		while (attempt < retry) {
			try {
				input.sendKeys(txt);
				box2.sendKeys(pass);
				txt2.click();
			} catch (StaleElementReferenceException e) {
				attempt++;
			}
		}

		return new LoginPage(driver);
	}

	public boolean isSelect() {
		boolean fl = txt2.isSelected();
		Select slt = new Select(txt2);
		List<WebElement> opts = slt.getOptions();
		for (int i = 0; i < opts.size(); i++) {
			String txt = opts.get(i).getText();
			if (opts.get(i).isSelected()) {
				System.out.println("these options are selected:" + txt);
			}
		}

		return fl;
	}

	public boolean isDisplayed() {
		boolean fl = txt2.isDisplayed();

		return fl;
	}

	public boolean isEnabled() {
		boolean fl = txt2.isEnabled();

		return fl;
	}

	public boolean multiple() {

		Select slt = new Select(txt2);
		boolean fl = slt.isMultiple();
		return fl;
	}

	public void drpdwn() {
		Select slt = new Select(txt2);
		slt.selectByVisibleText("Indian");

		slt.selectByIndex(2);
		slt.selectByValue("pal");

		List<WebElement> opts = slt.getOptions();
		List<WebElement> allselected = slt.getOptions();

		for (int i = 0; i < opts.size(); i++) {
			String txt = opts.get(i).getText();
			System.out.println("these are the options:" + txt);
			if (txt.contains("indian") || txt.startsWith("asia") || txt.endsWith("an") || txt.length() == 4) {
				slt.selectByVisibleText(txt);
			}

		}
	}

	public void dups() {
		Select slt = new Select(txt2);

		List<WebElement> opts = slt.getOptions();
		int dup = 0;
		boolean fl = false;
		String s2 = "";
		for (int i = 0; i < opts.size(); i++) {
			String txt = opts.get(i).getText();
			for (int j = i + 1; j < opts.size(); j++) {
				String txt2 = opts.get(j).getText();

				if (txt.equals(txt2)) {
					dup++;
					fl = true;
				}
			}

			if (!s2.contains(txt)) {
				if (dup > 1) {
					s2 = s2 + txt + "=" + dup;
				} else {
					System.out.println("no dup");
				}
			}
		}
	}

	public void multiSelect() {
		Select slt = new Select(txt2);

		List<WebElement> opts = slt.getOptions();
		List<String> items = new ArrayList<>();
		for (int i = 0; i < opts.size(); i++) {
			items.add(opts.get(i).getText());
			opts.get(i).click();
		}
		List<String> sorted = new ArrayList<>(items);

		Collections.sort(sorted);

		if (items.equals(sorted)) {
			System.out.println("sorted");
		} else {
			System.out.println("not sorted");
		}

		System.out.println(sorted.get(sorted.size() - 2));

	}

}

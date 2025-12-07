package actionDriver;

import org.openqa.selenium.WebElement;

public interface Interf1 {

	int a=100;
	
	public boolean isVisible(WebElement el1);
	public void isVisiblmultiple(WebElement el1);
	public boolean verifyTxt(WebElement el1, String txt);
	
	default void isEnable(String txt) {
		System.out.println(txt+" default");
	}
	
	static void isEmpty(String txt) {
		System.out.println(txt+" static");
	}
	
}

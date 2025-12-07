package actionDriver;

import org.openqa.selenium.WebElement;

public class Impl implements Interf1{

	@Override
	public boolean isVisible(WebElement el1) {
		boolean fl=false;
		
		if(el1.isDisplayed()) {
			fl=true;
		}
		
		return fl;
	}

	@Override
	public void isVisiblmultiple(WebElement el1) {
        boolean fl=false;
		
		if(el1.isDisplayed()) {
			fl=true;
		}
		
	
	}

	@Override
	public boolean verifyTxt(WebElement el1, String txt) {
boolean fl=false;
		
		if(el1.getText().contains(txt)) {
			fl=true;
		}
		
		return fl;
	}
	
	public static void Main(String [] args) {
		
		Interf1 f1=new Impl();
		f1.isEnable("kabi");
		
		Interf1.isEmpty("kabi");
		
	}
	
	

}

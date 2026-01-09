package today;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) {
		String name= "Aman Saxena";
		for(int i=0;i<name.length();i++) {
			System.out.print(name.charAt(i));
		}
		for(int j=name.length()-1;j>=0;j--) {
			System.out.print(name.charAt(j));
		}

	}

}

package JavaBasics;

import java.awt.AWTException;
import java.awt.Robot;

public class MouseMove {
	
	public static void main(String[] args) throws AWTException, InterruptedException {
		Robot rb = new Robot();
		double count = 0.5;
		for (int i = 0; i < 1000; i++) {
			if (i % 2 == 0) {
				rb.mouseMove(318, 200);  
				Thread.sleep(30000);
			} else {                    
				rb.mouseMove(900, 400);
				Thread.sleep(30000);
			}
			System.out.println("Minutes : " + count);	
			count = count + 0.5;
		}
	}
}
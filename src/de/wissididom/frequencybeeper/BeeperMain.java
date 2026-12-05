package de.wissididom.frequencybeeper;

public class BeeperMain {
	
	public static void main(String[] args) throws InterruptedException {
		BeepAPI.Beep();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		BeepTest.TestAll();
	}
}

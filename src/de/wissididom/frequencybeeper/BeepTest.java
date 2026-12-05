package de.wissididom.frequencybeeper;

public class BeepTest {
	
	public static void TestAll() throws InterruptedException {
		for (BeepAPI.WaveType waveType : BeepAPI.WaveType.values()) {
			System.out.println("Mary had a little lamb");
			BeepTest.TestMaryHadALittleLamb(waveType);
			Thread.sleep(5000);
			System.out.println("Twinkle Twinkle");
			BeepTest.TestTwinkleTwinkle(waveType);
			Thread.sleep(5000);
			System.out.println("Ode to Joy");
			BeepTest.TestOdeToJoy(waveType);
			Thread.sleep(5000);
			System.out.println("When the Saints Go Marching in");
			BeepTest.TestWhenTheSaintsGoMarchingIn(waveType);
			Thread.sleep(5000);
			System.out.println("Frere Jacques");
			BeepTest.TestFrereJacques(waveType);
			Thread.sleep(5000);
			System.out.println("Row, Row, Row Your Boat");
			BeepTest.TestRowRowRowYourBoat(waveType);
			Thread.sleep(5000);
			System.out.println("Yankee Doodle");
			BeepTest.TestYankeeDoodle(waveType);
			Thread.sleep(5000);
			System.out.println("Amazing Grace");
			BeepTest.TestAmazingGrace(waveType);
			Thread.sleep(5000);
			System.out.println("The Entertainer");
			BeepTest.TestTheEntertainer(waveType);
			Thread.sleep(5000);
			System.out.println("Old Mac Donald");
			BeepTest.TestOldMacDonald(waveType);
			Thread.sleep(5000);
			System.out.println("Silent Night");
			BeepTest.TestSilentNight(waveType);
			Thread.sleep(5000);
			System.out.println("Jingle Bells");
			BeepTest.TestJingleBells(waveType);
			Thread.sleep(5000);
			System.out.println("Fuer Elise");
			BeepTest.TestFuerElise(waveType);
		}
	}
	
	public static void TestMaryHadALittleLamb() {
		BeepTest.TestMaryHadALittleLamb(BeepAPI.WaveType.SINE);
	}
	
	public static void TestMaryHadALittleLamb(BeepAPI.WaveType waveType) {
		BeepNote[] mary = {
			new BeepNote(659, 300), // E
			new BeepNote(587, 300), // D
			new BeepNote(523, 300), // C
			new BeepNote(587, 300), // D
			new BeepNote(659, 300), // E
			new BeepNote(659, 300),
			new BeepNote(659, 600),
			new BeepNote(587, 300),
			new BeepNote(587, 300),
			new BeepNote(587, 600),
			new BeepNote(659, 300),
			new BeepNote(784, 300), // G
			new BeepNote(784, 600),
			new BeepNote(659, 300),
			new BeepNote(587, 300),
			new BeepNote(523, 300),
			new BeepNote(587, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 300),
			new BeepNote(587, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 300),
			new BeepNote(523, 600)
		};
		BeepSongPlayer.Play(mary, waveType);
	}
	
	public static void TestTwinkleTwinkle() {
		BeepTest.TestTwinkleTwinkle(BeepAPI.WaveType.SINE);
	}
	
	public static void TestTwinkleTwinkle(BeepAPI.WaveType waveType) {
		BeepNote[] twinkle = {
			new BeepNote(523, 300), // C
			new BeepNote(523, 300),
			new BeepNote(784, 300), // G
			new BeepNote(784, 300),
			new BeepNote(880, 300), // A
			new BeepNote(880, 300),
			new BeepNote(784, 600), // G

			new BeepNote(698, 300), // F
			new BeepNote(698, 300),
			new BeepNote(659, 300), // E
			new BeepNote(659, 300),
			new BeepNote(587, 300), // D
			new BeepNote(587, 300),
			new BeepNote(523, 600), // C

			// Repeat section
			new BeepNote(784, 300),
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 600),

			new BeepNote(784, 300),
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 600),

			new BeepNote(523, 300),
			new BeepNote(523, 300),
			new BeepNote(784, 300),
			new BeepNote(784, 300),
			new BeepNote(880, 300),
			new BeepNote(880, 300),
			new BeepNote(784, 600),

			new BeepNote(698, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 300),
			new BeepNote(587, 300),
			new BeepNote(523, 600)
		};
		BeepSongPlayer.Play(twinkle, waveType);
	}
	
	public static void TestOdeToJoy() {
		BeepTest.TestOdeToJoy(BeepAPI.WaveType.SINE);
	}
	
	public static void TestOdeToJoy(BeepAPI.WaveType waveType) {
		BeepNote[] odeToJoy = {
			new BeepNote(659, 300), // E
			new BeepNote(659, 300),
			new BeepNote(698, 300), // F
			new BeepNote(784, 300), // G
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 300), // D
			new BeepNote(523, 300), // C
			new BeepNote(523, 300),

			new BeepNote(587, 300),
			new BeepNote(659, 300),
			new BeepNote(659, 450),
			new BeepNote(587, 150),
			new BeepNote(587, 600),

			new BeepNote(659, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 300),
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 300),
			new BeepNote(523, 300),
			new BeepNote(523, 300),

			new BeepNote(587, 300),
			new BeepNote(659, 300),
			new BeepNote(587, 450),
			new BeepNote(523, 150),
			new BeepNote(523, 600)
		};
		BeepSongPlayer.Play(odeToJoy, waveType);
	}
	
	public static void TestWhenTheSaintsGoMarchingIn() {
		BeepTest.TestWhenTheSaintsGoMarchingIn(BeepAPI.WaveType.SINE);
	}
	
	public static void TestWhenTheSaintsGoMarchingIn(BeepAPI.WaveType waveType) {
		BeepNote[] saints = {
			new BeepNote(523, 300), // C
			new BeepNote(659, 300), // E
			new BeepNote(698, 300), // F
			new BeepNote(784, 600), // G

			new BeepNote(523, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 600),

			new BeepNote(523, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 300),
			new BeepNote(880, 300),
			new BeepNote(784, 300),
			new BeepNote(698, 600),

			new BeepNote(523, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 600),

			new BeepNote(523, 300),
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 600)
		};
		BeepSongPlayer.Play(saints, waveType);
	}
	
	public static void TestFrereJacques() {
		BeepTest.TestFrereJacques(BeepAPI.WaveType.SINE);
	}
	
	public static void TestFrereJacques(BeepAPI.WaveType waveType) {
		BeepNote[] jacques = {
			new BeepNote(523, 300), // C
			new BeepNote(587, 300), // D
			new BeepNote(659, 300), // E
			new BeepNote(523, 300),
			new BeepNote(523, 300),
			new BeepNote(587, 300),
			new BeepNote(659, 300),
			new BeepNote(523, 300),

			new BeepNote(659, 300),
			new BeepNote(698, 300), // F
			new BeepNote(784, 600), // G
			new BeepNote(659, 300),
			new BeepNote(698, 300),
			new BeepNote(784, 600),

			new BeepNote(784, 300),
			new BeepNote(880, 300), // A
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(523, 600),

			new BeepNote(784, 300),
			new BeepNote(880, 300),
			new BeepNote(784, 300),
			new BeepNote(698, 300),
			new BeepNote(659, 300),
			new BeepNote(523, 600)
		};
		BeepSongPlayer.Play(jacques, waveType);
	}
	
	public static void TestRowRowRowYourBoat() {
		BeepTest.TestRowRowRowYourBoat(BeepAPI.WaveType.SINE);
	}
	
	public static void TestRowRowRowYourBoat(BeepAPI.WaveType waveType) {
		BeepNote[] rowRowRow = {
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("E4", 600),

			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("F4", 300),
			BeepAPI.ConvertNote("G4", 600),

			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("G3", 300),
			BeepAPI.ConvertNote("G3", 600),

			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("G3", 300),
			BeepAPI.ConvertNote("G3", 600)
		};
		BeepSongPlayer.Play(rowRowRow, waveType);
	}
	
	public static void TestYankeeDoodle() {
		BeepTest.TestYankeeDoodle(BeepAPI.WaveType.SINE);
	}
	
	public static void TestYankeeDoodle(BeepAPI.WaveType waveType) {
		BeepNote[] yankeeDoodle = {
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("F4", 300),
			BeepAPI.ConvertNote("G4", 600),

			BeepAPI.ConvertNote("G4", 300),
			BeepAPI.ConvertNote("F4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("C4", 600),

			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("F4", 300),
			BeepAPI.ConvertNote("G4", 300),
			BeepAPI.ConvertNote("A4", 300),
			BeepAPI.ConvertNote("G4", 300),
			BeepAPI.ConvertNote("F4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("C4", 600)
		};
		BeepSongPlayer.Play(yankeeDoodle, waveType);
	}
	
	public static void TestAmazingGrace() {
		BeepTest.TestAmazingGrace(BeepAPI.WaveType.SINE);
	}
	
	public static void TestAmazingGrace(BeepAPI.WaveType waveType) {
		BeepNote[] amazingGrace = {
			BeepAPI.ConvertNote("G4", 500),
			BeepAPI.ConvertNote("B4", 500),
			BeepAPI.ConvertNote("D5", 500),
			BeepAPI.ConvertNote("G5", 1000),

			BeepAPI.ConvertNote("F#5", 500),
			BeepAPI.ConvertNote("E5", 500),
			BeepAPI.ConvertNote("D5", 1000),

			BeepAPI.ConvertNote("B4", 500),
			BeepAPI.ConvertNote("G4", 500),
			BeepAPI.ConvertNote("D4", 1000)
		};
		BeepSongPlayer.Play(amazingGrace, waveType);
	}
	
	public static void TestTheEntertainer() {
		BeepTest.TestTheEntertainer(BeepAPI.WaveType.SINE);
	}
	
	public static void TestTheEntertainer(BeepAPI.WaveType waveType) {
		BeepNote[] entertainer = {
			BeepAPI.ConvertNote("D5", 300),
			BeepAPI.ConvertNote("E5", 300),
			BeepAPI.ConvertNote("F#5", 300),
			BeepAPI.ConvertNote("A5", 300),

			BeepAPI.ConvertNote("F#5", 300),
			BeepAPI.ConvertNote("E5", 300),
			BeepAPI.ConvertNote("D5", 600)
		};
		BeepSongPlayer.Play(entertainer, waveType);
	}
	
	public static void TestOldMacDonald() {
		BeepTest.TestOldMacDonald(BeepAPI.WaveType.SINE);
	}
	
	public static void TestOldMacDonald(BeepAPI.WaveType waveType) {
		BeepNote[] oldMacDonald = {
			BeepAPI.ConvertNote("G4", 400),
			BeepAPI.ConvertNote("G4", 400),
			BeepAPI.ConvertNote("D4", 400),
			BeepAPI.ConvertNote("E4", 400),

			BeepAPI.ConvertNote("G4", 800),

			BeepAPI.ConvertNote("G4", 400),
			BeepAPI.ConvertNote("G4", 400),
			BeepAPI.ConvertNote("D4", 400),
			BeepAPI.ConvertNote("E4", 400),

			BeepAPI.ConvertNote("G4", 800)
		};
		BeepSongPlayer.Play(oldMacDonald, waveType);
	}
	
	public static void TestSilentNight() {
		BeepTest.TestSilentNight(BeepAPI.WaveType.SINE);
	}
	
	public static void TestSilentNight(BeepAPI.WaveType waveType) {
		BeepNote[] silentNight = {
			BeepAPI.ConvertNote("G4", 600),
			BeepAPI.ConvertNote("A4", 600),
			BeepAPI.ConvertNote("G4", 1200),

			BeepAPI.ConvertNote("E4", 600),
			BeepAPI.ConvertNote("G4", 600),
			BeepAPI.ConvertNote("F4", 1200)
		};
		BeepSongPlayer.Play(silentNight, waveType);
	}
	
	public static void TestJingleBells() {
		BeepTest.TestJingleBells(BeepAPI.WaveType.SINE);
	}
	
	public static void TestJingleBells(BeepAPI.WaveType waveType) {
		BeepNote[] jingleBells = {
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("E4", 600),

			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("E4", 600),

			BeepAPI.ConvertNote("E4", 300),
			BeepAPI.ConvertNote("G4", 300),
			BeepAPI.ConvertNote("C4", 300),
			BeepAPI.ConvertNote("D4", 300),
			BeepAPI.ConvertNote("E4", 1200)
		};
		BeepSongPlayer.Play(jingleBells, waveType);
	}
	
	public static void TestFuerElise() {
		BeepTest.TestFuerElise(BeepAPI.WaveType.SINE);
	}
	
	public static void TestFuerElise(BeepAPI.WaveType waveType) {
		BeepNote[] furElise = {
			BeepAPI.ConvertNote("E5", 300),
			BeepAPI.ConvertNote("D#5", 300),
			BeepAPI.ConvertNote("E5", 300),
			BeepAPI.ConvertNote("D#5", 300),
			BeepAPI.ConvertNote("E5", 300),

			BeepAPI.ConvertNote("B4", 300),
			BeepAPI.ConvertNote("D5", 300),
			BeepAPI.ConvertNote("C5", 300),
			BeepAPI.ConvertNote("A4", 600)
		};
		BeepSongPlayer.Play(furElise, waveType);
	}
}

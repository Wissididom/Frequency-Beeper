package de.wissididom.frequencybeeper;

public class BeepNote {
	public final int frequency;
	public final int duration;
	
	public BeepNote(int frequency, int duration) {
		this.frequency = frequency;
		this.duration = duration;
	}
	
	public static final int REST = 0;
	
	public static BeepNote Rest(int duration) {
		return new BeepNote(REST, duration);
	}
}

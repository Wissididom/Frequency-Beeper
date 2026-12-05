package de.wissididom.frequencybeeper;

public class BeepSongPlayer {
	
	public static void Play(BeepNote[] song, BeepAPI.WaveType waveType) {
		for (BeepNote note : song) {
			if (note.frequency == BeepNote.REST) {
				try {
					Thread.sleep(note.duration);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			} else {
				BeepAPI.Beep(note.frequency, note.duration, waveType);
			}
		}
	}
}

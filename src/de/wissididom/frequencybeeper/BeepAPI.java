package de.wissididom.frequencybeeper;

import java.util.HashMap;
import java.util.Map;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

public class BeepAPI {
	private static final Map<String, Integer> baseFrequencies = new HashMap<>();
	
	static {
		BeepAPI.baseFrequencies.put("C", 261);
		BeepAPI.baseFrequencies.put("C#", 277);
		BeepAPI.baseFrequencies.put("D", 293);
		BeepAPI.baseFrequencies.put("D#", 311);
		BeepAPI.baseFrequencies.put("E", 329);
		BeepAPI.baseFrequencies.put("F", 349);
		BeepAPI.baseFrequencies.put("F#", 370);
		BeepAPI.baseFrequencies.put("G", 392);
		BeepAPI.baseFrequencies.put("G#", 415);
		BeepAPI.baseFrequencies.put("A", 440);
		BeepAPI.baseFrequencies.put("A#", 466);
		BeepAPI.baseFrequencies.put("B", 493);
	}
	
	public static BeepNote ConvertNote(String name, int durationMs) {
		name = name.toUpperCase().trim();
		if (name.equals("REST")) return BeepNote.Rest(durationMs);
		int octave = Character.getNumericValue(name.charAt(name.length() - 1));
		String note = name.substring(0, name.length() - 1);
		Integer baseFreq = BeepAPI.baseFrequencies.get(note);
		if (baseFreq == null) throw new IllegalArgumentException("Invalid note: " + name);
		double freq = baseFreq * Math.pow(2, octave - 4);
		return new BeepNote((int)Math.round(freq), durationMs);
	}
	
	public static void Beep() {
		BeepAPI.Beep(800, 200, WaveType.SINE);
	}
	
	public static void Beep(int frequency, int duration) {
		BeepAPI.Beep(frequency, duration, WaveType.SINE);
	}
	
	public static void Beep(int frequency, int duration, WaveType waveType) {
		float sampleRate = 44100;
		int numSamples = (int)((duration / 1000.0) * sampleRate);
		byte[] buffer = new byte[2 * numSamples];
		for (int i = 0; i < numSamples; i++) {
			double time = i / sampleRate;
			double value = 0;
			switch (waveType) {
				case SINE:
					value = Math.sin(2 * Math.PI * frequency * time);
					break;
				case SQUARE:
					value = Math.signum(Math.sin(2 * Math.PI * frequency * time));
					break;
				case TRIANGLE:
					value = 2 * Math.asin(Math.sin(2 * Math.PI * frequency * time)) / Math.PI;
					break;
				case SAWTOOTH:
					value = 2 * (time * frequency - Math.floor(0.5 + time * frequency));
					break;
			}
			// Convert from [-1.0, 1.0] to {-32767, 32767] for 16-bit audio
			short sample = (short)(value * Short.MAX_VALUE);
			buffer[2 * i] = (byte)(sample & 0xFF);
			buffer[2 * i + 1] = (byte)((sample >> 8) & 0xFF);
		}
		AudioFormat format = new AudioFormat(
			sampleRate, // Sample Rate
			16,         // Sample Size in Bits
			1,          // Channels (Mono)
			true,       // Signed
			false       // Little Endian
		);
		try {
			SourceDataLine line = AudioSystem.getSourceDataLine(format);
			line.open(format);
			line.start();
			line.write(buffer, 0, buffer.length);
			line.drain();
			line.stop();
			line.close();
		} catch (LineUnavailableException e) {
			e.printStackTrace();
		}
	}
	
	public enum WaveType {
		SINE,
		SQUARE,
		TRIANGLE,
		SAWTOOTH
	}
}

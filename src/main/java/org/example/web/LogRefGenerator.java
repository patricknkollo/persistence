package org.example.web;

import java.security.SecureRandom;

public final class LogRefGenerator {
	private static LogRefGenerator INSTANCE;

	private static final SecureRandom SECURE_RANDOM = new SecureRandom();
	private static final String LOGREF_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	private static final int LOGREF_SIZE = 5;

	private ThreadLocal<String> logRef = new ThreadLocal<>();

	private LogRefGenerator() {
	}

	/**
	 * Liefert die Singleton-Instanz dieses LogRefGenerator.
	 *
	 * @return die Singleton-Instanz
	 */
	public static LogRefGenerator getInstance() {
		synchronized (LogRefGenerator.class) {
			if (INSTANCE == null) {
				INSTANCE = new LogRefGenerator();
			}
		}
		return INSTANCE;
	}

	public void setLogRef() {
		StringBuilder randomLogRefString = new StringBuilder();
		for (int i = 0; i < LOGREF_SIZE; i++) {
			randomLogRefString.append(LOGREF_CHARS.charAt(SECURE_RANDOM.nextInt(LOGREF_CHARS.length())));
		}
		this.logRef.set(randomLogRefString.toString());
	}

	public void setLogRef(String logref) {
		this.logRef.set(logref);
	}

	public void resetLogRef() {
		this.logRef.remove();
	}

	public String getLogRef() {
		return this.logRef.get();
	}
}

package tests;

import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.mockito.Mockito.mockStatic;

public final class LoggerMockStaticHelper {

	private static MockedStatic<LoggerFactory> LOGGER_FACTORY = mockStatic(LoggerFactory.class);
	private static Logger LOGGER = Mockito.mock(Logger.class);

	static {
		LOGGER_FACTORY.when(() -> LoggerFactory.getLogger(Mockito.any(Class.class))).thenReturn(LOGGER);
	}

	public static Logger getLogger() {
		return LOGGER;
	}

	private LoggerMockStaticHelper() {
		// Nothing to do
	}
}

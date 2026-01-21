package org.example.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.AsyncHandlerInterceptor;

/**
 * Log Ref Interceptor: Neugenerierung einer Logref UUID bei den Request
 *
 */
@Component
public class LogRefInterceptor implements AsyncHandlerInterceptor {
	public static final String HEADER_LOGREF = "Logref";

	@Override
	public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull Object handler) {
		LogRefGenerator.getInstance().setLogRef();
		MDC.put(HEADER_LOGREF, LogRefGenerator.getInstance().getLogRef());
		return true;
	}

	@Override
	public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull Object handler, @Nullable Exception ex) {
		LogRefGenerator.getInstance().resetLogRef();
	}
}

package org.example.web;

import org.springframework.context.MessageSourceResolvable;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


/**
 * AppExceptionHandler Globales Loggen von Exceptions <br>
 * based on: <a href=
 * "http://bitbucket.webapp.sdst.sbaintern.de/projects/APOK_PBD1/repos/apok-kontakt-service/browse/src/main/java/de/arbeitsagentur/apok/kontakt/web/KontaktExceptionHandler.java">...</a>
 */
@ControllerAdvice
public class AppExceptionHandler extends ResponseEntityExceptionHandler{

	/**
	 * Flag ob bei RuntimeException Errors/Stacktrace mit an den Client gesendet
	 * werden.
	 */
	private boolean errorDetails = false;

	public AppExceptionHandler() {
		// public ctor. for spring, comment for sonar ;-)
	}

	/**
	 * interner Ctor. for unit tests
	 */
	AppExceptionHandler(boolean errorDetails) {
		this.errorDetails = errorDetails;
	}

	/**
     *  Behandlt die HandlerMethodValidationExceptions
	 * @param ex
     * @param headers
     * @param status
     * @param request
     * @return JSON-Response-Objekt für die Rückgabe an den Aufrufer.
	 */
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	@RequestMapping(produces = MediaTypes.HTTP_PROBLEM_DETAILS_JSON_VALUE)
	//@Override
	public ResponseEntity<Object> handleHandlerMethodValidationException(
			HandlerMethodValidationException ex,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request
	) {
		StringBuilder sb = new StringBuilder();
		for (MessageSourceResolvable error : ex.getAllErrors()) {
			sb.append(error.getDefaultMessage());
		}
		String details = sb.toString();
		String errorType = "Methoden Argument nicht valide";
		return ResponseEntity
				.status(status)
				.header(HttpHeaders.CONTENT_TYPE, MediaTypes.HTTP_PROBLEM_DETAILS_JSON_VALUE)
				.body(new ErrorDto(errorType, details , LogRefGenerator.getInstance().getLogRef()));
	}
}

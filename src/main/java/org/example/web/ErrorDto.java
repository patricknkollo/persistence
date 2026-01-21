package org.example.web;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.lang.Nullable;

import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ErrorDto extends RepresentationModel<ErrorDto> {

	private final String title;
	private final String detail;
	private final String logref;

	public ErrorDto(
			String title,
			String detail,
			String logref) {
		this.title = title;
		this.detail = detail;
		this.logref = logref;
	}

	public String getTitle() {
		return title;
	}

	public String getDetail() {
		return detail;
	}

	public String getLogref() {
		return logref;
	}

	@Override
	public boolean equals(@Nullable Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		if (!super.equals(o)) {
			return false;
		}
		ErrorDto errorDto = (ErrorDto) o;
		return Objects.equals(title, errorDto.title) &&
				Objects.equals(detail, errorDto.detail) &&
				Objects.equals(logref, errorDto.logref);
	}

	@Override
	public int hashCode() {
		return Objects.hash(super.hashCode(), title, detail, logref);
	}
}

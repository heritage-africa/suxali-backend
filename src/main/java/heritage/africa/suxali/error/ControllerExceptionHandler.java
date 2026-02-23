package heritage.africa.suxali.error;

import heritage.africa.suxali.common.SimpleResponse;
import heritage.africa.suxali.error.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerExceptionHandler {
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<SimpleResponse> handleAuthenticationException(ResourceNotFoundException resourceNotFoundException) {
		SimpleResponse simpleResponse = new SimpleResponse(resourceNotFoundException.getMessage());
		return new ResponseEntity<>(simpleResponse, HttpStatus.NOT_FOUND);
	}
}

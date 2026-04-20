package com.sau.travelpro3.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class globalExceptionHandler {

    @ExceptionHandler(value = resourceNotFoundException.class)
    public Object handleResourceNotFoundException(resourceNotFoundException ex, HttpServletRequest request){
        if (isPageRequest(request)) {
            return accessDeniedView();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new errorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }

    @ExceptionHandler(value = resourceAlreadyExistsException.class)
    public ResponseEntity<errorResponse> handleCustomerAlreadyExistsException(Exception ex){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new errorResponse(HttpStatus.CONFLICT.value(), ex.getMessage()));
    }

    @ExceptionHandler({MethodArgumentTypeMismatchException.class, MethodArgumentNotValidException.class})
    public Object handleBadRequestExceptions(Exception ex, HttpServletRequest request) {
        if (isPageRequest(request)) {
            return accessDeniedView();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new errorResponse(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }

    private boolean isPageRequest(HttpServletRequest request) {
        String requestedWith = request.getHeader("X-Requested-With");
        String accept = request.getHeader("Accept");
        return !"XMLHttpRequest".equalsIgnoreCase(requestedWith)
                && (accept == null || accept.contains("text/html"));
    }

    private ModelAndView accessDeniedView() {
        ModelAndView modelAndView = new ModelAndView("access-denied");
        modelAndView.setStatus(HttpStatus.FORBIDDEN);
        return modelAndView;
    }
}

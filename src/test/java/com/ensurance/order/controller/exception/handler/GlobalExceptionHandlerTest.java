package com.ensurance.order.controller.exception.handler;

import com.ensurance.order.exceptions.NotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleNotFound_returnsNotFoundStatusAndMessage() {
        var exception = new NotFoundException("Policy not found");

        var response = handler.handleNotFound(exception);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo("Policy not found");
    }

    @Test
    void handleValidationExceptions_returnsBadRequestWithFieldErrors() {
        var ex = mock(MethodArgumentNotValidException.class);
        var bindingResult = mock(BindingResult.class);
        var fieldError = new FieldError("insuranceRequestDTO", "productId", "productId must not be null");
        when(ex.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getAllErrors()).thenReturn(List.of(fieldError));

        var response = handler.handleValidationExceptions(ex);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody())
                .containsEntry("productId", "productId must not be null");
    }

    @Test
    void handleValidationExceptions_withMultipleErrors_returnsAllFields() {
        var ex = mock(MethodArgumentNotValidException.class);
        var bindingResult = mock(BindingResult.class);
        when(ex.getBindingResult()).thenReturn(bindingResult);
        when(bindingResult.getAllErrors()).thenReturn(List.of(
                new FieldError("dto", "productId", "productId must not be null"),
                new FieldError("dto", "personId", "personId must not be null")
        ));

        var response = handler.handleValidationExceptions(ex);

        assertThat(response.getBody())
                .containsEntry("productId", "productId must not be null")
                .containsEntry("personId", "personId must not be null");
    }
}

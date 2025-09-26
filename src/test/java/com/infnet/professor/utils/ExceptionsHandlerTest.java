package com.infnet.professor.utils;

import com.infnet.professor.responses.ResponseBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExceptionsHandlerTest {

    private ExceptionsHandler exceptionsHandler;

    @BeforeEach
    void setUp() {
        exceptionsHandler = new ExceptionsHandler();
    }


    @Test
    @DisplayName("Deve tratar ResponseStatusException com razão personalizada")
    void handleResponseStatusException_shouldReturnCustomReason() {
        String customReason = "Usuário não encontrado";
        ResponseStatusException exception = new ResponseStatusException(HttpStatus.NOT_FOUND, customReason);

        ResponseEntity<ResponseBase<Void>> response =
                exceptionsHandler.handleResponseStatusException(exception);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(customReason, response.getBody().getMessage());
        assertNull(response.getBody().getData());
    }

    @Test
    @DisplayName("Deve tratar ResponseStatusException sem razão e usar mensagem padrão")
    void handleResponseStatusException_shouldReturnDefaultMessageWhenReasonIsNull() {
        ResponseStatusException exception = new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR);

        ResponseEntity<ResponseBase<Void>> response =
                exceptionsHandler.handleResponseStatusException(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Erro inesperado", response.getBody().getMessage());
        assertNull(response.getBody().getData());
    }

    @Test
    @DisplayName("Deve tratar ResponseStatusException com diferentes status codes")
    void handleResponseStatusException_shouldHandleDifferentStatusCodes() {
        ResponseStatusException badRequestException =
                new ResponseStatusException(HttpStatus.BAD_REQUEST, "Dados inválidos");

        ResponseEntity<ResponseBase<Void>> badRequestResponse =
                exceptionsHandler.handleResponseStatusException(badRequestException);

        assertEquals(HttpStatus.BAD_REQUEST, badRequestResponse.getStatusCode());
        assertEquals("Dados inválidos", badRequestResponse.getBody().getMessage());

        ResponseStatusException forbiddenException =
                new ResponseStatusException(HttpStatus.FORBIDDEN, "Acesso negado");

        ResponseEntity<ResponseBase<Void>> forbiddenResponse =
                exceptionsHandler.handleResponseStatusException(forbiddenException);

        assertEquals(HttpStatus.FORBIDDEN, forbiddenResponse.getStatusCode());
        assertEquals("Acesso negado", forbiddenResponse.getBody().getMessage());
    }

    @Test
    @DisplayName("Deve manter ordem dos campos de erro em validation exception")
    void handleValidationErrors_shouldMaintainFieldErrorOrder() {
        MethodArgumentNotValidException mockException = mock(MethodArgumentNotValidException.class);
        BindingResult mockBindingResult = mock(BindingResult.class);

        FieldError fieldError1 = new FieldError("user", "firstName", "Campo obrigatório");
        FieldError fieldError2 = new FieldError("user", "lastName", "Muito curto");
        FieldError fieldError3 = new FieldError("user", "email", "Formato inválido");

        when(mockException.getBindingResult()).thenReturn(mockBindingResult);
        when(mockBindingResult.getFieldErrors()).thenReturn(List.of(fieldError1, fieldError2, fieldError3));

        ResponseEntity<ResponseBase<Map<String, String>>> response =
                exceptionsHandler.handleValidationErrors(mockException);

        Map<String, String> errors = response.getBody().getData();
        assertEquals(3, errors.size());
        assertTrue(errors.containsKey("firstName"));
        assertTrue(errors.containsKey("lastName"));
        assertTrue(errors.containsKey("email"));
        assertEquals("Campo obrigatório", errors.get("firstName"));
        assertEquals("Muito curto", errors.get("lastName"));
        assertEquals("Formato inválido", errors.get("email"));
    }
}
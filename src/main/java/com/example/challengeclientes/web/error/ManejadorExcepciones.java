package com.example.challengeclientes.web.error;


import com.example.challengeclientes.excepciones.RecursoNoEncontradoException;
import com.example.challengeclientes.excepciones.ReglaNegocioException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import java.time.OffsetDateTime;

@ControllerAdvice
public class ManejadorExcepciones {
  @ExceptionHandler(RecursoNoEncontradoException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ApiError noEncontrado(RecursoNoEncontradoException ex, WebRequest req) {
    String ruta = ((ServletWebRequest) req).getRequest().getRequestURI();
    return new ApiError(ex.getMessage(), ruta, HttpStatus.NOT_FOUND.value(), OffsetDateTime.now());
  }

  @ExceptionHandler(ReglaNegocioException.class)
  @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
  public ApiError regla(ReglaNegocioException ex, WebRequest req) {
    String ruta = ((ServletWebRequest) req).getRequest().getRequestURI();
    return new ApiError(ex.getMessage(), ruta, HttpStatus.UNPROCESSABLE_ENTITY.value(), OffsetDateTime.now());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ApiError validacion(MethodArgumentNotValidException ex, WebRequest req) {
    String ruta = ((ServletWebRequest) req).getRequest().getRequestURI();
    String msg = ex.getBindingResult().getFieldErrors().stream().findFirst().map(e -> e.getField() + " " + e.getDefaultMessage()).orElse("datos inválidos");
    return new ApiError(msg, ruta, HttpStatus.BAD_REQUEST.value(), OffsetDateTime.now());
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ApiError error(Exception ex, WebRequest req) {
    String ruta = ((ServletWebRequest) req).getRequest().getRequestURI();
    return new ApiError("error inesperado", ruta, HttpStatus.INTERNAL_SERVER_ERROR.value(), OffsetDateTime.now());
  }
}

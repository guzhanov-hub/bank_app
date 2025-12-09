package ru.learn.bank_app.controller.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import ru.learn.bank_app.controller.OperationController;
import ru.learn.bank_app.controller.TransferController;
import ru.learn.bank_app.controller.UserController;
import ru.learn.bank_app.dto.ErrorDto;
import ru.learn.bank_app.dto.MainErrorDto;
import ru.learn.bank_app.dto.MoneyResponse;

import ru.learn.bank_app.exceptions.UserNotFoundException;

@ControllerAdvice(basePackageClasses = {OperationController.class, TransferController.class, UserController.class})
public class UserExceptionHandler extends ResponseEntityExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    protected ResponseEntity<?> handleUserNotFoundException(UserNotFoundException ex) {
        return new ResponseEntity<>(new ErrorDto("0", ex.getMessage()), HttpStatus.BAD_REQUEST);
    }
}

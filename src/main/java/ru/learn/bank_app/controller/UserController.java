package ru.learn.bank_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.learn.bank_app.dto.UserBalanceResponseDto;
import ru.learn.bank_app.service.OperationService;

@RestController
@RequestMapping("/")
public class UserController {
    @Autowired
    OperationService operationService;
    @GetMapping("getBalance/{userId}")
    private ResponseEntity<UserBalanceResponseDto> getBalance(@PathVariable("userId") Long userId) {
        UserBalanceResponseDto result = operationService.getBalance(userId);
        return new ResponseEntity(result, HttpStatus.OK);
    }
}

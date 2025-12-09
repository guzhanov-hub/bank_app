package ru.learn.bank_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learn.bank_app.dto.GetCashRequestDto;
import ru.learn.bank_app.dto.MoneyResponse;
import ru.learn.bank_app.dto.TransferDto;
import ru.learn.bank_app.service.OperationService;

@RestController
@RequestMapping("/")
public class TransferController {

    @Autowired
    OperationService operationService;
    @PostMapping("takeMoney")
    public ResponseEntity<MoneyResponse> takeMoney(@RequestBody GetCashRequestDto data) {
        MoneyResponse result = operationService.takeMoney(data.getUserId(), data.getSumma());
        return new ResponseEntity<MoneyResponse>(result, HttpStatus.OK);
    }

    @PostMapping("putMoney")
    public ResponseEntity<MoneyResponse> putMoney(@RequestBody GetCashRequestDto data) {
        MoneyResponse result = operationService.putMoney(data.getUserId(), data.getSumma());
        return new ResponseEntity<MoneyResponse>(result, HttpStatus.OK);
    }

    @PostMapping("transferMoney")
    public ResponseEntity<MoneyResponse> transferMoney(@RequestBody TransferDto data) {
        MoneyResponse result = operationService.transferMoney(data.getSender(), data.getRecipient(), data.getSumma());
        return new ResponseEntity<MoneyResponse>(result, HttpStatus.OK);
    }
}

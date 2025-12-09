package ru.learn.bank_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.learn.bank_app.dto.GetOperationListRequestDto;
import ru.learn.bank_app.dto.GetOperationListResponseDto;
import ru.learn.bank_app.service.OperationService;

@RestController
@RequestMapping("/")
public class OperationController{
    @Autowired
    OperationService operationService;
    @PutMapping("getOperationList")
    public ResponseEntity<GetOperationListResponseDto> getOperationList(@RequestBody GetOperationListRequestDto data) {
        GetOperationListResponseDto result = operationService.getOperationList(data.getUserId(), data.getStartDate(), data.getEndDate());
        return new ResponseEntity(result, HttpStatus.OK);
    }
}

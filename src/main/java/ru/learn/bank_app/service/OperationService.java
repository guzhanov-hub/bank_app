package ru.learn.bank_app.service;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import ru.learn.bank_app.dto.GetOperationListResponseDto;
import ru.learn.bank_app.dto.MoneyResponse;
import ru.learn.bank_app.dto.OperationDataDto;
import ru.learn.bank_app.dto.UserBalanceResponseDto;
import ru.learn.bank_app.entity.Balance;
import ru.learn.bank_app.entity.Operation;
import ru.learn.bank_app.entity.OperationType;
import ru.learn.bank_app.entity.User;
import ru.learn.bank_app.exceptions.UserNotFoundException;
import ru.learn.bank_app.repository.BalanceRepository;
import ru.learn.bank_app.repository.OperationRepository;
import ru.learn.bank_app.repository.UserRepository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class OperationService {
    private  final OperationRepository operationRepository;
    private  final BalanceRepository balanceRepository;
    private  final UserRepository userRepository;

    public OperationService(OperationRepository operationRepository, BalanceRepository balanceRepository, UserRepository userRepository) {
        this.operationRepository = operationRepository;
        this.balanceRepository = balanceRepository;
        this.userRepository = userRepository;
    }

    public GetOperationListResponseDto getOperationList(Long userId, Date startDate, Date endDate) {
        GetOperationListResponseDto result = new GetOperationListResponseDto();
        List<OperationDataDto> data = new ArrayList<>();
        List<Operation> operationList = operationRepository.findByUserIdAndOperDateBetween(userId, startDate, endDate);

        for(Operation operation : operationList) {
            OperationDataDto dto = new OperationDataDto(operation.getOperDate(),
                    operation.getOperType(),
                    operation.getSumma());
            data.add(dto);
        }
        result.setData(data);
        return result;
    }

    public UserBalanceResponseDto getBalance(Long userId) {
        UserBalanceResponseDto result = new UserBalanceResponseDto();
        Balance balance = balanceRepository.findByUserId(userId).orElse(null);
        if (balance != null) {
            result.setBalance(balance.getBalance());
        } else {
            result.setBalance(-1);
            result.setErrorReason("Не найден баланс пользователя");
        }
        return result;
    }

    public MoneyResponse takeMoney(Long userId, Integer summa) {
        Balance balance = balanceRepository.findByUserId(userId).orElse(null);
        MoneyResponse result = new MoneyResponse();
        if (balance != null) {
            Integer b = balance.getBalance();
            if(b >= summa) {
                result.setResult(1);
                Operation operation = new Operation();
                operation.setOperDate(new Date());
                operation.setSumma(summa);
                operation.setUserId(userId);
                operation.setOperType(OperationType.TAKE_MONEY.getName());
                balance.setBalance(b - summa);
                operationRepository.save(operation);
                balanceRepository.save(balance);
            } else {
                result.setResult(0);
                result.setErrorReason("Недостаточно средств");
            }
        } else {
            result.setResult(-1);
            result.setErrorReason("Не найден баланс пользователя");
        }
        return result;
    }

    public MoneyResponse putMoney(Long userId, Integer summa) {
        User user = userRepository.findById(userId).orElse(null);
        MoneyResponse result = new MoneyResponse();
        if (user != null) {
            Balance balance = balanceRepository.findByUserId(userId).orElse(new Balance());
            if (balance.getId() == null) {
                balance.setBalance(summa);
                balance.setUserId(userId);
            } else {
                balance.setBalance(balance.getBalance() + summa);
            }
            Operation operation = new Operation();
            operation.setUserId(userId);
            operation.setOperDate(new Date());
            operation.setSumma(summa);
            operation.setOperType(OperationType.ADD_MONEY.getName());
            operationRepository.save(operation);
            balanceRepository.save(balance);
            result.setResult(1);
        } else {
            result.setResult(0);
            result.setErrorReason("Не найден пользователь");
        }
        return result;
    }

    public MoneyResponse transferMoney(Long sender, Long recipient, Integer summa) {
        MoneyResponse result = new MoneyResponse();
        try {
            User userSender = userRepository.findById(sender).orElseThrow(() -> new UserNotFoundException("Не найден плательщик"));
            User userRecipient = userRepository.findById(recipient).orElseThrow(() -> new UserNotFoundException("Не найден Получатель"));
            Balance senderBalance = balanceRepository.findByUserId(sender).orElse(new Balance(sender, 0));
            if (senderBalance.getBalance() < summa) {
                result.setResult(0);
                result.setErrorReason("Недостаточно средств");
            } else {
                Balance recipientBalance = balanceRepository.findByUserId(recipient).orElse(new Balance(recipient, 0));
                recipientBalance.setBalance(recipientBalance.getBalance() + summa);
                senderBalance.setBalance((senderBalance.getBalance() - summa));
                Operation senderOperation = new Operation(new Date(), summa, OperationType.TRANSFER_MINUS.getName(), sender);
                Operation recipientOperation = new Operation(new Date(), summa, OperationType.TRANSFER_PLUS.getName(), recipient);
                List<Balance> balanceList = new ArrayList<>();
                balanceList.add(senderBalance);
                balanceList.add(recipientBalance);
                balanceRepository.saveAll(balanceList);
                List<Operation> operationList = new ArrayList<>();
                operationList.add(senderOperation);
                operationList.add(recipientOperation);
                operationRepository.saveAll(operationList);
                result.setResult(1);
            }
        } catch (UserNotFoundException e) {
            result.setResult(0);
            result.setErrorReason(e.getMessage());
        }
        return result;
    }
}

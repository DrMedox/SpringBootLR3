package ru.purgin.MySecondTestAppSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.*;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import ru.purgin.MySecondTestAppSpringBoot.exception.UnsupportedCodeException;
import ru.purgin.MySecondTestAppSpringBoot.exception.ValidationFailedException;
import ru.purgin.MySecondTestAppSpringBoot.model.*;
import ru.purgin.MySecondTestAppSpringBoot.service.ModifyResponseService;
import ru.purgin.MySecondTestAppSpringBoot.service.ValidationService;

@Slf4j
@RestController
@RequestMapping("/api")
public class MyController {

    private final ValidationService validationService;
    private final ModifyResponseService modifyOperationUid;
    private final ModifyResponseService modifySystemTime;

    public MyController(
            ValidationService validationService,
            @Qualifier("ModifyOperationUidResponseService") ModifyResponseService modifyOperationUid,
            @Qualifier("ModifySystemTimeResponseService") ModifyResponseService modifySystemTime) {
        this.validationService = validationService;
        this.modifyOperationUid = modifyOperationUid;
        this.modifySystemTime = modifySystemTime;
    }

    @PostMapping("/process")
    public ResponseEntity<Response> process(@Valid @RequestBody Request request,
                                            BindingResult bindingResult)
            throws ValidationFailedException {

        log.info("Incoming request: {}", request);

        // 1) Валидация тела запроса (ЛР2, используется в ЛР3)
        validationService.isValid(bindingResult);

        // 2) Условие Unsupported из ЛР2: uid == "123"
        if ("123".equals(request.getUid())) {
            log.error("Unsupported uid encountered: {}", request.getUid());
            throw new UnsupportedCodeException("uid 123 is not supported");
        }

        // 3) Базовый ответ до модификаторов ЛР3
        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid()) // изменим ниже
                .systemTime(request.getSystemTime())     // изменим ниже
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();
        log.info("Initial response assembled: {}", response);

        // 4) Последовательные модификации ответа (ЛР3)
        response = modifyOperationUid.modify(response);
        log.info("Response after ModifyOperationUid: {}", response);

        response = modifySystemTime.modify(response);
        log.info("Response after ModifySystemTime: {}", response);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

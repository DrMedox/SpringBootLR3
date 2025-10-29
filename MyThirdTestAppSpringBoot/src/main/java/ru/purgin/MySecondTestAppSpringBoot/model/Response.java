package ru.purgin.MySecondTestAppSpringBoot.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Response {
    private String uid;
    private String operationUid;
    private String systemTime;

    private Codes code;
    private ErrorCodes errorCode;
    private ErrorMessages errorMessage;
}

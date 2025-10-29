package ru.purgin.MySecondTestAppSpringBoot.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.purgin.MySecondTestAppSpringBoot.model.Response;
import ru.purgin.MySecondTestAppSpringBoot.util.DateTimeUtil;

import java.util.Date;

@Slf4j
@Service
@Qualifier("ModifySystemTimeResponseService")
public class ModifySystemTimeResponseService implements ModifyResponseService {

    @Override
    public Response modify(Response response) {
        String before = response.getSystemTime();
        String next = DateTimeUtil.getCustomFormat().format(new Date());
        response.setSystemTime(next);
        log.info("Response.systemTime changed: '{}' -> '{}'", before, next);
        return response;
    }
}

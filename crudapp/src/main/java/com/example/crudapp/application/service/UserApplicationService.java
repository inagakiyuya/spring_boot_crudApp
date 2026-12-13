package com.example.crudapp.application.service;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service 
public class UserApplicationService {

    private final MessageSource messageSource;

    public UserApplicationService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    // 性別のMapを生成する
    public Map<String, Integer> getGenderMap(Locale locale) {
        Map<String, Integer> genderMap = new LinkedHashMap<>();
        String male = messageSource.getMessage("male", null, locale);
        String female = messageSource.getMessage("female", null, locale);
        genderMap.put(male, 1);
        genderMap.put(female, 2);
        return genderMap;
    }
}

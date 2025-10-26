package org.example.kunuz.region.service;

import lombok.RequiredArgsConstructor;
import org.example.kunuz.region.entity.SmsHistoryEntity;
import org.example.kunuz.region.repository.SmsHistoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SmsHistoryService {

    private final SmsHistoryRepository smsHistoryRepository;


    public void save(String phone, String body, String code){
        SmsHistoryEntity entity = new SmsHistoryEntity();
        entity.setPhoneNumber(phone);
        entity.setBody(body);
        entity.setCode(code);
        entity.setCreatedDate(LocalDateTime.now());
        smsHistoryRepository.save(entity);
    }




}

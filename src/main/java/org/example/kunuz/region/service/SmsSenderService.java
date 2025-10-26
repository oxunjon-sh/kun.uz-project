package org.example.kunuz.region.service;

import lombok.RequiredArgsConstructor;
import org.example.kunuz.region.util.RandomUtil;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsSenderService {

    private SmsHistoryService smsHistoryService;
    public void sendRegistrationSMS(String phone) {
        Integer smsCode = RandomUtil.fiveDigit();
        String body = "Kun.uz partalidan ro'yhatdan otish uchun tastiqlash qodi: " + smsCode; // test message
        // ...
        smsHistoryService.save(phone, body, String.valueOf(smsCode));
    }
}

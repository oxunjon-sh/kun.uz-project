package org.example.kunuz.region.service;

import org.example.kunuz.region.dto.RegistrationDTO;
import org.example.kunuz.region.repository.ProfileRepository;
import org.example.kunuz.region.util.RandomUtil;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private ProfileRepository profileRepository;
    private SmsSenderService smsSenderService;

    public String registration(RegistrationDTO profile) {


        smsSenderService.sendRegistrationSMS(profile.getUsername());

        return "";
    }
}

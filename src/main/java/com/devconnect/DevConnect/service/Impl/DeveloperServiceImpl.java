package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    @Override
    public Optional<Developer> getDeveloperById(Long developerId) {
        return developerRepository.findById(developerId);
    }

    @Override
    public List<Developer> getDevelopersBySkill(String skill) {

        return developerRepository.getDeveloperBySkill(skill);

    }

    @Override
    public Developer createDeveloper(Developer newDeveloper) {
        if (newDeveloper == null) {
            return null;
        }

        String email = newDeveloper.getEmail() == null ? null : newDeveloper.getEmail().trim();
        String phoneNumber = newDeveloper.getPhoneNumber() == null
                ? null
                : newDeveloper.getPhoneNumber().trim();

        if (email == null || email.isEmpty()
                || phoneNumber == null || phoneNumber.isEmpty()) {
            return null;
        }

        newDeveloper.setEmail(email);
        newDeveloper.setPhoneNumber(phoneNumber);

        if (developerRepository.existsByEmailOrPhoneNumber(email, phoneNumber)) {
            return null;
        }

        newDeveloper.addSkill("React");
        newDeveloper.addSkill("Java");
        newDeveloper.addSkill("JavaScript");
        newDeveloper.addSkill("Python");
        newDeveloper.addSkill("Numpy");

        return developerRepository.save(newDeveloper);
    }

}
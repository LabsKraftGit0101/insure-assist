package com.insureassist.insure_assist.service;

import com.insureassist.insure_assist.model.Insurance;
import com.insureassist.insure_assist.repository.InsuranceRepository;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class InsuranceService {

    private InsuranceRepository insuranceRepository;

    // Save insurance details for a customer
    public Insurance saveInsurance(Insurance insurance) {
        return insuranceRepository.save(insurance);
    }

    // Retrieve all insurances for a customer by their customerId
    public List<Insurance> getInsuranceByCustomerId(Long customerId) {
        return insuranceRepository.findByCustomerId(customerId);
    }

    // Retrieve all insurances
    public List<Insurance> getAllInsurances() {
        return insuranceRepository.findAll();
    }
}


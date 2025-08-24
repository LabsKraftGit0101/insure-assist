package com.insureassist.insure_assist.controller;

import com.insureassist.insure_assist.model.Insurance;
import com.insureassist.insure_assist.service.InsuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/insurance")
public class InsuranceController {

    private final InsuranceService insuranceService;

    @Autowired
    public InsuranceController(InsuranceService insuranceService) {
        this.insuranceService = insuranceService;
    }

    // Add a new insurance record
    @PostMapping("/add")
    public ResponseEntity<String> addInsurance(@RequestBody Insurance insurance) {
        insuranceService.saveInsurance(insurance);
        return ResponseEntity.ok("Insurance added successfully!");
    }

    // Get all insurance records for a customer by their customerId
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Insurance>> getInsuranceByCustomerId(@PathVariable Long customerId) {
        List<Insurance> insurances = insuranceService.getInsuranceByCustomerId(customerId);
        if (insurances.isEmpty()) {
            return ResponseEntity.noContent().build();  // No content found
        }
        return ResponseEntity.ok(insurances);
    }

    // Get all insurance records (admin functionality)
    @GetMapping("/all")
    public ResponseEntity<List<Insurance>> getAllInsurances() {
        List<Insurance> insurances = insuranceService.getAllInsurances();
        return ResponseEntity.ok(insurances);
    }
}

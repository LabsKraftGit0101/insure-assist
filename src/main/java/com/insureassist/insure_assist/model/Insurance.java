package com.insureassist.insure_assist.model;

import lombok.Data;

@Data
public class Insurance {
    // Insurance(insuranceid,customerid, details)
    private Long insuranceId;
    private Long customerId;
    private String details;

}

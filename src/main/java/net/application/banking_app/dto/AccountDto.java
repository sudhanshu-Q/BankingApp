package net.application.banking_app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

//Before DTO logic and annotations
//@Data
//@AllArgsConstructor
//public class AccountDto {
//
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}

//Account DTO (All getter/Setter/toString and hashcode)
public record AccountDto(Long id,
                         String accountHolderName,
                         double balance) {
}



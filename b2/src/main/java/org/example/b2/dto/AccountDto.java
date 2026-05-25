package org.example.b2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AccountDto {
    @NotNull(message = "khong dc bo trong")
    private Long userId;
    @Min(value = 1,message = "balance khong duoc be hon 1")
    @NotNull(message = "balance khong dc de trong")
    private double balance;
}

package org.example.b2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderDto {
    @NotNull(message = "id khong dc de trong")
    private long userId;
    @Min(value = 1,message = "phai lon hon 0")
    private double totalPrice;
}

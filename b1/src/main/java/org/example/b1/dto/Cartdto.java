package org.example.b1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Cartdto {
    @NotBlank(message = "Khong dc de trong")
    private String userId;
    @NotBlank(message = "khong dc de trong")
    private String productId;
    @Min(value = 1,message = "so luong phai lon hon 0")
    private Integer quantity;
}

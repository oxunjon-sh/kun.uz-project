package org.example.kunuz.region.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VerificationSmsDTO {
    @NotBlank(message = "Phone number required")
    private String phoneNumber;
    @NotBlank(message = "Code required")
    private String code;
}

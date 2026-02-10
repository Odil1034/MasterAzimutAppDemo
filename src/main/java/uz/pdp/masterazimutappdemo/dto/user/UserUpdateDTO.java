package uz.pdp.masterazimutappdemo.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import uz.pdp.masterazimutappdemo.dto.marker.Request;

public record UserUpdateDTO(
        @NotBlank @NotNull String oldPassword,
        @NotBlank @NotNull String newPassword
) implements Request {
}

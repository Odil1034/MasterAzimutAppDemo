package uz.pdp.masterazimutappdemo.service;

import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import uz.pdp.masterazimutappdemo.dto.Response;
import uz.pdp.masterazimutappdemo.dto.user.CreateUserDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserResponseDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserUpdateDTO;
import uz.pdp.masterazimutappdemo.entity.coreEntities.User;
import uz.pdp.masterazimutappdemo.service.markers.GenericCruidService;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 08:28
 */

public interface UserService
        extends GenericCruidService<Long, User, UserResponseDTO, CreateUserDTO, UserUpdateDTO> {

    User findByUsername(@NotNull String username);

    Response<UserResponseDTO> findMe();

}

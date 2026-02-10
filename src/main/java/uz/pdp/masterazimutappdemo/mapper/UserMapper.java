package uz.pdp.masterazimutappdemo.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import uz.pdp.masterazimutappdemo.config.CustomUserDetails;
import uz.pdp.masterazimutappdemo.dto.user.CreateUserDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserResponseDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserUpdateDTO;
import uz.pdp.masterazimutappdemo.entity.coreEntities.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper
        extends GenericMapper<User, UserResponseDTO, CreateUserDTO, UserUpdateDTO> {

    CustomUserDetails toCustomUserDetails(User user);
}

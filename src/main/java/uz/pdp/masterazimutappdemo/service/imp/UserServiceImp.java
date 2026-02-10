package uz.pdp.masterazimutappdemo.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uz.pdp.masterazimutappdemo.config.SessionUser;
import uz.pdp.masterazimutappdemo.dto.Response;
import uz.pdp.masterazimutappdemo.dto.user.CreateUserDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserResponseDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserUpdateDTO;
import uz.pdp.masterazimutappdemo.entity.coreEntities.User;
import uz.pdp.masterazimutappdemo.mapper.UserMapper;
import uz.pdp.masterazimutappdemo.repository.UserRepository;
import uz.pdp.masterazimutappdemo.service.UserService;
import uz.pdp.masterazimutappdemo.service.markers.AbstractService;

import java.util.List;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 08:32
 */

@Service
public class UserServiceImp
//        extends AbstractService<UserRepository, UserMapper>
        implements UserService {
//
//    public UserServiceImp(UserRepository repository, UserMapper mapper) {
//        super(repository, mapper);
//    }

    @Override
    public Response<UserResponseDTO> findMe() {
        return null;
    }


    @Override
    public User findByUsername(String username) {
        return null;
    }

    @Override
    public Response<UserResponseDTO> create(CreateUserDTO dto) {
        return null;
    }

    @Override
    public Response<UserResponseDTO> update(UserUpdateDTO dto) {
        return null;
    }

    @Override
    public Response<Boolean> delete(Long aLong) {
        return null;
    }

    @Override
    public Response<UserResponseDTO> find(Long aLong) {
        return null;
    }

    @Override
    public Response<List<UserResponseDTO>> findAll() {
        return null;
    }
}

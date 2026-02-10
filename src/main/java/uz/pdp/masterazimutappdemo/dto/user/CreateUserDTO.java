package uz.pdp.masterazimutappdemo.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import uz.pdp.masterazimutappdemo.dto.marker.Request;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 08:33
 */

@Getter
@Setter
@AllArgsConstructor
public class CreateUserDTO implements Request {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;

}

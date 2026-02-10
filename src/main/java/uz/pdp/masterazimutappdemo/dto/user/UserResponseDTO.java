package uz.pdp.masterazimutappdemo.dto.user;

import lombok.*;
import uz.pdp.masterazimutappdemo.dto.marker.Response;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 08:35
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO implements Response {

    private String firstName;
    private String lastName;
    private String username;

}

package uz.pdp.masterazimutappdemo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.masterazimutappdemo.dto.Response;
import uz.pdp.masterazimutappdemo.dto.user.UserResponseDTO;
import uz.pdp.masterazimutappdemo.dto.user.UserUpdateDTO;
import uz.pdp.masterazimutappdemo.service.UserService;
import uz.pdp.masterazimutappdemo.utils.Constants;

/**
 * @author Baxriddinov Odiljon
 * @since 08/02/2026 08:25
 */

@RestController
@RequestMapping(Constants.BASE_PATH_V1 + "/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping(value = "/profile/me", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Response<UserResponseDTO>> getUserById(@RequestParam Long id) {
        return ResponseEntity.ok(userService.findMe());
    }

    @PutMapping("/update/password")
    ResponseEntity<Response<UserResponseDTO>> updatePassword(@Valid @RequestBody UserUpdateDTO dto) {
        return ResponseEntity.ok(userService.update(dto));
    }
}

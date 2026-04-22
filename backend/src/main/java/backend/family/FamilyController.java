package backend.family;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import backend.family.dto.FamilyAuthResponseDto;
import backend.family.dto.FamilyLoginDto;
import backend.family.dto.FamilyRequestDto;

@RestController
@RequestMapping("/api/families")
@PreAuthorize("isAuthenticated()")
@RequiredArgsConstructor
public class FamilyController {

    private final FamilyService familyService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("permitAll()")
    public void register(@Valid @RequestBody FamilyRequestDto dto) {
        familyService.register(dto);
    }

    @PostMapping("/login")
    @PreAuthorize("permitAll()")
    public FamilyAuthResponseDto login(@Valid @RequestBody FamilyLoginDto dto,
            HttpServletResponse response) {
        return familyService.login(dto, response);
    }

    @PostMapping("/refresh")
    @PreAuthorize("permitAll()")
    public FamilyAuthResponseDto refresh(@CookieValue("refreshToken") String refreshToken,
            HttpServletResponse response) {
        return familyService.refresh(refreshToken, response);
    }
}
package inicio.controller;

import inicio.Dto.LoginRequest;
import inicio.Dto.LoginResponse;
import inicio.Dto.RegisterMedicoRequest;
import inicio.Dto.RegisterPacienteRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import inicio.service.AuthService;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        LoginResponse resp = authService.login(req);
        if (resp == null) {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/register/paciente")
    public ResponseEntity<?> registerPaciente(@RequestBody RegisterPacienteRequest req) {
        try {
            LoginResponse resp = authService.registerPaciente(req);
            return ResponseEntity.ok(resp);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/register/medico")
    public ResponseEntity<?> registerMedico(@RequestBody RegisterMedicoRequest req) {
        try {
            LoginResponse resp = authService.registerMedico(req);
            return ResponseEntity.ok(resp);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

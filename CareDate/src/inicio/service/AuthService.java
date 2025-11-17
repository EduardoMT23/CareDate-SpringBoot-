package inicio.service;


import inicio.Dto.LoginRequest;
import inicio.Dto.LoginResponse;
import inicio.Dto.RegisterMedicoRequest;
import inicio.Dto.RegisterPacienteRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    LoginResponse registerPaciente(RegisterPacienteRequest req);
    LoginResponse registerMedico(RegisterMedicoRequest req);
}
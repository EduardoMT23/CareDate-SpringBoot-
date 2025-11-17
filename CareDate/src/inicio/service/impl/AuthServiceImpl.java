package inicio.service.impl;

import inicio.Dto.LoginRequest;
import inicio.Dto.LoginResponse;
import inicio.Dto.RegisterMedicoRequest;
import inicio.Dto.RegisterPacienteRequest;
import inicio.model_SB.MedicoSB;
import inicio.model_SB.PacienteSB;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import inicio.repository.MedicoRepository;
import inicio.repository.PacienteRepository;
import inicio.security.JwtUtil;
import inicio.service.AuthService;
import lombok.AllArgsConstructor;

import java.sql.Date;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest request) {

        // Intento con PACIENTE
        Optional<PacienteSB> pacienteOpt = pacienteRepository.findByEmailPaciente(request.getEmail());

        if (pacienteOpt.isPresent()) {
            PacienteSB p = pacienteOpt.get();

            if (!passwordEncoder.matches(request.getPassword(), p.getPassword())) {
                return null;
            }

            String token = jwtUtil.generateToken(
                    p.getEmailPaciente(),
                    "paciente",
                    p.getId()
            );

            return LoginResponse.builder()
                    .tipoUsuario("paciente")
                    .id(p.getId())
                    .nombre(p.getNombre())
                    .aPaterno(p.getAPaterno())
                    .email(p.getEmailPaciente())
                    .token(token)
                    .build();
        }

        // Intento con MEDICO
        Optional<MedicoSB> medicoOpt = medicoRepository.findByEmail(request.getEmail());

        if (medicoOpt.isPresent()) {
            MedicoSB m = medicoOpt.get();

            if (!passwordEncoder.matches(request.getPassword(), m.getPassword())) {
                return null;
            }

            String token = jwtUtil.generateToken(
                    m.getEmail(),
                    "medico",
                    m.getIdMedico()
            );

            return LoginResponse.builder()
                    .tipoUsuario("medico")
                    .id(m.getIdMedico())
                    .nombre(m.getNombre())
                    .aPaterno(m.getApellido())
                    .email(m.getEmail())
                    .token(token)
                    .build();
        }

        return null;
    }


    // ----------------------------------------------------------------------
    // REGISTRO PACIENTE
    // ----------------------------------------------------------------------
    @Override
    public LoginResponse registerPaciente(RegisterPacienteRequest req) {

        if (pacienteRepository.findByEmailPaciente(req.getEmail()).isPresent()) {
            throw new RuntimeException("El correo ya está registrado.");
        }

        PacienteSB paciente = PacienteSB.builder()
                .nombre(req.getNombre())
                .aPaterno(req.getaPaterno())
                .aMaterno(req.getaMaterno())
                .emailPaciente(req.getEmail())
                .curp(req.getCurp())
                .password(passwordEncoder.encode(req.getPassword()))
                .fechaNac(Date.valueOf(req.getFechaNac()))
                .sexo(req.getSexo())
                .usuario(req.getUsuario())
                .build();

        pacienteRepository.save(paciente);

        String token = jwtUtil.generateToken(
                paciente.getEmailPaciente(),
                "paciente",
                paciente.getId()
        );

        return LoginResponse.builder()
                .tipoUsuario("paciente")
                .id(paciente.getId())
                .nombre(paciente.getNombre())
                .aPaterno(paciente.getAPaterno())
                .email(paciente.getEmailPaciente())
                .token(token)
                .build();
    }


    // ----------------------------------------------------------------------
    // REGISTRO MÉDICO
    // ----------------------------------------------------------------------
    @Override
    public LoginResponse registerMedico(RegisterMedicoRequest req) {

        if (medicoRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("El correo ya está registrado.");
        }

        MedicoSB m = MedicoSB.builder()
                .nombre(req.getNombre())
                .apellido(req.getApellido())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .cedulaProfesional(req.getCedula())
                .telefono(req.getTelefono())
                .fechaNac(req.getFechaNac())
                .build();

        medicoRepository.save(m);

        String token = jwtUtil.generateToken(
                m.getEmail(),
                "medico",
                m.getIdMedico()
        );

        return LoginResponse.builder()
                .tipoUsuario("medico")
                .id(m.getIdMedico())
                .nombre(m.getNombre())
                .aPaterno(m.getApellido())
                .email(m.getEmail())
                .token(token)
                .build();
    }
}

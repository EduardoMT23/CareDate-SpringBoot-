package inicio.service.impl;

import inicio.model_SB.PacienteSB;
import inicio.repository.PacienteRepository;
import inicio.service.PacienteService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    @Override
    public List<PacienteSB> getAll() {
        return pacienteRepository.findAll();
    }

    @Override
    public PacienteSB getById(Integer id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    @Override
    public PacienteSB save(PacienteSB paciente) {
        return pacienteRepository.save(paciente);
    }

    @Override
    public void delete(Integer id) {
        pacienteRepository.deleteById(id);
    }

    @Override
    public PacienteSB update(Integer id, PacienteSB paciente) {
        PacienteSB aux = pacienteRepository.findById(id).orElse(null);
        if(aux == null) return null;
        aux.setNombre(paciente.getNombre());
        aux.setUsuario(paciente.getUsuario());
        aux.setPassword(paciente.getPassword());
        aux.setAPaterno(paciente.getAPaterno());
        aux.setAMaterno(paciente.getAMaterno());
        aux.setCurp(paciente.getCurp());
        aux.setFechaNac(paciente.getFechaNac());
        aux.setSexo(paciente.getSexo());
        aux.setEmailPaciente(paciente.getEmailPaciente());
        pacienteRepository.save(aux);
        return aux;
    }

    @Override
    public PacienteSB login(String email, String password) {
        return null;
    }
}

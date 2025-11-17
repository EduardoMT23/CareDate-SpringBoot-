package inicio.service.impl;

import inicio.model_SB.MedicoSB;
import inicio.repository.MedicoRepository;
import inicio.service.MedicoService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoRepository medicoRepository;

    @Override
    public List<MedicoSB> getAll() {
        return medicoRepository.findAll();
    }

    @Override
    public MedicoSB getById(Integer id) {
        return medicoRepository.findById(id).orElse(null);
    }

    @Override
    public MedicoSB save(MedicoSB medico) {
        return medicoRepository.save(medico);
    }

    @Override
    public void delete(Integer id) {
        medicoRepository.deleteById(id);
    }

    @Override
    public MedicoSB update(Integer id, MedicoSB medico) {
        MedicoSB aux = medicoRepository.findById(id).orElse(null);
        if(aux == null) return null;
        aux.setNombre(medico.getNombre());
        aux.setApellido(medico.getApellido());
        aux.setEmail(medico.getEmail());
        aux.setPassword(medico.getPassword());
        aux.setCedulaProfesional(medico.getCedulaProfesional());
        aux.setTelefono(medico.getTelefono());
        aux.setFechaNac(medico.getFechaNacimiento());
        aux.setEspecialidad(medico.getEspecialidad());
        medicoRepository.save(aux);
        return aux;
    }

    @Override
    public MedicoSB login(String email, String password) {
        return medicoRepository.findByEmailAndPassword(email, password);
    }

}


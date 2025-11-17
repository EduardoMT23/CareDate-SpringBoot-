package inicio.service.impl;

import inicio.model_SB.CitaSB;
import inicio.repository.CitaRepository;
import inicio.service.CitaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;

    @Override
    public List<CitaSB> getAll() {
        return citaRepository.findAll();
    }

    @Override
    public CitaSB getById(Integer id) {
        return citaRepository.findById(id).orElse(null);
    }

    @Override
    public CitaSB save(CitaSB cita) {
        return citaRepository.save(cita);
    }

    @Override
    public void delete(Integer id) {
        citaRepository.deleteById(id);
    }

    @Override
    public CitaSB update(Integer id, CitaSB cita) {
        CitaSB aux = citaRepository.findById(id).orElse(null);
        if (aux == null) return null;
        aux.setDiaCita(cita.getDiaCita());
        aux.setHorarioCita(cita.getHorarioCita());
        aux.setMotivoGeneral(cita.getMotivoGeneral());
        aux.setNotasMed(cita.getNotasMed());
        aux.setPaciente(cita.getPaciente());
        aux.setClinica(cita.getClinica());
        aux.setMedico(cita.getMedico());
        citaRepository.save(aux);
        return aux;
    }
}
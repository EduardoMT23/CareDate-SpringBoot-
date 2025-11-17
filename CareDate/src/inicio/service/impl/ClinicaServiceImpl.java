package inicio.service.impl;

import inicio.model_SB.ClinicaSB;
import inicio.repository.ClinicaRepository;
import inicio.service.ClinicaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class ClinicaServiceImpl implements ClinicaService {

    private final ClinicaRepository clinicaRepository;

    @Override
    public List<ClinicaSB> getAll() {
        return clinicaRepository.findAll();
    }

    @Override
    public ClinicaSB getById(Integer id) {
        return clinicaRepository.findById(id).orElse(null);
    }

    @Override
    public ClinicaSB save(ClinicaSB clinica) {
        return clinicaRepository.save(clinica);
    }

    @Override
    public void delete(Integer id) {
        clinicaRepository.deleteById(id);
    }

    @Override
    public ClinicaSB update(Integer id, ClinicaSB clinica) {
        ClinicaSB aux = clinicaRepository.findById(id).orElse(null);
        if (aux == null) return null;
        aux.setDireccionClin(clinica.getDireccionClin());
        clinicaRepository.save(aux);
        return aux;
    }
}

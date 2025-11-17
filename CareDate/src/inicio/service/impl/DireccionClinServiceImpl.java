package inicio.service.impl;

import inicio.Dto.DireccionDto;
import inicio.model_SB.DireccionClinSB;
import inicio.repository.DireccionClinRepository;
import inicio.service.DireccionClinService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DireccionClinServiceImpl implements DireccionClinService {

    private final DireccionClinRepository repo;

    @Override
    public DireccionDto save(DireccionDto dto) {

        DireccionClinSB d = DireccionClinSB.builder()
                .calleC(dto.getCalle())
                .numeroC(dto.getNumero())
                .coloniaC(dto.getColonia())
                .build();

        d = repo.save(d);

        return DireccionDto.builder()
                .direccionId(d.getIdDireccionClin())
                .calle(d.getCalleC())
                .numero(d.getNumeroC())
                .colonia(d.getColoniaC())
                .build();
    }

    @Override
    public List<DireccionClinSB> getAll() {
        return repo.findAll();
    }

    @Override
    public DireccionClinSB getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
}

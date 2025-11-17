package inicio.service;

import inicio.Dto.DireccionDto;
import inicio.model_SB.DireccionClinSB;

import java.util.List;

public interface DireccionClinService {
    DireccionDto save(DireccionDto dto);
    List<DireccionClinSB> getAll();
    DireccionClinSB getById(Integer id);
}

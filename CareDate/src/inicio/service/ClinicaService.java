package inicio.service;

import inicio.model_SB.ClinicaSB;
import java.util.List;

public interface ClinicaService {
    List<ClinicaSB> getAll();
    ClinicaSB getById(Integer id);
    ClinicaSB save(ClinicaSB clinica);
    void delete(Integer id);
    ClinicaSB update(Integer id, ClinicaSB clinica);
}

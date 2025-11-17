package inicio.service;



import inicio.model_SB.MedicoSB;

import java.util.List;

public interface MedicoService {
    List<MedicoSB> getAll();
    MedicoSB getById(Integer id);
    MedicoSB save(MedicoSB medico);
    void delete(Integer id);
    MedicoSB update(Integer id, MedicoSB medico);
    MedicoSB login(String email, String password);
}

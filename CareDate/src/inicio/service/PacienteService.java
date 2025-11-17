package inicio.service;

import inicio.model_SB.PacienteSB;

import java.util.List;

public interface PacienteService {
    List<PacienteSB> getAll();
    PacienteSB getById(Integer id);
    PacienteSB save(PacienteSB paciente);
    void delete(Integer id);
    PacienteSB update(Integer id, PacienteSB paciente);

    PacienteSB login(String email, String password);
}

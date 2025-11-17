package inicio.service;

import inicio.model_SB.CitaSB;

import java.util.List;

public interface CitaService {
    List<CitaSB> getAll();
    CitaSB getById(Integer id);
    CitaSB save(CitaSB cita);
    void delete(Integer id);
    CitaSB update(Integer id, CitaSB cita);
}

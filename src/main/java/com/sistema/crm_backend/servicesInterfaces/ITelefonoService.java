package com.sistema.crm_backend.servicesInterfaces;


import com.sistema.crm_backend.dto.TelefonoDto;

import java.util.List;
import java.util.UUID;

public interface ITelefonoService {
    void insert(TelefonoDto telefonoDto);
    List<TelefonoDto> list();
    void deleteById(UUID id);
    TelefonoDto listId(UUID id);
}

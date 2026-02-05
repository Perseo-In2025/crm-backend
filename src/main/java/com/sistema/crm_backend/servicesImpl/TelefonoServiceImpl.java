package com.sistema.crm_backend.servicesImpl;

import com.sistema.crm_backend.dto.TelefonoDto;
import com.sistema.crm_backend.entity.Telefono;
import com.sistema.crm_backend.repository.ITelefonoRepository;
import com.sistema.crm_backend.servicesInterfaces.ITelefonoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor // Inyecta repository y modelMapper automáticamente
public class TelefonoServiceImpl implements ITelefonoService {

    @Autowired
    private ITelefonoRepository telefonoRepository;
    private ModelMapper modelMapper;

    @Override
    @Transactional
    public void insert(TelefonoDto telefonoDto) {
        Telefono telefono = modelMapper.map(telefonoDto, Telefono.class);
        telefonoRepository.save(telefono);
    }

    @Override
    @Transactional(readOnly = true) // Optimiza lectura
    public List<TelefonoDto> list() {
        return telefonoRepository.findAll().stream()
                .map(t -> modelMapper.map(t, TelefonoDto.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TelefonoDto listId(UUID id) {
        Telefono telefono = telefonoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Telefono no encontrado"));
        return modelMapper.map(telefono, TelefonoDto.class);
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        telefonoRepository.deleteById(id);
    }
}

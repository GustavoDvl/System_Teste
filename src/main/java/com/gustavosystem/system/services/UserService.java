package com.gustavosystem.system.services;

import com.gustavosystem.system.domain.User;
import com.gustavosystem.system.dto.UserRequestDTO;
import com.gustavosystem.system.dto.UserResponseDTO;
import com.gustavosystem.system.exceptions.DataBaseException;
import com.gustavosystem.system.exceptions.ResourceNotFoundException;
import com.gustavosystem.system.mappers.UserMapper;
import com.gustavosystem.system.repositories.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UserResponseDTO insert(UserRequestDTO requestDTO) {
        try {
            User entity = new User();
            copyDtoToEntity(requestDTO, entity);
            entity = repository.save(entity);
            return UserMapper.toDTO(entity);
        } catch (DataIntegrityViolationException ex) {
            throw new DataBaseException("A record withi this data already exists.");
        }

    }

    @Transactional
    public UserResponseDTO update(Long id, UserRequestDTO requestDTO) {
        User entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Resource not found."));
        try {
            copyDtoToEntity(requestDTO, entity);
            return UserMapper.toDTO(entity);
        } catch (DataIntegrityViolationException ex) {
            throw new DataBaseException("A record with this data already exists.");
        }

    }

    @Transactional(readOnly = true)
    public Page<UserResponseDTO> findAll(Pageable pageable){
        Page<User> entity = repository.findAll(pageable);
        return entity.map(UserMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public UserResponseDTO findById(Long id){
        User entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Resource not found."));
        return UserMapper.toDTO(entity);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void deleteById(Long id){
        if(!repository.existsById(id))
            throw new ResourceNotFoundException("Id not found");
        try{
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException ex){
            throw new DataBaseException("Data base failure.");
        }
    }



    public static void copyDtoToEntity(UserRequestDTO requestDTO, User entity) {
        entity.setName(requestDTO.name());
        entity.setEmail(requestDTO.email());
        entity.setPhone(requestDTO.phone());

    }
}

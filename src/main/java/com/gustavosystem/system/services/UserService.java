package com.gustavosystem.system.services;


import com.gustavosystem.system.domain.User;
import com.gustavosystem.system.dto.UserRequest;
import com.gustavosystem.system.dto.UserResponse;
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

    private final UserRepository userRepository;

    public UserService(UserRepository repository){
        this.userRepository = repository;
    }

    @Transactional
    public UserResponse insert(UserRequest request){
        try{
            User entity = new User();
            copyDtoToEntity(request, entity);
            entity = userRepository.save(entity);
            return UserMapper.toDTO(entity);
        }
        catch (DataIntegrityViolationException ex){
            throw new DataBaseException(("A record with this data already exists."));
        }
    }

    @Transactional
    public UserResponse update(Long id, UserRequest request){
        User entity = userRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException(("Resource not found.")));
        try{
            copyDtoToEntity(request, entity);
            entity = userRepository.save(entity);
            return UserMapper.toDTO(entity);
        }
        catch (DataIntegrityViolationException ex){
            throw new DataBaseException("A record with this data already exists.");
        }

    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id){
        User entity = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(("Resource not found.")));
        return UserMapper.toDTO(entity);
    }

    @Transactional(readOnly = true)
    public Page<UserResponse> findAll(Pageable pageable){
        Page<User> entity = userRepository.findAll(pageable);
        return entity.map(UserMapper::toDTO);
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void deleteById(Long id){
        if(!userRepository.existsById(id)){
            throw new ResourceNotFoundException("Resource not found.");
        }
        try{
            userRepository.deleteById(id);
        }
        catch(DataIntegrityViolationException e){
            throw new DataBaseException("Data Base failure.");
        }
    }

    
    public static void copyDtoToEntity(UserRequest request, User entity){
        entity.setName(request.name());
        entity.setEmail(request.email());
        entity.setPhone(request.phone());
    }
}

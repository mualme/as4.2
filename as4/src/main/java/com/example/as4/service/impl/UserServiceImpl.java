package com.example.as4.service.impl;

import com.example.as4.model.dto.UserDTO;
import com.example.as4.model.entity.User;
import com.example.as4.repository.UserRepository;
import com.example.as4.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
@Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @Override
    public UserDTO create(UserDTO dto) {
        User user = User.builder()
                .name(dto.getName())
                .cellNumber(dto.getCellNumber())
                .type(dto.getType())
                .price(dto.getPrice())
                .duration(dto.getDuration())
                .build();

        user = userRepository.save(user);
        dto.setId(user.getId());
        return dto;    }
    @Override
    public UserDTO getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDTO(user);
    }



    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    @Override
    public UserDTO update(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));        user.setName(dto.getName());
        user.setCellNumber(dto.getCellNumber());
        user.setType(dto.getType());
        user.setPrice(dto.getPrice());
        user.setDuration(dto.getDuration());
        userRepository.save(user);
        return mapToDTO(user);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .cellNumber(user.getCellNumber())
                .type(user.getType())
                .price(user.getPrice())
                .duration(user.getDuration())
                .build();
    }
}
















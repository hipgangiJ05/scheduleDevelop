package org.example.scheduledevelop.user.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.scheduledevelop.user.dto.*;
import org.example.scheduledevelop.user.entity.User;
import org.example.scheduledevelop.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    @Transactional
    public SignupUserResponse signup(SignupUserRequest request) {
            User user = new User(request.getName(), request.getEmail(), request.getPassword());
            User savedUser = userRepository.save(user);
            return new SignupUserResponse(savedUser.getId(), savedUser.getName(), savedUser.getEmail(), savedUser.getCreateAt(), savedUser.getUpdateAt());
    }

    @Transactional(readOnly = true)
    public List<GetUserResponse> getAll() {
        List<User> users = userRepository.findAll();
        List<GetUserResponse> dtos = new ArrayList<>();
        for (User user : users) {
            GetUserResponse dto = new GetUserResponse(
                    user.getId(), user.getName(), user.getEmail(), user.getCreateAt(), user.getUpdateAt()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    @Transactional(readOnly = true)
    public GetUserResponse getOne(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다.")
        );
        return new GetUserResponse(
                user.getId(), user.getName(),  user.getEmail(), user.getCreateAt(), user.getUpdateAt()
        );
    }

    @Transactional
    public UpdateUserResponse update(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 일정입니다.")
        );
        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalStateException("비밀번호가 다릅니다.");
        } else {
            user.update(request.getEmail());
        }
        userRepository.flush();
        return new UpdateUserResponse(user.getId(), user.getName(), user.getEmail(), user.getUpdateAt());
    }

    @Transactional
    public void delete(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("없는 일정입니다.")
        );
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public SessionUser login(@Valid LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 유저입니다.")
        );
        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalStateException("비밀번호가 올바르지 않습니다.");
        }
        return new SessionUser(user.getId(), user.getName(), user.getEmail());
    }
}

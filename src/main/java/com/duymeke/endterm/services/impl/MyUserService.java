package com.duymeke.endterm.services.impl;


import com.duymeke.endterm.models.Permission;
import com.duymeke.endterm.models.UserModel;
import com.duymeke.endterm.repositories.PermissionRepository;
import com.duymeke.endterm.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class MyUserService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel model = userRepository.findByEmail(username);

        if(Objects.nonNull(model)) {
            return model;
        }

        throw new UsernameNotFoundException("User not found");
    }

    public void register(UserModel model) {
        UserModel check = userRepository.findByEmail(model.getEmail());
        if (check == null) {
            model.setPassword(passwordEncoder.encode(model.getPassword()));
            List<Permission> permissions = List.of(permissionRepository.findByName("ROLE_USER"));

            model.setPermissions(permissions);
            userRepository.save(model);
        }
    }

}

package org.river.oem.service;

import org.river.oem.dto.UserRecord;
import org.river.oem.entity.User;
import org.river.oem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<UserRecord> findAllUsers(){
        return userRepository.findAll().stream()
                .map(x->{
                    UserRecord u=new UserRecord(x.getUsername(),x.getRole());
                    return u;
                })
                .collect(Collectors.toList());
    }
}

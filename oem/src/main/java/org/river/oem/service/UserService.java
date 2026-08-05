package org.river.oem.service;

import org.river.oem.dto.LoginResponse;
import org.river.oem.dto.MenuItem;
import org.river.oem.dto.RegisterRequest;
import org.river.oem.dto.UserRecord;
import org.river.oem.entity.Store;
import org.river.oem.entity.User;
import org.river.oem.enums.ROLE;
import org.river.oem.repository.StoreRepository;
import org.river.oem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    StoreRepository storeRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<UserRecord> findAllUsers(){
        return userRepository.findAll().stream()
                .map(x->{
                    return new UserRecord(x.getName(), x.getRole().name());
                })
                .collect(Collectors.toList());
    }

    public String createUser(RegisterRequest req){
        if (userRepository.findByName(req.username()).isPresent())
            return "Username already exists";

        if(req.role().matches(ROLE.ADMIN.name()))
            return "ADMIN already exists";

        User parent=userRepository.findByName(req.parentUserName()).get();
        Store store=storeRepository.findById(Long.valueOf(req.storeId())).get();
        User user = new User();
        user.setName(req.username());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setRole(ROLE.valueOf(req.role()));
        user.setPhoneNumber(req.phoneNumber());
        user.setEmail(req.emailId());
        user.setParent(parent);
        user.setStore(store);
        userRepository.save(user);
        return "Created "+user.getName()+" successfully";
    }

    MenuItem userCreationMenuItem=new MenuItem("user-creation","/userCreation");
    MenuItem leadCreationMenuItem=new MenuItem("lead-creation","/leadCreation");

    public LoginResponse createLoginResponse(User user, String token){
        List<MenuItem> menuItems=new ArrayList<>();
        switch (user.getRole()) {
            case ADMIN -> adminMenus(menuItems);
            case SALES_EXECUTIVE -> salesExecutiveMenus(menuItems);
            case SALES_HEAD -> salesHeadMenus(menuItems);
            case SALES_MANAGER -> salesManagerMenus(menuItems);
        }
        return new LoginResponse(user.getPhoneNumber(),user.getName(),user.getRole().toString(),token,menuItems);
    }

    private void salesManagerMenus(List<MenuItem> menuItems) {
        menuItems.add(leadCreationMenuItem);
    }

    private void salesHeadMenus(List<MenuItem> menuItems) {
    }

    private void salesExecutiveMenus(List<MenuItem> menuItems) {
        menuItems.add(leadCreationMenuItem);
    }

    private void adminMenus(List<MenuItem> menuItems) {
        menuItems.add(userCreationMenuItem);
    }

    public List<UserRecord> findExecutiveUsers(String name) {
        User salesHead = userRepository.findByPhoneNumber(name).get();
        return userRepository.findByParentId(salesHead.getId()).stream().map(x->{
            UserRecord u=new UserRecord(x.getName(), x.getRole().name());
            return u;
        }).collect(Collectors.toList());
    }
}

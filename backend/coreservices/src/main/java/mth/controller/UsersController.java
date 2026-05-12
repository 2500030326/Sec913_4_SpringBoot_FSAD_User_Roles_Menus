package mth.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mth.models.Menus;
import mth.models.Roles;
import mth.models.Rolesmapping;
import mth.models.Users;

import mth.repository.MenusRepository;
import mth.repository.RolesMappingRepository;
import mth.repository.RolesRepository;
import mth.repository.UsersRepository;

import mth.services.UsersService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/authservice")
public class UsersController {

    @Autowired
    UsersService US;

    @Autowired
    RolesRepository RR;

    @Autowired
    MenusRepository MR;

    @Autowired
    RolesMappingRepository RMR;

    @Autowired
    UsersRepository UR;

    // SIGNUP
    @PostMapping("/signup")
    public Object signup(@RequestBody Users U)
    {
        return US.signup(U);
    }

    // SIGNIN
    @PostMapping("/signin")
    public Object signin(@RequestBody Map<String, Object> data)
    {
        return US.signin(data);
    }

    // USER INFO
    @GetMapping("/uinfo")
    public Object uinfo(@RequestHeader("Token") String token)
    {
        return US.uinfo(token);
    }

    // TEST API
    @GetMapping("/test")
    public String testMethod()
    {
        return "Welcome I'm fine";
    }

    // SAVE ROLE
    @PostMapping("/roles")
    public Object saveRole(@RequestBody Roles R)
    {
        return RR.save(R);
    }

    // GET ALL ROLES
    @GetMapping("/roles")
    public List<Roles> getRoles()
    {
        return RR.findAll();
    }

    // SAVE MENU
    @PostMapping("/menus")
    public Object saveMenu(@RequestBody Menus M)
    {
        return MR.save(M);
    }

    // GET ALL MENUS
    @GetMapping("/menus")
    public List<Menus> getMenus()
    {
        return MR.findAll();
    }

    // SAVE ROLE MAPPING
    @PostMapping("/rolesmapping")
    public Object saveMapping(@RequestBody Rolesmapping RM)
    {
        return RMR.save(RM);
    }

    // LIST USERS
    @GetMapping("/listusers")
    public List<Users> listUsers()
    {
        return UR.findAll();
    }
}
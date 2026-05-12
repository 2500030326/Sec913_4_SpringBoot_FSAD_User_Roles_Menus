package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mth.models.Users;
import mth.repository.UsersRepository;

@Service
public class UsersService {

    @Autowired
    UsersRepository UR;

    @Autowired
    JwtService JWT;

    // SIGNUP
    public Object signup(Users U)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Object id = UR.checkByEmail(U.getEmail());

            if(id != null)
            {
                response.put("code", 501);
                response.put("message", "Email ID already registered");
            }
            else
            {
                // DEFAULT ROLE = USER
                U.setRole(1);

                // ACTIVE STATUS
                U.setStatus(1);

                // SAVE USER
                UR.save(U);

                response.put("code", 200);
                response.put("message", "User account has been created.");
            }

        }catch(Exception e)
        {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // SIGNIN
    public Object signin(Map<String, Object> data)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Object role = UR.validateCredentials(

                    data.get("username").toString(),
                    data.get("password").toString()
            );

            if(role != null)
            {
                Users U = (Users) UR.findByEmail(
                        data.get("username").toString()
                );

                response.put("code", 200);

                response.put(
                        "jwt",
                        JWT.generateJWT(data.get("username"), role)
                );

                // IMPORTANT
                response.put("role", U.getRole());

                response.put("fullname", U.getFullname());

                response.put("email", U.getEmail());
            }
            else
            {
                response.put("code", 404);
                response.put("message", "Invalid Credentials!");
            }

        }catch(Exception e)
        {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    // USER INFO
    public Object uinfo(String token)
    {
        Map<String, Object> response = new HashMap<>();

        try
        {
            Map<String, Object> payload = JWT.validateJWT(token);

            String email = (String) payload.get("username");

            Users U = (Users) UR.findByEmail(email);

            List<Object> menuList = UR.getMenus(
                    Long.valueOf(U.getRole())
            );

            response.put("code", 200);

            response.put("fullname", U.getFullname());

            // IMPORTANT
            response.put("role", U.getRole());

            response.put("menulist", menuList);
        }
        catch(Exception e)
        {
            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }
}
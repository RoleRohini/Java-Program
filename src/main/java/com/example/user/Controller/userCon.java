package com.example.user.Controller;

import com.example.user.Model.userModel;
import com.example.user.Service.userService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class userCon {

    private final userService service;

    public userCon(userService service) {
        this.service = service;
    }

    @PostMapping("/save")
    public userModel save(@RequestBody userModel user1) {
        return service.saveUser(user1);
    }

    @GetMapping("/all")
    public List<userModel> getAllUsers(){
        return service.getAllUsers();
    }

    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable int id){
        service.delete(id);
    }

    @PutMapping("/update/{id}")
    public userModel updateUser(@PathVariable int id, @RequestBody userModel user)
    {
        return service.updateuser(id, user);
    }

    @PatchMapping("/patch/{id}")
    public userModel patchUser(@PathVariable int id,@RequestBody userModel user){
        return service.patchUser(id,user);
    }

}
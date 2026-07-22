package com.example.user.Service;

import com.example.user.Model.userModel;
import com.example.user.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {

    private final UserRepository repository;

    public userService(UserRepository repository) {
        this.repository = repository;
    }
     // saver user
    public userModel saveUser(userModel user) {
        return repository.save(user);
    }

    //get
    public List<userModel> getAllUsers(){
        return repository.findAll();

    }

    //delete

    public void delete(int id){
        repository.deleteById(id);
    }

    // update or put
    public userModel updateuser(int id,userModel user){
        userModel existingUser = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("uesr not found"));
        existingUser.setName(user.getName());
        existingUser.setCity(user.getCity());
        existingUser.setEmail(user.getEmail());

        return repository.save(existingUser);
    }

    //Patch
    public userModel patchUser(int id,userModel user)
    {
        userModel existingUser = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("user not found"));

        if(user.getName() != null){
            existingUser.setName(user.getName());
        }
        if(user.getCity() != null){
            existingUser.setCity(user.getCity());
        }
        if(user.getEmail()!= null){
            existingUser.setEmail(user.getEmail());
        }
        return repository.save(existingUser);

    }



}

package net.engineering.JornalApp.repository;

import net.engineering.JornalApp.Repository.userRepositoryImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class userRepositoryImplTests {

    @Autowired
    private userRepositoryImpl userRepository;
    @Test
    public void testSaveNewUser(){
        Assertions.assertNotNull(userRepository.getUserForSA());
    }
}


package net.engineering.JornalApp.service;

//import org.mockito.Mock;
import net.engineering.JornalApp.Repository.userRepository;
import net.engineering.JornalApp.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

@SpringBootTest
public class UserDetailServiceImplTests {

    @InjectMocks
    private  UserDetailsServiceImpl userDetailsService;

    @MockitoBean
    private userRepository userRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }
    @Test
    void loadUserByUsernameTest(){
        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("ram").password("inhakjf").roles(new ArrayList<>()).build());
        UserDetails user= userDetailsService.loadUserByUsername("ram");
    }
}

package net.engineering.JornalApp.service;

import net.engineering.JornalApp.Repository.journalEntryRepository;
import net.engineering.JornalApp.Repository.userRepository;
import net.engineering.JornalApp.entity.User;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class userServiceTests {

    @Autowired
    private userRepository userRepository;

    @Autowired
    private journalEntryService journalEntryService;

    @Autowired
    private userService userService;

    @ParameterizedTest
//    @ValueSource(strings = {
//            "ram",
//            "shyan",
//            "vipul"
//    })
    @ArgumentsSource(UserArgumentProvider.class)
    public void testSaveNewUser(User user){
        assertTrue(userService.saveNewUser(user));
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,12",
            "3,3,9"
    })
    public void tes(int a, int b ,int expected){
        assertEquals(expected,a+b);
    }

}

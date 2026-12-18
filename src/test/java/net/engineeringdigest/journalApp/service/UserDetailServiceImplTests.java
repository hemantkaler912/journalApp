package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.repository.UserRepository;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import static org.mockito.Mockito.*;

//public class UserDetailServiceImplTests {

//    @Autowired
//    private UserDeatilsServiceImpl userDeatilsService;

//    @MockBean
//    private UserRepository userRepository;
//
//    void loadUserByUsernameTest(){
//        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().username("ram").password("incripted").build())
//        UserDetails user = userDeatilsService.loadUserByUsername("ram");
//    }
//}

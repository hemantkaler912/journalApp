package net.engineeringdigest.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    void testSendMail(){
        emailService.sendEmail("hemantkaler0123@gmail.com","Sendi mail by help of java","Hi" +
                "this mail is send by hemant kaler" +
                "and by the help of java and spring boot" +
                "main purpose of this mail is learning mail sender");
    }
}

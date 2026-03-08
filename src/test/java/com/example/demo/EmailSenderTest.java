package com.example.demo;

import com.example.demo.util.EmailSenderUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailSenderTest {


    // 2. @Autowired gọi thẳng class của bạn ra dùng như trong Controller
    @Autowired
    private EmailSenderUtil emailSenderUtil;

    @Test
    void sendTestMail_Success() {
        // Gọi hàm cần test
        emailSenderUtil.sendTestMail("luuvuthanhlam12@gmail.com", "Test Subject", "Test Content");
    }

    @Test
    void sendEmailTemplate_Success() {


        // Gọi hàm cần test
        emailSenderUtil.sendEmailTemplate("luuvuthanhlam12@gmail.com", "Test Subject", "Test Content");

    }
}

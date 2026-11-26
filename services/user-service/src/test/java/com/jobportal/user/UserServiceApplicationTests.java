package com.jobportal.user;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
    "jwt.secret=VGhpc0lzQVRlc3RPbmx5U2VjcmV0S2V5MTIzNDU2Nzg5MDEyMzQ1Ng==",
    "jwt.expiration=86400000"
})
class UserServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
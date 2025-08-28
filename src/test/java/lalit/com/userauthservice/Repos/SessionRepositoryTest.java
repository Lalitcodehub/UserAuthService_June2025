package lalit.com.userauthservice.Repos;

import lalit.com.userauthservice.Models.Session;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SessionRepositoryTest {

    @Autowired
    SessionRepository sessionRepository;

    @Test
    public void testSessionId(){
//        Optional<Session> session = sessionRepository.findByToken("eyJhbGciOiJIUzI1NiJ9.eyJnZW4iOjE3NTQ3Mzc4NjQ0MzEsInBob25lIjoiMzYzNjM2MzY4Iiwic2NvcGUiOltdLCJpc3MiOiJzY2FsZXIiLCJleHAiOjE3NTQ3Mzc5NjQ0MzEsImVtYWlsIjoic2NhODk3MjAwMEBnbWFpbC5jb20iLCJ1c2VybmFtZSI6Ik1hZGhhdmEifQ.xgF8ZMTwnpdOQWrhauFhXTRDWb2kwpnF7U3eiJ7ZWv4");
//       System.out.println(session.get().getUser().getId());
//        assertTrue(session.isPresent());
        Optional<Session> session = sessionRepository.findByTokenAndUser_Id("eyJhbGciOiJIUzI1NiJ9.eyJnZW4iOjE3NTQ3Mzc4NjQ0MzEsInBob25lIjoiMzYzNjM2MzY4Iiwic2NvcGUiOltdLCJpc3MiOiJzY2FsZXIiLCJleHAiOjE3NTQ3Mzc5NjQ0MzEsImVtYWlsIjoic2NhODk3MjAwMEBnbWFpbC5jb20iLCJ1c2VybmFtZSI6Ik1hZGhhdmEifQ.xgF8ZMTwnpdOQWrhauFhXTRDWb2kwpnF7U3eiJ7ZWv4" ,6L);
        System.out.println(session.get().getUser().getId());
        assertTrue(session.isPresent());
    }
}
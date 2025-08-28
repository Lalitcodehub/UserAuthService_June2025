package lalit.com.userauthservice.Repos;

import lalit.com.userauthservice.Models.Session;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SessionRepository extends CrudRepository<Session, Long> {
    Optional<Session> findByTokenAndUser_Id(String token, Long UserId);
    Optional<Session> findByToken(String token);
    Optional<Session> findByUser_Id(Long UserId);
}

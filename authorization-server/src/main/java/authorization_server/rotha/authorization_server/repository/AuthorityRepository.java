package authorization_server.rotha.authorization_server.repository;

import authorization_server.rotha.authorization_server.domain.Authority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorityRepository extends JpaRepository<Authority, Long> {

    Optional<Authority> findByName(String name);

    boolean existsByName(String name);
}

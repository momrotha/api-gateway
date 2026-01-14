package authorization_server.rotha.authorization_server.repository;


import authorization_server.rotha.authorization_server.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    boolean existsByName(String name);

    Optional<Role> findByName(String roleName);
}

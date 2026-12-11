package vn.edu.hcmute.week14.vd1.repository;

import vn.edu.hcmute.week14.vd1.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(String name);
}

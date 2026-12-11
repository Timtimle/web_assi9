package vn.edu.hcmute.week14.vd1.repository;

import vn.edu.hcmute.week14.vd1.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount, Long> {

    @Query("select u from UserAccount u join fetch u.role where lower(u.email)=lower(:identifier)")
    Optional<UserAccount> findForLogin(@Param("identifier")
    String identifier);

    boolean existsByEmailIgnoreCase(String email);
}

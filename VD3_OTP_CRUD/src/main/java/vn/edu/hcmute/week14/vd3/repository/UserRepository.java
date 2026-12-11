package vn.edu.hcmute.week14.vd3.repository;

import vn.edu.hcmute.week14.vd3.entity.UserAccount;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.*;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount, Long> {

    @Query("select u from UserAccount u join fetch u.role where lower(u.username)=lower(:identifier) or lower(u.email)=lower(:identifier)")
    Optional<UserAccount> findForLogin(@Param("identifier")
    String identifier);

    Optional<UserAccount> findByEmailIgnoreCase(String email);

    Optional<UserAccount> findByUsernameIgnoreCase(String username);

    boolean existsByUsernameIgnoreCase(String username);

    boolean existsByEmailIgnoreCase(String email);

    @Query("select u from UserAccount u where lower(u.username) like lower(concat(\'%\',:q,\'%\')) or lower(u.email) like lower(concat(\'%\',:q,\'%\')) or lower(u.fullName) like lower(concat(\'%\',:q,\'%\'))")
    Page<UserAccount> search(@Param("q")
    String q, Pageable page);
}

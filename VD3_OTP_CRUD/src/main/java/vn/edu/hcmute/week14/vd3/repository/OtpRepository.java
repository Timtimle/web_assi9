package vn.edu.hcmute.week14.vd3.repository;

import vn.edu.hcmute.week14.vd3.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpToken, Long> {

    Optional<OtpToken> findTopByEmailIgnoreCaseAndPurposeOrderByCreatedAtDesc(String email, OtpPurpose purpose);

    void deleteByEmailIgnoreCaseAndPurpose(String email, OtpPurpose purpose);
}

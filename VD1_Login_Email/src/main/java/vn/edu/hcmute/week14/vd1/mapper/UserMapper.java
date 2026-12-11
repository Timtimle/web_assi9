package vn.edu.hcmute.week14.vd1.mapper;

import org.springframework.stereotype.Component;
import vn.edu.hcmute.week14.vd1.dto.UserSummary;
import vn.edu.hcmute.week14.vd1.entity.UserAccount;

@Component
public class UserMapper {

    public UserSummary toDto(UserAccount user) {
        if (user == null) {
            return null;
        }

        UserSummary summary = new UserSummary();
        summary.setFullName(user.getFullName());
        summary.setEmail(user.getEmail());

        if (user.getRole() != null) {
            summary.setRole(user.getRole().getName());
        }

        return summary;
    }
}

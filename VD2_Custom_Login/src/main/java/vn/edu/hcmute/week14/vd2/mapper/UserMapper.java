package vn.edu.hcmute.week14.vd2.mapper;

import org.springframework.stereotype.Component;
import vn.edu.hcmute.week14.vd2.dto.UserSummary;
import vn.edu.hcmute.week14.vd2.entity.UserAccount;

@Component
public class UserMapper {

    public UserSummary toDto(UserAccount user) {
        if (user == null) {
            return null;
        }

        UserSummary summary = new UserSummary();
        summary.setFullName(user.getFullName());
        summary.setEmail(user.getEmail());
        summary.setUsername(user.getUsername());
        summary.setImageUrl(user.getImageUrl());

        if (user.getRole() != null) {
            summary.setRole(user.getRole().getName());
        }

        return summary;
    }
}

package vn.edu.hcmute.week14.vd3.mapper;

import org.springframework.stereotype.Component;
import vn.edu.hcmute.week14.vd3.dto.UserDTO;
import vn.edu.hcmute.week14.vd3.dto.UserForm;
import vn.edu.hcmute.week14.vd3.entity.UserAccount;

@Component
public class UserMapper {

    public UserDTO toDto(UserAccount entity) {
        if (entity == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setEmail(entity.getEmail());
        dto.setFullName(entity.getFullName());
        dto.setImageUrl(entity.getImageUrl());
        dto.setEnabled(entity.isEnabled());

        if (entity.getRole() != null) {
            dto.setRoleName(entity.getRole().getName());
        }

        return dto;
    }

    public UserAccount toEntity(UserForm form) {
        if (form == null) {
            return null;
        }

        UserAccount entity = new UserAccount();
        entity.setUsername(form.getUsername());
        entity.setEmail(form.getEmail());
        entity.setFullName(form.getFullName());
        entity.setEnabled(form.isEnabled());
        return entity;
    }
}

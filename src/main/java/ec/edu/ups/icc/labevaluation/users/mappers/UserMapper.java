package ec.edu.ups.icc.labevaluation.users.mappers;

import ec.edu.ups.icc.labevaluation.users.dtos.UserResponseDto;
import ec.edu.ups.icc.labevaluation.users.entities.UserEntity;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponseDto toDto(UserEntity entity) {
        if (entity == null) {
            return null;
        }

        Set<String> roles = (entity.getRoles() != null)
                ? entity.getRoles().stream()
                        .filter(role -> role != null && role.getName() != null)
                        .map(role -> role.getName().name())
                        .collect(Collectors.toSet())
                : Set.of();

        return new UserResponseDto(
                entity.getId(),
                entity.getFullName(),
                entity.getEmail(),
                entity.getAge(),
                entity.isActive(),
                roles
        );
    }
}
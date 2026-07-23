package ec.edu.ups.icc.labevaluation.users.repositories;

import ec.edu.ups.icc.labevaluation.users.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByEmailAndDeletedFalse(String email);

    List<UserEntity> findByAgeGreaterThanEqualAndActiveTrueAndDeletedFalseOrderByFullNameAsc(Integer age);
}
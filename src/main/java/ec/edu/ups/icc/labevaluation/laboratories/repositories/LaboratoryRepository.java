package ec.edu.ups.icc.labevaluation.laboratories.repositories;

import ec.edu.ups.icc.labevaluation.laboratories.entities.LaboratoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LaboratoryRepository extends JpaRepository<LaboratoryEntity, Long> {

    List<LaboratoryEntity> findByCampus_IdAndCapacityGreaterThanEqualAndActiveTrueAndDeletedFalseAndCampus_ActiveTrueAndCampus_DeletedFalseOrderByCapacityDesc(Long campusId, Integer minCapacity
    );
}
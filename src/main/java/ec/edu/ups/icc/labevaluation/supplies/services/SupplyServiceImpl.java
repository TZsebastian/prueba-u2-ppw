package ec.edu.ups.icc.labevaluation.supplies.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.ups.icc.labevaluation.supplies.dtos.CreateSupplyDto;
import ec.edu.ups.icc.labevaluation.supplies.dtos.SupplyResponseDto;
import ec.edu.ups.icc.labevaluation.supplies.dtos.UpdateSupplyQuantityDto;
import ec.edu.ups.icc.labevaluation.supplies.entities.SupplyEntity;
import ec.edu.ups.icc.labevaluation.supplies.exceptions.SupplyConflictException;
import ec.edu.ups.icc.labevaluation.supplies.exceptions.SupplyNotFoundException;
import ec.edu.ups.icc.labevaluation.supplies.mappers.SupplyMapper;
import ec.edu.ups.icc.labevaluation.supplies.repositories.SupplyRepository;

@Service
public class SupplyServiceImpl implements SupplyService {

    private final SupplyRepository supplyRepository;
    private final SupplyMapper supplyMapper;

    public SupplyServiceImpl(SupplyRepository supplyRepository, SupplyMapper supplyMapper) {
        this.supplyRepository = supplyRepository;
        this.supplyMapper = supplyMapper;
    }

    @Override
    @Transactional
    public SupplyResponseDto create(CreateSupplyDto dto) {
        if (supplyRepository.existsByNameIgnoreCaseAndDeletedFalse(dto.name())) {
            throw new SupplyConflictException("El insumo con el nombre '" + dto.name() + "' ya existe.");
        }

        SupplyEntity entity = supplyMapper.toEntity(dto);
        SupplyEntity savedEntity = supplyRepository.save(entity);

        return supplyMapper.toDto(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SupplyResponseDto> findLowStock(Integer maxQuantity) {
        return supplyRepository
                .findByActiveTrueAndDeletedFalseAndQuantityLessThanOrderByQuantityAsc(maxQuantity)
                .stream()
                .map(supplyMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public SupplyResponseDto updateQuantity(Long id, UpdateSupplyQuantityDto dto) {
        SupplyEntity entity = supplyRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new SupplyNotFoundException("Insumo no encontrado con id: " + id));

        entity.setQuantity(dto.quantity());
        SupplyEntity updatedEntity = supplyRepository.save(entity);

        return supplyMapper.toDto(updatedEntity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        SupplyEntity entity = supplyRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new SupplyNotFoundException("Insumo no encontrado con id: " + id));

                
        if (entity.getQuantity() != null && entity.getQuantity() > 0) {
            throw new SupplyConflictException("Supply cannot be deleted while quantity is greater than zero");
        }

        entity.setDeleted(true);
        entity.setActive(false);

        supplyRepository.save(entity);
    }
}
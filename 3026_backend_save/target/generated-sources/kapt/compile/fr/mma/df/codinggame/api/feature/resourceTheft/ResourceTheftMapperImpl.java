package fr.mma.df.codinggame.api.feature.resourceTheft;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.core.enums.TheftStatus;
import fr.mma.df.codinggame.api.core.enums.TheftTargetType;
import fr.mma.df.codinggame.api.feature.player.Player;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ResourceTheftMapperImpl extends ResourceTheftMapper {

    @Override
    public ResourceTheft toEntity(ResourceTheftDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        ResourceTypeEnum resourceType = null;
        long amountAttempted = 0L;
        Long amountStolen = null;
        LocalDateTime resolveAt = null;
        long moneySpent = 0L;
        Double successRate = null;
        TheftStatus status = null;
        LocalDateTime createdAt = null;

        id = dto.getId();
        resourceType = dto.getResourceType();
        amountAttempted = dto.getAmountAttempted();
        amountStolen = dto.getAmountStolen();
        resolveAt = dto.getResolveAt();
        moneySpent = dto.getMoneySpent();
        successRate = dto.getSuccessRate();
        status = dto.getStatus();
        createdAt = dto.getCreatedAt();

        Player attacker = null;
        Player victim = null;
        TheftTargetType targetType = null;

        ResourceTheft resourceTheft = new ResourceTheft( id, attacker, victim, resourceType, amountAttempted, amountStolen, createdAt, resolveAt, moneySpent, successRate, targetType, status );

        return resourceTheft;
    }

    @Override
    public List<ResourceTheftDto> toDto(List<? extends ResourceTheft> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ResourceTheftDto> list = new ArrayList<ResourceTheftDto>( entities.size() );
        for ( ResourceTheft resourceTheft : entities ) {
            list.add( toDto( resourceTheft ) );
        }

        return list;
    }

    @Override
    public List<ResourceTheft> toEntity(List<? extends ResourceTheftDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<ResourceTheft> list = new ArrayList<ResourceTheft>( dtos.size() );
        for ( ResourceTheftDto resourceTheftDto : dtos ) {
            list.add( toEntity( resourceTheftDto ) );
        }

        return list;
    }

    @Override
    public ResourceTheftDto toDto(ResourceTheft entity) {
        if ( entity == null ) {
            return null;
        }

        Double successRate = null;
        String id = null;
        ResourceTypeEnum resourceType = null;
        long amountAttempted = 0L;
        Long amountStolen = null;
        long moneySpent = 0L;
        LocalDateTime createdAt = null;
        LocalDateTime resolveAt = null;
        TheftStatus status = null;

        successRate = entity.getSuccessRate();
        id = entity.getId();
        resourceType = entity.getResourceType();
        amountAttempted = entity.getAmountAttempted();
        amountStolen = entity.getAmountStolen();
        moneySpent = entity.getMoneySpent();
        createdAt = entity.getCreatedAt();
        resolveAt = entity.getResolveAt();
        status = entity.getStatus();

        ChanceTheft chance = null;

        ResourceTheftDto resourceTheftDto = new ResourceTheftDto( id, resourceType, amountAttempted, amountStolen, successRate, moneySpent, createdAt, resolveAt, status, chance );

        return resourceTheftDto;
    }

    @Override
    public ResourceTheft partialUpdate(ResourceTheftDto dto, ResourceTheft entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getResourceType() != null ) {
            entity.setResourceType( dto.getResourceType() );
        }
        entity.setAmountAttempted( dto.getAmountAttempted() );
        if ( dto.getAmountStolen() != null ) {
            entity.setAmountStolen( dto.getAmountStolen() );
        }
        if ( dto.getResolveAt() != null ) {
            entity.setResolveAt( dto.getResolveAt() );
        }
        entity.setMoneySpent( dto.getMoneySpent() );
        if ( dto.getSuccessRate() != null ) {
            entity.setSuccessRate( dto.getSuccessRate() );
        }
        if ( dto.getStatus() != null ) {
            entity.setStatus( dto.getStatus() );
        }

        return entity;
    }
}

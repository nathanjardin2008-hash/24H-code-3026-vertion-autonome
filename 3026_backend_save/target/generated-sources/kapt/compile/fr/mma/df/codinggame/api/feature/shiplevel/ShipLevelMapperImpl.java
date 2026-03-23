package fr.mma.df.codinggame.api.feature.shiplevel;

import fr.mma.df.codinggame.api.feature.ship.Ship;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:26+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ShipLevelMapperImpl extends ShipLevelMapper {

    @Override
    public ShipLevelDto toDto(ShipLevel entity) {
        if ( entity == null ) {
            return null;
        }

        ShipLevelDto shipLevelDto = new ShipLevelDto();

        shipLevelDto.setId( entity.getId() );
        shipLevelDto.setName( entity.getName() );
        shipLevelDto.setVisibilityRange( entity.getVisibilityRange() );
        shipLevelDto.setMaxMovement( entity.getMaxMovement() );
        shipLevelDto.setSpeed( entity.getSpeed() );

        return shipLevelDto;
    }

    @Override
    public ShipLevel toEntity(ShipLevelDto dto) {
        if ( dto == null ) {
            return null;
        }

        String name = null;
        int visibilityRange = 0;
        int maxMovement = 0;
        long speed = 0L;
        Integer id = null;

        name = dto.getName();
        if ( dto.getVisibilityRange() != null ) {
            visibilityRange = dto.getVisibilityRange();
        }
        if ( dto.getMaxMovement() != null ) {
            maxMovement = dto.getMaxMovement();
        }
        if ( dto.getSpeed() != null ) {
            speed = dto.getSpeed();
        }
        id = dto.getId();

        Integer costResourcePers = null;
        Integer costResourceA = null;
        Integer costResourceB = null;
        List<Ship> ships = null;

        ShipLevel shipLevel = new ShipLevel( id, name, visibilityRange, maxMovement, speed, costResourcePers, costResourceA, costResourceB, ships );

        linkShips( shipLevel );

        return shipLevel;
    }

    @Override
    public List<ShipLevelDto> toDto(List<? extends ShipLevel> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ShipLevelDto> list = new ArrayList<ShipLevelDto>( entities.size() );
        for ( ShipLevel shipLevel : entities ) {
            list.add( toDto( shipLevel ) );
        }

        return list;
    }

    @Override
    public List<ShipLevel> toEntity(List<? extends ShipLevelDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<ShipLevel> list = new ArrayList<ShipLevel>( dtos.size() );
        for ( ShipLevelDto shipLevelDto : dtos ) {
            list.add( toEntity( shipLevelDto ) );
        }

        return list;
    }

    @Override
    public ShipLevel partialUpdate(ShipLevelDto dto, ShipLevel entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getVisibilityRange() != null ) {
            entity.setVisibilityRange( dto.getVisibilityRange() );
        }
        if ( dto.getMaxMovement() != null ) {
            entity.setMaxMovement( dto.getMaxMovement() );
        }
        if ( dto.getSpeed() != null ) {
            entity.setSpeed( dto.getSpeed() );
        }

        linkShips( entity );

        return entity;
    }
}

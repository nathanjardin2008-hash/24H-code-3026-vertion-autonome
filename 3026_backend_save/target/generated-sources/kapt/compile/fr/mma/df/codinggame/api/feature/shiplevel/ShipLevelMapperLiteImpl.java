package fr.mma.df.codinggame.api.feature.shiplevel;

import fr.mma.df.codinggame.api.feature.ship.Ship;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ShipLevelMapperLiteImpl extends ShipLevelMapperLite {

    @Override
    public ShipLevel toEntity(ShipLevelLiteDto shipLevelLiteDto) {
        if ( shipLevelLiteDto == null ) {
            return null;
        }

        String name = null;
        int visibilityRange = 0;
        int maxMovement = 0;
        long speed = 0L;
        Integer id = null;

        name = shipLevelLiteDto.getName();
        if ( shipLevelLiteDto.getVisibilityRange() != null ) {
            visibilityRange = shipLevelLiteDto.getVisibilityRange();
        }
        if ( shipLevelLiteDto.getMaxMovement() != null ) {
            maxMovement = shipLevelLiteDto.getMaxMovement();
        }
        if ( shipLevelLiteDto.getSpeed() != null ) {
            speed = shipLevelLiteDto.getSpeed();
        }
        id = shipLevelLiteDto.getId();

        Integer costResourcePers = null;
        Integer costResourceA = null;
        Integer costResourceB = null;
        List<Ship> ships = null;

        ShipLevel shipLevel = new ShipLevel( id, name, visibilityRange, maxMovement, speed, costResourcePers, costResourceA, costResourceB, ships );

        return shipLevel;
    }

    @Override
    public ShipLevelLiteDto toDto(ShipLevel shipLevel) {
        if ( shipLevel == null ) {
            return null;
        }

        ShipLevelLiteDto shipLevelLiteDto = new ShipLevelLiteDto();

        shipLevelLiteDto.setId( shipLevel.getId() );
        shipLevelLiteDto.setName( shipLevel.getName() );
        shipLevelLiteDto.setVisibilityRange( shipLevel.getVisibilityRange() );
        shipLevelLiteDto.setMaxMovement( shipLevel.getMaxMovement() );
        shipLevelLiteDto.setSpeed( shipLevel.getSpeed() );

        return shipLevelLiteDto;
    }

    @Override
    public ShipLevel partialUpdate(ShipLevelLiteDto shipLevelLiteDto, ShipLevel shipLevel) {
        if ( shipLevelLiteDto == null ) {
            return shipLevel;
        }

        if ( shipLevelLiteDto.getName() != null ) {
            shipLevel.setName( shipLevelLiteDto.getName() );
        }
        if ( shipLevelLiteDto.getVisibilityRange() != null ) {
            shipLevel.setVisibilityRange( shipLevelLiteDto.getVisibilityRange() );
        }
        if ( shipLevelLiteDto.getMaxMovement() != null ) {
            shipLevel.setMaxMovement( shipLevelLiteDto.getMaxMovement() );
        }
        if ( shipLevelLiteDto.getSpeed() != null ) {
            shipLevel.setSpeed( shipLevelLiteDto.getSpeed() );
        }

        return shipLevel;
    }
}

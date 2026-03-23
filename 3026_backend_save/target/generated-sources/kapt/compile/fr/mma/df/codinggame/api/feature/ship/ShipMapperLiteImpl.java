package fr.mma.df.codinggame.api.feature.ship;

import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelMapperLite;
import java.time.LocalDateTime;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ShipMapperLiteImpl implements ShipMapperLite {

    @Autowired
    private ShipLevelMapperLite shipLevelMapperLite;

    @Override
    public Ship toEntity(ShipLiteDto shipLiteDto) {
        if ( shipLiteDto == null ) {
            return null;
        }

        Integer availableMove = null;
        LocalDateTime lastMoveAt = null;
        ShipLevel level = null;
        String id = null;

        availableMove = shipLiteDto.getAvailableMove();
        lastMoveAt = shipLiteDto.getLastMoveAt();
        level = shipLevelMapperLite.toEntity( shipLiteDto.getLevel() );
        id = shipLiteDto.getId();

        Player player = null;
        List<PositionHistory> positionHistory = null;
        Cell currentPosition = null;
        List<CellState> map = null;
        boolean immobilized = false;
        String distressCause = null;

        Ship ship = new Ship( id, availableMove, lastMoveAt, player, level, positionHistory, currentPosition, map, immobilized, distressCause );

        return ship;
    }

    @Override
    public ShipLiteDto toLiteDto(Ship ship) {
        if ( ship == null ) {
            return null;
        }

        ShipLiteDto shipLiteDto = new ShipLiteDto();

        shipLiteDto.setId( ship.getId() );
        shipLiteDto.setAvailableMove( ship.getAvailableMove() );
        shipLiteDto.setLastMoveAt( ship.getLastMoveAt() );
        shipLiteDto.setLevel( shipLevelMapperLite.toDto( ship.getLevel() ) );

        return shipLiteDto;
    }

    @Override
    public ShipLiteDto dtoToLiteDto(ShipDto shipDto) {
        if ( shipDto == null ) {
            return null;
        }

        ShipLiteDto shipLiteDto = new ShipLiteDto();

        shipLiteDto.setId( shipDto.getId() );
        shipLiteDto.setAvailableMove( shipDto.getAvailableMove() );
        shipLiteDto.setLastMoveAt( shipDto.getLastMoveAt() );
        shipLiteDto.setLevel( shipDto.getLevel() );

        return shipLiteDto;
    }

    @Override
    public Ship partialUpdate(ShipLiteDto shipLiteDto, Ship ship) {
        if ( shipLiteDto == null ) {
            return ship;
        }

        if ( shipLiteDto.getAvailableMove() != null ) {
            ship.setAvailableMove( shipLiteDto.getAvailableMove() );
        }
        if ( shipLiteDto.getLastMoveAt() != null ) {
            ship.setLastMoveAt( shipLiteDto.getLastMoveAt() );
        }
        if ( shipLiteDto.getLevel() != null ) {
            if ( ship.getLevel() == null ) {
                ship.setLevel( new ShipLevel() );
            }
            shipLevelMapperLite.partialUpdate( shipLiteDto.getLevel(), ship.getLevel() );
        }

        return ship;
    }
}

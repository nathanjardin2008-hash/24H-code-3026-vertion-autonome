package fr.mma.df.codinggame.api.feature.ship;

import fr.mma.df.codinggame.api.core.enums.CellTypeEnum;
import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cell.CellLiteDto;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.error.Error;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.offre.Offre;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerLiteDto;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.resource.Resource;
import fr.mma.df.codinggame.api.feature.risk.Risk;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto;
import fr.mma.df.codinggame.api.feature.storage.Storage;
import java.time.LocalDateTime;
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
public class ShipMapperImpl extends ShipMapper {

    @Override
    public ShipDto toDto(Ship entity) {
        if ( entity == null ) {
            return null;
        }

        ShipDto shipDto = new ShipDto();

        shipDto.setId( entity.getId() );
        shipDto.setAvailableMove( entity.getAvailableMove() );
        shipDto.setLastMoveAt( entity.getLastMoveAt() );
        shipDto.setPlayer( playerToPlayerLiteDto( entity.getPlayer() ) );
        shipDto.setLevel( shipLevelToShipLevelLiteDto( entity.getLevel() ) );
        shipDto.setCurrentPosition( cellToCellLiteDto( entity.getCurrentPosition() ) );

        return shipDto;
    }

    @Override
    public Ship toEntity(ShipDto dto) {
        if ( dto == null ) {
            return null;
        }

        Integer availableMove = null;
        LocalDateTime lastMoveAt = null;
        Player player = null;
        ShipLevel level = null;
        Cell currentPosition = null;
        String id = null;

        availableMove = dto.getAvailableMove();
        lastMoveAt = dto.getLastMoveAt();
        player = playerLiteDtoToPlayer( dto.getPlayer() );
        level = shipLevelLiteDtoToShipLevel( dto.getLevel() );
        currentPosition = cellLiteDtoToCell( dto.getCurrentPosition() );
        id = dto.getId();

        List<PositionHistory> positionHistory = null;
        List<CellState> map = null;
        boolean immobilized = false;
        String distressCause = null;

        Ship ship = new Ship( id, availableMove, lastMoveAt, player, level, positionHistory, currentPosition, map, immobilized, distressCause );

        linkPlayer( ship );
        linkMap( ship );

        return ship;
    }

    @Override
    public List<ShipDto> toDto(List<? extends Ship> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ShipDto> list = new ArrayList<ShipDto>( entities.size() );
        for ( Ship ship : entities ) {
            list.add( toDto( ship ) );
        }

        return list;
    }

    @Override
    public List<Ship> toEntity(List<? extends ShipDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Ship> list = new ArrayList<Ship>( dtos.size() );
        for ( ShipDto shipDto : dtos ) {
            list.add( toEntity( shipDto ) );
        }

        return list;
    }

    @Override
    public Ship partialUpdate(ShipDto dto, Ship entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getAvailableMove() != null ) {
            entity.setAvailableMove( dto.getAvailableMove() );
        }
        if ( dto.getLastMoveAt() != null ) {
            entity.setLastMoveAt( dto.getLastMoveAt() );
        }
        if ( dto.getPlayer() != null ) {
            if ( entity.getPlayer() == null ) {
                entity.setPlayer( new Player() );
            }
            playerLiteDtoToPlayer1( dto.getPlayer(), entity.getPlayer() );
        }
        if ( dto.getLevel() != null ) {
            if ( entity.getLevel() == null ) {
                entity.setLevel( new ShipLevel() );
            }
            shipLevelLiteDtoToShipLevel1( dto.getLevel(), entity.getLevel() );
        }
        if ( dto.getCurrentPosition() != null ) {
            if ( entity.getCurrentPosition() == null ) {
                entity.setCurrentPosition( new Cell() );
            }
            cellLiteDtoToCell1( dto.getCurrentPosition(), entity.getCurrentPosition() );
        }

        linkPlayer( entity );
        linkMap( entity );

        return entity;
    }

    protected PlayerLiteDto playerToPlayerLiteDto(Player player) {
        if ( player == null ) {
            return null;
        }

        String name = null;
        String color = null;
        String id = null;

        name = player.getName();
        color = player.getColor();
        id = player.getId();

        PlayerLiteDto playerLiteDto = new PlayerLiteDto( id, name, color );

        return playerLiteDto;
    }

    protected ShipLevelLiteDto shipLevelToShipLevelLiteDto(ShipLevel shipLevel) {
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

    protected CellLiteDto cellToCellLiteDto(Cell cell) {
        if ( cell == null ) {
            return null;
        }

        CellTypeEnum type = null;
        String id = null;
        int x = 0;
        int y = 0;
        int zone = 0;

        type = cell.getType();
        id = cell.getId();
        x = cell.getX();
        y = cell.getY();
        zone = cell.getZone();

        CellLiteDto cellLiteDto = new CellLiteDto( id, x, y, type, zone );

        return cellLiteDto;
    }

    protected Player playerLiteDtoToPlayer(PlayerLiteDto playerLiteDto) {
        if ( playerLiteDto == null ) {
            return null;
        }

        String id = null;
        String name = null;
        String color = null;

        id = playerLiteDto.getId();
        name = playerLiteDto.getName();
        color = playerLiteDto.getColor();

        String signUpCode = null;
        String discordKey = null;
        int quotient = 0;
        float money = 0.0f;
        String token = null;
        ResourceTypeEnum mainResource = null;
        List<Player> friends = null;
        Ship ship = null;
        Storage storage = null;
        List<Offre> offers = null;
        List<Resource> resources = null;
        Island home = null;
        List<DiscoveredIslands> discoveredIslands = null;
        List<Error> errors = null;

        Player player = new Player( id, signUpCode, name, color, discordKey, quotient, money, token, mainResource, friends, ship, storage, offers, resources, home, discoveredIslands, errors );

        return player;
    }

    protected ShipLevel shipLevelLiteDtoToShipLevel(ShipLevelLiteDto shipLevelLiteDto) {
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

    protected Cell cellLiteDtoToCell(CellLiteDto cellLiteDto) {
        if ( cellLiteDto == null ) {
            return null;
        }

        int x = 0;
        int y = 0;
        CellTypeEnum type = null;
        int zone = 0;
        String id = null;

        x = cellLiteDto.getX();
        y = cellLiteDto.getY();
        type = cellLiteDto.getType();
        zone = cellLiteDto.getZone();
        id = cellLiteDto.getId();

        List<Ship> ships = null;
        List<CellState> visibilityState = null;
        List<PositionHistory> positionHistory = null;
        Island island = null;
        Risk risk = null;

        Cell cell = new Cell( id, x, y, type, zone, ships, visibilityState, positionHistory, island, risk );

        return cell;
    }

    protected void playerLiteDtoToPlayer1(PlayerLiteDto playerLiteDto, Player mappingTarget) {
        if ( playerLiteDto == null ) {
            return;
        }

        mappingTarget.setId( playerLiteDto.getId() );
        mappingTarget.setName( playerLiteDto.getName() );
        mappingTarget.setColor( playerLiteDto.getColor() );
    }

    protected void shipLevelLiteDtoToShipLevel1(ShipLevelLiteDto shipLevelLiteDto, ShipLevel mappingTarget) {
        if ( shipLevelLiteDto == null ) {
            return;
        }

        mappingTarget.setName( shipLevelLiteDto.getName() );
        if ( shipLevelLiteDto.getVisibilityRange() != null ) {
            mappingTarget.setVisibilityRange( shipLevelLiteDto.getVisibilityRange() );
        }
        if ( shipLevelLiteDto.getMaxMovement() != null ) {
            mappingTarget.setMaxMovement( shipLevelLiteDto.getMaxMovement() );
        }
        if ( shipLevelLiteDto.getSpeed() != null ) {
            mappingTarget.setSpeed( shipLevelLiteDto.getSpeed() );
        }
    }

    protected void cellLiteDtoToCell1(CellLiteDto cellLiteDto, Cell mappingTarget) {
        if ( cellLiteDto == null ) {
            return;
        }

        mappingTarget.setX( cellLiteDto.getX() );
        mappingTarget.setY( cellLiteDto.getY() );
        mappingTarget.setType( cellLiteDto.getType() );
        mappingTarget.setZone( cellLiteDto.getZone() );
    }
}

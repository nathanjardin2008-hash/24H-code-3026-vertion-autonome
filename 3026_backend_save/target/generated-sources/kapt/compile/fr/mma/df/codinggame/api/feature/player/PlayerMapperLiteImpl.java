package fr.mma.df.codinggame.api.feature.player;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.error.Error;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.offre.Offre;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.resource.Resource;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import fr.mma.df.codinggame.api.feature.ship.ShipLiteDto;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevel;
import fr.mma.df.codinggame.api.feature.shiplevel.ShipLevelLiteDto;
import fr.mma.df.codinggame.api.feature.storage.Storage;
import fr.mma.df.codinggame.api.feature.storage.StorageLiteDto;
import fr.mma.df.codinggame.api.feature.storageLevel.StorageLevel;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PlayerMapperLiteImpl extends PlayerMapperLite {

    @Override
    public Player toEntity(PlayerLiteDto playerLiteDto) {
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

    @Override
    public PlayerLiteDto toDto(Player player) {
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

    @Override
    public Player partialUpdate(PlayerLiteDto playerLiteDto, Player player) {
        if ( playerLiteDto == null ) {
            return player;
        }

        if ( playerLiteDto.getId() != null ) {
            player.setId( playerLiteDto.getId() );
        }
        if ( playerLiteDto.getName() != null ) {
            player.setName( playerLiteDto.getName() );
        }
        if ( playerLiteDto.getColor() != null ) {
            player.setColor( playerLiteDto.getColor() );
        }

        return player;
    }

    @Override
    public Ship toEntity1(ShipLiteDto shipLiteDto) {
        if ( shipLiteDto == null ) {
            return null;
        }

        Integer availableMove = null;
        LocalDateTime lastMoveAt = null;
        ShipLevel level = null;
        String id = null;

        availableMove = shipLiteDto.getAvailableMove();
        lastMoveAt = shipLiteDto.getLastMoveAt();
        level = shipLevelLiteDtoToShipLevel( shipLiteDto.getLevel() );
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
    public ShipLiteDto toDto1(Ship ship) {
        if ( ship == null ) {
            return null;
        }

        ShipLiteDto shipLiteDto = new ShipLiteDto();

        shipLiteDto.setId( ship.getId() );
        shipLiteDto.setAvailableMove( ship.getAvailableMove() );
        shipLiteDto.setLastMoveAt( ship.getLastMoveAt() );
        shipLiteDto.setLevel( shipLevelToShipLevelLiteDto( ship.getLevel() ) );

        return shipLiteDto;
    }

    @Override
    public Storage toEntity2(StorageLiteDto storageLiteDto) {
        if ( storageLiteDto == null ) {
            return null;
        }

        Player player = null;
        StorageLevel level = null;

        player = storageLiteDto.getPlayer();
        level = storageLiteDto.getLevel();

        UUID id = null;

        Storage storage = new Storage( id, player, level );

        return storage;
    }

    @Override
    public StorageLiteDto toDto2(Storage storage) {
        if ( storage == null ) {
            return null;
        }

        StorageLevel level = null;
        Player player = null;

        level = storage.getLevel();
        player = storage.getPlayer();

        Integer levelId = null;
        String name = null;
        Map<String, Integer> maxResources = null;

        StorageLiteDto storageLiteDto = new StorageLiteDto( level, player, levelId, name, maxResources );

        return storageLiteDto;
    }

    @Override
    public Ship partialUpdate1(ShipLiteDto shipLiteDto, Ship ship) {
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
            shipLevelLiteDtoToShipLevel1( shipLiteDto.getLevel(), ship.getLevel() );
        }

        return ship;
    }

    @Override
    public Storage partialUpdate1(StorageLiteDto storageLiteDtp, Storage storage) {
        if ( storageLiteDtp == null ) {
            return storage;
        }

        if ( storageLiteDtp.getPlayer() != null ) {
            storage.setPlayer( storageLiteDtp.getPlayer() );
        }
        if ( storageLiteDtp.getLevel() != null ) {
            storage.setLevel( storageLiteDtp.getLevel() );
        }

        return storage;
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
}

package fr.mma.df.codinggame.api.feature.player;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto;
import fr.mma.df.codinggame.api.feature.error.Error;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.island.IslandMapperLite;
import fr.mma.df.codinggame.api.feature.offre.Offre;
import fr.mma.df.codinggame.api.feature.offre.OffreLiteDto;
import fr.mma.df.codinggame.api.feature.resource.Resource;
import fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto;
import fr.mma.df.codinggame.api.feature.resource.ResourceMapperLite;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import fr.mma.df.codinggame.api.feature.storage.Storage;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:26+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PlayerMapperImpl extends PlayerMapper {

    @Autowired
    private PlayerMapperLite playerMapperLite;
    @Autowired
    private ResourceMapperLite resourceMapperLite;
    @Autowired
    private IslandMapperLite islandMapperLite;

    @Override
    public PlayerDto toDto(Player entity) {
        if ( entity == null ) {
            return null;
        }

        PlayerDto playerDto = new PlayerDto();

        playerDto.setId( entity.getId() );
        playerDto.setSignUpCode( entity.getSignUpCode() );
        playerDto.setName( entity.getName() );
        playerDto.setColor( entity.getColor() );
        playerDto.setDiscordKey( entity.getDiscordKey() );
        playerDto.setQuotient( entity.getQuotient() );
        playerDto.setMoney( entity.getMoney() );
        playerDto.setFriends( playerListToPlayerLiteDtoList( entity.getFriends() ) );
        playerDto.setShip( playerMapperLite.toDto1( entity.getShip() ) );
        playerDto.setStorage( playerMapperLite.toDto2( entity.getStorage() ) );
        playerDto.setOffers( offreListToOffreLiteDtoList( entity.getOffers() ) );
        playerDto.setResources( resourceListToResourceLiteDtoList( entity.getResources() ) );
        playerDto.setHome( islandMapperLite.toDto( entity.getHome() ) );
        playerDto.setDiscoveredIslands( discoveredIslandsListToDiscoveredIslandsDtoList( entity.getDiscoveredIslands() ) );

        return playerDto;
    }

    @Override
    public Player toEntity(PlayerDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        String signUpCode = null;
        String name = null;
        String color = null;
        String discordKey = null;
        int quotient = 0;
        float money = 0.0f;
        List<Player> friends = null;
        Ship ship = null;
        Storage storage = null;
        List<Offre> offers = null;
        List<Resource> resources = null;
        Island home = null;
        List<DiscoveredIslands> discoveredIslands = null;

        id = dto.getId();
        signUpCode = dto.getSignUpCode();
        name = dto.getName();
        color = dto.getColor();
        discordKey = dto.getDiscordKey();
        if ( dto.getQuotient() != null ) {
            quotient = dto.getQuotient();
        }
        if ( dto.getMoney() != null ) {
            money = dto.getMoney();
        }
        friends = playerLiteDtoListToPlayerList( dto.getFriends() );
        ship = playerMapperLite.toEntity1( dto.getShip() );
        storage = playerMapperLite.toEntity2( dto.getStorage() );
        offers = offreLiteDtoListToOffreList( dto.getOffers() );
        resources = resourceLiteDtoListToResourceList( dto.getResources() );
        home = islandMapperLite.toEntity( dto.getHome() );
        discoveredIslands = discoveredIslandsDtoListToDiscoveredIslandsList( dto.getDiscoveredIslands() );

        String token = null;
        ResourceTypeEnum mainResource = null;
        List<Error> errors = null;

        Player player = new Player( id, signUpCode, name, color, discordKey, quotient, money, token, mainResource, friends, ship, storage, offers, resources, home, discoveredIslands, errors );

        linkOffers( player );
        linkResources( player );

        return player;
    }

    @Override
    public List<PlayerDto> toDto(List<? extends Player> entities) {
        if ( entities == null ) {
            return null;
        }

        List<PlayerDto> list = new ArrayList<PlayerDto>( entities.size() );
        for ( Player player : entities ) {
            list.add( toDto( player ) );
        }

        return list;
    }

    @Override
    public List<Player> toEntity(List<? extends PlayerDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Player> list = new ArrayList<Player>( dtos.size() );
        for ( PlayerDto playerDto : dtos ) {
            list.add( toEntity( playerDto ) );
        }

        return list;
    }

    @Override
    public Player partialUpdate(PlayerDto dto, Player entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getSignUpCode() != null ) {
            entity.setSignUpCode( dto.getSignUpCode() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getColor() != null ) {
            entity.setColor( dto.getColor() );
        }
        if ( dto.getDiscordKey() != null ) {
            entity.setDiscordKey( dto.getDiscordKey() );
        }
        if ( dto.getQuotient() != null ) {
            entity.setQuotient( dto.getQuotient() );
        }
        if ( dto.getMoney() != null ) {
            entity.setMoney( dto.getMoney() );
        }
        if ( entity.getFriends() != null ) {
            List<Player> list = playerLiteDtoListToPlayerList( dto.getFriends() );
            if ( list != null ) {
                entity.getFriends().clear();
                entity.getFriends().addAll( list );
            }
        }
        else {
            List<Player> list = playerLiteDtoListToPlayerList( dto.getFriends() );
            if ( list != null ) {
                entity.setFriends( list );
            }
        }
        if ( dto.getShip() != null ) {
            if ( entity.getShip() == null ) {
                entity.setShip( new Ship() );
            }
            playerMapperLite.partialUpdate1( dto.getShip(), entity.getShip() );
        }
        if ( dto.getStorage() != null ) {
            if ( entity.getStorage() == null ) {
                entity.setStorage( new Storage() );
            }
            playerMapperLite.partialUpdate1( dto.getStorage(), entity.getStorage() );
        }
        if ( entity.getOffers() != null ) {
            List<Offre> list1 = offreLiteDtoListToOffreList( dto.getOffers() );
            if ( list1 != null ) {
                entity.getOffers().clear();
                entity.getOffers().addAll( list1 );
            }
        }
        else {
            List<Offre> list1 = offreLiteDtoListToOffreList( dto.getOffers() );
            if ( list1 != null ) {
                entity.setOffers( list1 );
            }
        }
        if ( entity.getResources() != null ) {
            List<Resource> list2 = resourceLiteDtoListToResourceList( dto.getResources() );
            if ( list2 != null ) {
                entity.getResources().clear();
                entity.getResources().addAll( list2 );
            }
        }
        else {
            List<Resource> list2 = resourceLiteDtoListToResourceList( dto.getResources() );
            if ( list2 != null ) {
                entity.setResources( list2 );
            }
        }
        if ( dto.getHome() != null ) {
            if ( entity.getHome() == null ) {
                entity.setHome( new Island() );
            }
            islandMapperLite.partialUpdate( dto.getHome(), entity.getHome() );
        }
        if ( entity.getDiscoveredIslands() != null ) {
            entity.getDiscoveredIslands().clear();
            List<DiscoveredIslands> list3 = discoveredIslandsDtoListToDiscoveredIslandsList( dto.getDiscoveredIslands() );
            if ( list3 != null ) {
                entity.getDiscoveredIslands().addAll( list3 );
            }
        }

        linkOffers( entity );
        linkResources( entity );

        return entity;
    }

    protected List<PlayerLiteDto> playerListToPlayerLiteDtoList(List<Player> list) {
        if ( list == null ) {
            return null;
        }

        List<PlayerLiteDto> list1 = new ArrayList<PlayerLiteDto>( list.size() );
        for ( Player player : list ) {
            list1.add( playerMapperLite.toDto( player ) );
        }

        return list1;
    }

    protected OffreLiteDto offreToOffreLiteDto(Offre offre) {
        if ( offre == null ) {
            return null;
        }

        OffreLiteDto offreLiteDto = new OffreLiteDto();

        offreLiteDto.setId( offre.getId() );

        return offreLiteDto;
    }

    protected List<OffreLiteDto> offreListToOffreLiteDtoList(List<Offre> list) {
        if ( list == null ) {
            return null;
        }

        List<OffreLiteDto> list1 = new ArrayList<OffreLiteDto>( list.size() );
        for ( Offre offre : list ) {
            list1.add( offreToOffreLiteDto( offre ) );
        }

        return list1;
    }

    protected List<ResourceLiteDto> resourceListToResourceLiteDtoList(List<Resource> list) {
        if ( list == null ) {
            return null;
        }

        List<ResourceLiteDto> list1 = new ArrayList<ResourceLiteDto>( list.size() );
        for ( Resource resource : list ) {
            list1.add( resourceMapperLite.toDto( resource ) );
        }

        return list1;
    }

    protected DiscoveredIslandsDto discoveredIslandsToDiscoveredIslandsDto(DiscoveredIslands discoveredIslands) {
        if ( discoveredIslands == null ) {
            return null;
        }

        DiscoveredIslandsDto discoveredIslandsDto = new DiscoveredIslandsDto();

        discoveredIslandsDto.setId( discoveredIslands.getId() );
        discoveredIslandsDto.setPlayer( playerMapperLite.toDto( discoveredIslands.getPlayer() ) );
        discoveredIslandsDto.setIsland( islandMapperLite.toDto( discoveredIslands.getIsland() ) );
        discoveredIslandsDto.setIslandState( discoveredIslands.getIslandState() );

        return discoveredIslandsDto;
    }

    protected List<DiscoveredIslandsDto> discoveredIslandsListToDiscoveredIslandsDtoList(List<DiscoveredIslands> list) {
        if ( list == null ) {
            return null;
        }

        List<DiscoveredIslandsDto> list1 = new ArrayList<DiscoveredIslandsDto>( list.size() );
        for ( DiscoveredIslands discoveredIslands : list ) {
            list1.add( discoveredIslandsToDiscoveredIslandsDto( discoveredIslands ) );
        }

        return list1;
    }

    protected List<Player> playerLiteDtoListToPlayerList(List<PlayerLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Player> list1 = new ArrayList<Player>( list.size() );
        for ( PlayerLiteDto playerLiteDto : list ) {
            list1.add( playerMapperLite.toEntity( playerLiteDto ) );
        }

        return list1;
    }

    protected Offre offreLiteDtoToOffre(OffreLiteDto offreLiteDto) {
        if ( offreLiteDto == null ) {
            return null;
        }

        String id = null;

        id = offreLiteDto.getId();

        int quantityIn = 0;
        float pricePerResource = 0.0f;
        Player owner = null;
        ResourceTypeEnum resourceType = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        Offre offre = new Offre( id, quantityIn, pricePerResource, owner, resourceType, createdAt, updatedAt );

        return offre;
    }

    protected List<Offre> offreLiteDtoListToOffreList(List<OffreLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Offre> list1 = new ArrayList<Offre>( list.size() );
        for ( OffreLiteDto offreLiteDto : list ) {
            list1.add( offreLiteDtoToOffre( offreLiteDto ) );
        }

        return list1;
    }

    protected List<Resource> resourceLiteDtoListToResourceList(List<ResourceLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Resource> list1 = new ArrayList<Resource>( list.size() );
        for ( ResourceLiteDto resourceLiteDto : list ) {
            list1.add( resourceMapperLite.toEntity( resourceLiteDto ) );
        }

        return list1;
    }

    protected DiscoveredIslands discoveredIslandsDtoToDiscoveredIslands(DiscoveredIslandsDto discoveredIslandsDto) {
        if ( discoveredIslandsDto == null ) {
            return null;
        }

        DiscoveredIslands discoveredIslands = new DiscoveredIslands();

        discoveredIslands.setId( discoveredIslandsDto.getId() );
        discoveredIslands.setPlayer( playerMapperLite.toEntity( discoveredIslandsDto.getPlayer() ) );
        discoveredIslands.setIsland( islandMapperLite.toEntity( discoveredIslandsDto.getIsland() ) );
        discoveredIslands.setIslandState( discoveredIslandsDto.getIslandState() );

        return discoveredIslands;
    }

    protected List<DiscoveredIslands> discoveredIslandsDtoListToDiscoveredIslandsList(List<DiscoveredIslandsDto> list) {
        if ( list == null ) {
            return null;
        }

        List<DiscoveredIslands> list1 = new ArrayList<DiscoveredIslands>( list.size() );
        for ( DiscoveredIslandsDto discoveredIslandsDto : list ) {
            list1.add( discoveredIslandsDtoToDiscoveredIslands( discoveredIslandsDto ) );
        }

        return list1;
    }
}

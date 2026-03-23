package fr.mma.df.codinggame.api.feature.offre;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.error.Error;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerLiteDto;
import fr.mma.df.codinggame.api.feature.resource.Resource;
import fr.mma.df.codinggame.api.feature.ship.Ship;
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
public class OffreMapperImpl extends OffreMapper {

    @Override
    public OffreDto toDto(Offre entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        PlayerLiteDto owner = null;
        ResourceTypeEnum resourceType = null;
        int quantityIn = 0;
        float pricePerResource = 0.0f;

        id = entity.getId();
        owner = playerToPlayerLiteDto( entity.getOwner() );
        resourceType = entity.getResourceType();
        quantityIn = entity.getQuantityIn();
        pricePerResource = entity.getPricePerResource();

        OffreDto offreDto = new OffreDto( id, owner, resourceType, quantityIn, pricePerResource );

        return offreDto;
    }

    @Override
    public Offre toEntity(OffreDto dto) {
        if ( dto == null ) {
            return null;
        }

        int quantityIn = 0;
        float pricePerResource = 0.0f;
        Player owner = null;
        ResourceTypeEnum resourceType = null;
        String id = null;

        quantityIn = dto.getQuantityIn();
        pricePerResource = dto.getPricePerResource();
        owner = playerLiteDtoToPlayer( dto.getOwner() );
        resourceType = dto.getResourceType();
        id = dto.getId();

        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        Offre offre = new Offre( id, quantityIn, pricePerResource, owner, resourceType, createdAt, updatedAt );

        return offre;
    }

    @Override
    public List<OffreDto> toDto(List<? extends Offre> entities) {
        if ( entities == null ) {
            return null;
        }

        List<OffreDto> list = new ArrayList<OffreDto>( entities.size() );
        for ( Offre offre : entities ) {
            list.add( toDto( offre ) );
        }

        return list;
    }

    @Override
    public List<Offre> toEntity(List<? extends OffreDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Offre> list = new ArrayList<Offre>( dtos.size() );
        for ( OffreDto offreDto : dtos ) {
            list.add( toEntity( offreDto ) );
        }

        return list;
    }

    @Override
    public Offre partialUpdate(OffreDto dto, Offre entity) {
        if ( dto == null ) {
            return entity;
        }

        entity.setQuantityIn( dto.getQuantityIn() );
        entity.setPricePerResource( dto.getPricePerResource() );
        if ( dto.getOwner() != null ) {
            if ( entity.getOwner() == null ) {
                entity.setOwner( new Player() );
            }
            playerLiteDtoToPlayer1( dto.getOwner(), entity.getOwner() );
        }
        if ( dto.getResourceType() != null ) {
            entity.setResourceType( dto.getResourceType() );
        }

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

    protected void playerLiteDtoToPlayer1(PlayerLiteDto playerLiteDto, Player mappingTarget) {
        if ( playerLiteDto == null ) {
            return;
        }

        mappingTarget.setId( playerLiteDto.getId() );
        mappingTarget.setName( playerLiteDto.getName() );
        mappingTarget.setColor( playerLiteDto.getColor() );
    }
}

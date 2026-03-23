package fr.mma.df.codinggame.api.feature.tax;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.core.enums.TaxStateEnum;
import fr.mma.df.codinggame.api.core.enums.TaxTypeEnum;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.error.Error;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.offre.Offre;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerLiteDto;
import fr.mma.df.codinggame.api.feature.resource.Resource;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import fr.mma.df.codinggame.api.feature.storage.Storage;
import java.time.Instant;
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
public class TaxMapperImpl extends TaxMapper {

    @Override
    public TaxDto toDto(Tax entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        TaxTypeEnum type = null;
        TaxStateEnum state = null;
        int amount = 0;
        PlayerLiteDto player = null;

        id = entity.getId();
        type = entity.getType();
        state = entity.getState();
        amount = entity.getAmount();
        player = playerToPlayerLiteDto( entity.getPlayer() );

        Integer remainingTime = null;

        TaxDto taxDto = new TaxDto( id, type, state, amount, remainingTime, player );

        return taxDto;
    }

    @Override
    public Tax toEntity(TaxDto dto) {
        if ( dto == null ) {
            return null;
        }

        TaxTypeEnum type = null;
        TaxStateEnum state = null;
        int amount = 0;
        Player player = null;
        String id = null;

        type = dto.getType();
        state = dto.getState();
        amount = dto.getAmount();
        player = playerLiteDtoToPlayer( dto.getPlayer() );
        id = dto.getId();

        Instant createdAt = null;
        Integer duration = null;

        Tax tax = new Tax( id, type, state, amount, createdAt, duration, player );

        return tax;
    }

    @Override
    public List<TaxDto> toDto(List<? extends Tax> entities) {
        if ( entities == null ) {
            return null;
        }

        List<TaxDto> list = new ArrayList<TaxDto>( entities.size() );
        for ( Tax tax : entities ) {
            list.add( toDto( tax ) );
        }

        return list;
    }

    @Override
    public List<Tax> toEntity(List<? extends TaxDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Tax> list = new ArrayList<Tax>( dtos.size() );
        for ( TaxDto taxDto : dtos ) {
            list.add( toEntity( taxDto ) );
        }

        return list;
    }

    @Override
    public Tax partialUpdate(TaxDto dto, Tax entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getType() != null ) {
            entity.setType( dto.getType() );
        }
        if ( dto.getState() != null ) {
            entity.setState( dto.getState() );
        }
        entity.setAmount( dto.getAmount() );
        if ( dto.getPlayer() != null ) {
            if ( entity.getPlayer() == null ) {
                entity.setPlayer( new Player() );
            }
            playerLiteDtoToPlayer1( dto.getPlayer(), entity.getPlayer() );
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

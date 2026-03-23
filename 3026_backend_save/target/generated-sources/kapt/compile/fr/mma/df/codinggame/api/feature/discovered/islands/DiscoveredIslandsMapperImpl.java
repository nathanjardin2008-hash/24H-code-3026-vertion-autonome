package fr.mma.df.codinggame.api.feature.discovered.islands;

import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.island.IslandMapperLite;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerMapperLite;
import java.util.ArrayList;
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
public class DiscoveredIslandsMapperImpl extends DiscoveredIslandsMapper {

    @Autowired
    private PlayerMapperLite playerMapperLite;
    @Autowired
    private IslandMapperLite islandMapperLite;

    @Override
    public DiscoveredIslandsDto toDto(DiscoveredIslands entity) {
        if ( entity == null ) {
            return null;
        }

        DiscoveredIslandsDto discoveredIslandsDto = new DiscoveredIslandsDto();

        discoveredIslandsDto.setId( entity.getId() );
        discoveredIslandsDto.setPlayer( playerMapperLite.toDto( entity.getPlayer() ) );
        discoveredIslandsDto.setIsland( islandMapperLite.toDto( entity.getIsland() ) );
        discoveredIslandsDto.setIslandState( entity.getIslandState() );

        return discoveredIslandsDto;
    }

    @Override
    public DiscoveredIslands toEntity(DiscoveredIslandsDto dto) {
        if ( dto == null ) {
            return null;
        }

        DiscoveredIslands discoveredIslands = new DiscoveredIslands();

        discoveredIslands.setId( dto.getId() );
        discoveredIslands.setPlayer( playerMapperLite.toEntity( dto.getPlayer() ) );
        discoveredIslands.setIsland( islandMapperLite.toEntity( dto.getIsland() ) );
        discoveredIslands.setIslandState( dto.getIslandState() );

        return discoveredIslands;
    }

    @Override
    public List<DiscoveredIslandsDto> toDto(List<? extends DiscoveredIslands> entities) {
        if ( entities == null ) {
            return null;
        }

        List<DiscoveredIslandsDto> list = new ArrayList<DiscoveredIslandsDto>( entities.size() );
        for ( DiscoveredIslands discoveredIslands : entities ) {
            list.add( toDto( discoveredIslands ) );
        }

        return list;
    }

    @Override
    public List<DiscoveredIslands> toEntity(List<? extends DiscoveredIslandsDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<DiscoveredIslands> list = new ArrayList<DiscoveredIslands>( dtos.size() );
        for ( DiscoveredIslandsDto discoveredIslandsDto : dtos ) {
            list.add( toEntity( discoveredIslandsDto ) );
        }

        return list;
    }

    @Override
    public DiscoveredIslands partialUpdate(DiscoveredIslandsDto dto, DiscoveredIslands entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getPlayer() != null ) {
            if ( entity.getPlayer() == null ) {
                entity.setPlayer( new Player() );
            }
            playerMapperLite.partialUpdate( dto.getPlayer(), entity.getPlayer() );
        }
        if ( dto.getIsland() != null ) {
            if ( entity.getIsland() == null ) {
                entity.setIsland( new Island() );
            }
            islandMapperLite.partialUpdate( dto.getIsland(), entity.getIsland() );
        }
        if ( dto.getIslandState() != null ) {
            entity.setIslandState( dto.getIslandState() );
        }

        return entity;
    }
}

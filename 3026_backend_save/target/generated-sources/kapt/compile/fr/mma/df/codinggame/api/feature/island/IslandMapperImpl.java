package fr.mma.df.codinggame.api.feature.island;

import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cell.CellLiteDto;
import fr.mma.df.codinggame.api.feature.cell.CellMapperLite;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerLiteDto;
import fr.mma.df.codinggame.api.feature.player.PlayerMapperLite;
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
public class IslandMapperImpl extends IslandMapper {

    @Autowired
    private CellMapperLite cellMapperLite;
    @Autowired
    private PlayerMapperLite playerMapperLite;

    @Override
    public IslandDto toDto(Island entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        PlayerLiteDto player = null;
        List<CellLiteDto> cells = null;
        List<DiscoveredIslandsDto> discoveredPlayers = null;
        String name = null;
        int bonusQuotient = 0;

        id = entity.getId();
        player = playerMapperLite.toDto( entity.getPlayer() );
        cells = cellListToCellLiteDtoList( entity.getCells() );
        discoveredPlayers = discoveredIslandsListToDiscoveredIslandsDtoList( entity.getDiscoveredPlayers() );
        name = entity.getName();
        bonusQuotient = entity.getBonusQuotient();

        IslandDto islandDto = new IslandDto( id, name, bonusQuotient, cells, player, discoveredPlayers );

        return islandDto;
    }

    @Override
    public Island toEntity(IslandDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        String name = null;
        int bonusQuotient = 0;
        Player player = null;
        List<Cell> cells = null;
        List<DiscoveredIslands> discoveredPlayers = null;

        id = dto.getId();
        name = dto.getName();
        bonusQuotient = dto.getBonusQuotient();
        player = playerMapperLite.toEntity( dto.getPlayer() );
        cells = cellLiteDtoListToCellList( dto.getCells() );
        discoveredPlayers = discoveredIslandsDtoListToDiscoveredIslandsList( dto.getDiscoveredPlayers() );

        Integer zone = null;

        Island island = new Island( id, name, bonusQuotient, zone, cells, player, discoveredPlayers );

        linkCells( island );
        linkPlayer( island );

        return island;
    }

    @Override
    public List<IslandDto> toDto(List<? extends Island> entities) {
        if ( entities == null ) {
            return null;
        }

        List<IslandDto> list = new ArrayList<IslandDto>( entities.size() );
        for ( Island island : entities ) {
            list.add( toDto( island ) );
        }

        return list;
    }

    @Override
    public List<Island> toEntity(List<? extends IslandDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Island> list = new ArrayList<Island>( dtos.size() );
        for ( IslandDto islandDto : dtos ) {
            list.add( toEntity( islandDto ) );
        }

        return list;
    }

    @Override
    public Island partialUpdate(IslandDto dto, Island entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        entity.setBonusQuotient( dto.getBonusQuotient() );
        if ( dto.getPlayer() != null ) {
            if ( entity.getPlayer() == null ) {
                entity.setPlayer( new Player() );
            }
            playerMapperLite.partialUpdate( dto.getPlayer(), entity.getPlayer() );
        }
        if ( entity.getCells() != null ) {
            entity.getCells().clear();
            List<Cell> list = cellLiteDtoListToCellList( dto.getCells() );
            if ( list != null ) {
                entity.getCells().addAll( list );
            }
        }
        if ( entity.getDiscoveredPlayers() != null ) {
            entity.getDiscoveredPlayers().clear();
            List<DiscoveredIslands> list1 = discoveredIslandsDtoListToDiscoveredIslandsList( dto.getDiscoveredPlayers() );
            if ( list1 != null ) {
                entity.getDiscoveredPlayers().addAll( list1 );
            }
        }

        linkCells( entity );
        linkPlayer( entity );

        return entity;
    }

    protected List<CellLiteDto> cellListToCellLiteDtoList(List<Cell> list) {
        if ( list == null ) {
            return null;
        }

        List<CellLiteDto> list1 = new ArrayList<CellLiteDto>( list.size() );
        for ( Cell cell : list ) {
            list1.add( cellMapperLite.toLiteDto( cell ) );
        }

        return list1;
    }

    protected IslandLiteDto islandToIslandLiteDto(Island island) {
        if ( island == null ) {
            return null;
        }

        String id = null;
        String name = null;
        int bonusQuotient = 0;

        id = island.getId();
        name = island.getName();
        bonusQuotient = island.getBonusQuotient();

        IslandLiteDto islandLiteDto = new IslandLiteDto( id, name, bonusQuotient );

        return islandLiteDto;
    }

    protected DiscoveredIslandsDto discoveredIslandsToDiscoveredIslandsDto(DiscoveredIslands discoveredIslands) {
        if ( discoveredIslands == null ) {
            return null;
        }

        DiscoveredIslandsDto discoveredIslandsDto = new DiscoveredIslandsDto();

        discoveredIslandsDto.setId( discoveredIslands.getId() );
        discoveredIslandsDto.setPlayer( playerMapperLite.toDto( discoveredIslands.getPlayer() ) );
        discoveredIslandsDto.setIsland( islandToIslandLiteDto( discoveredIslands.getIsland() ) );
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

    protected List<Cell> cellLiteDtoListToCellList(List<CellLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Cell> list1 = new ArrayList<Cell>( list.size() );
        for ( CellLiteDto cellLiteDto : list ) {
            list1.add( cellMapperLite.toEntity( cellLiteDto ) );
        }

        return list1;
    }

    protected Island islandLiteDtoToIsland(IslandLiteDto islandLiteDto) {
        if ( islandLiteDto == null ) {
            return null;
        }

        String id = null;
        String name = null;
        int bonusQuotient = 0;

        id = islandLiteDto.getId();
        name = islandLiteDto.getName();
        bonusQuotient = islandLiteDto.getBonusQuotient();

        Integer zone = null;
        List<Cell> cells = null;
        Player player = null;
        List<DiscoveredIslands> discoveredPlayers = null;

        Island island = new Island( id, name, bonusQuotient, zone, cells, player, discoveredPlayers );

        linkCells( island );
        linkPlayer( island );

        return island;
    }

    protected DiscoveredIslands discoveredIslandsDtoToDiscoveredIslands(DiscoveredIslandsDto discoveredIslandsDto) {
        if ( discoveredIslandsDto == null ) {
            return null;
        }

        DiscoveredIslands discoveredIslands = new DiscoveredIslands();

        discoveredIslands.setId( discoveredIslandsDto.getId() );
        discoveredIslands.setPlayer( playerMapperLite.toEntity( discoveredIslandsDto.getPlayer() ) );
        discoveredIslands.setIsland( islandLiteDtoToIsland( discoveredIslandsDto.getIsland() ) );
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

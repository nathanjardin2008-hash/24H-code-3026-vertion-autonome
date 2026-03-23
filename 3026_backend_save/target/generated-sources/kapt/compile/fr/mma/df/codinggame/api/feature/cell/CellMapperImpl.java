package fr.mma.df.codinggame.api.feature.cell;

import fr.mma.df.codinggame.api.core.enums.CellTypeEnum;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.cellstate.CellStateLiteDto;
import fr.mma.df.codinggame.api.feature.cellstate.CellStateMapperLite;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.island.IslandLiteDto;
import fr.mma.df.codinggame.api.feature.island.IslandMapperLite;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryLiteDto;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistoryMapperLite;
import fr.mma.df.codinggame.api.feature.risk.Risk;
import fr.mma.df.codinggame.api.feature.risk.RiskLiteDto;
import fr.mma.df.codinggame.api.feature.risk.RiskMapperLite;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import fr.mma.df.codinggame.api.feature.ship.ShipLiteDto;
import fr.mma.df.codinggame.api.feature.ship.ShipMapperLite;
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
public class CellMapperImpl extends CellMapper {

    @Autowired
    private ShipMapperLite shipMapperLite;
    @Autowired
    private CellStateMapperLite cellStateMapperLite;
    @Autowired
    private PositionHistoryMapperLite positionHistoryMapperLite;
    @Autowired
    private IslandMapperLite islandMapperLite;
    @Autowired
    private RiskMapperLite riskMapperLite;

    @Override
    public CellDto toDto(Cell entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        int x = 0;
        int y = 0;
        CellTypeEnum type = null;
        int zone = 0;
        List<ShipLiteDto> ships = null;
        List<CellStateLiteDto> visibilityState = null;
        List<PositionHistoryLiteDto> positionHistory = null;
        IslandLiteDto island = null;
        RiskLiteDto risk = null;

        id = entity.getId();
        x = entity.getX();
        y = entity.getY();
        type = entity.getType();
        zone = entity.getZone();
        ships = shipListToShipLiteDtoList( entity.getShips() );
        visibilityState = cellStateListToCellStateLiteDtoList( entity.getVisibilityState() );
        positionHistory = positionHistoryListToPositionHistoryLiteDtoList( entity.getPositionHistory() );
        island = islandMapperLite.toDto( entity.getIsland() );
        risk = riskMapperLite.toDto( entity.getRisk() );

        CellDto cellDto = new CellDto( id, x, y, type, zone, ships, visibilityState, positionHistory, island, risk );

        return cellDto;
    }

    @Override
    public Cell toEntity(CellDto dto) {
        if ( dto == null ) {
            return null;
        }

        int x = 0;
        int y = 0;
        CellTypeEnum type = null;
        int zone = 0;
        List<Ship> ships = null;
        List<CellState> visibilityState = null;
        List<PositionHistory> positionHistory = null;
        Island island = null;
        Risk risk = null;
        String id = null;

        x = dto.getX();
        y = dto.getY();
        type = dto.getType();
        zone = dto.getZone();
        ships = shipLiteDtoListToShipList( dto.getShips() );
        visibilityState = cellStateLiteDtoListToCellStateList( dto.getVisibilityState() );
        positionHistory = positionHistoryLiteDtoListToPositionHistoryList( dto.getPositionHistory() );
        island = islandMapperLite.toEntity( dto.getIsland() );
        risk = riskMapperLite.toEntity( dto.getRisk() );
        id = dto.getId();

        Cell cell = new Cell( id, x, y, type, zone, ships, visibilityState, positionHistory, island, risk );

        linkShip( cell );
        linkVisibilityState( cell );
        linkPositionHistory( cell );
        linkShips( cell );

        return cell;
    }

    @Override
    public List<CellDto> toDto(List<? extends Cell> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CellDto> list = new ArrayList<CellDto>( entities.size() );
        for ( Cell cell : entities ) {
            list.add( toDto( cell ) );
        }

        return list;
    }

    @Override
    public List<Cell> toEntity(List<? extends CellDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Cell> list = new ArrayList<Cell>( dtos.size() );
        for ( CellDto cellDto : dtos ) {
            list.add( toEntity( cellDto ) );
        }

        return list;
    }

    @Override
    public Cell partialUpdate(CellDto dto, Cell entity) {
        if ( dto == null ) {
            return entity;
        }

        entity.setX( dto.getX() );
        entity.setY( dto.getY() );
        if ( dto.getType() != null ) {
            entity.setType( dto.getType() );
        }
        entity.setZone( dto.getZone() );
        if ( entity.getShips() != null ) {
            List<Ship> list = shipLiteDtoListToShipList( dto.getShips() );
            if ( list != null ) {
                entity.getShips().clear();
                entity.getShips().addAll( list );
            }
        }
        else {
            List<Ship> list = shipLiteDtoListToShipList( dto.getShips() );
            if ( list != null ) {
                entity.setShips( list );
            }
        }
        if ( entity.getVisibilityState() != null ) {
            List<CellState> list1 = cellStateLiteDtoListToCellStateList( dto.getVisibilityState() );
            if ( list1 != null ) {
                entity.getVisibilityState().clear();
                entity.getVisibilityState().addAll( list1 );
            }
        }
        else {
            List<CellState> list1 = cellStateLiteDtoListToCellStateList( dto.getVisibilityState() );
            if ( list1 != null ) {
                entity.setVisibilityState( list1 );
            }
        }
        if ( entity.getPositionHistory() != null ) {
            List<PositionHistory> list2 = positionHistoryLiteDtoListToPositionHistoryList( dto.getPositionHistory() );
            if ( list2 != null ) {
                entity.getPositionHistory().clear();
                entity.getPositionHistory().addAll( list2 );
            }
        }
        else {
            List<PositionHistory> list2 = positionHistoryLiteDtoListToPositionHistoryList( dto.getPositionHistory() );
            if ( list2 != null ) {
                entity.setPositionHistory( list2 );
            }
        }
        if ( dto.getIsland() != null ) {
            if ( entity.getIsland() == null ) {
                entity.setIsland( new Island() );
            }
            islandMapperLite.partialUpdate( dto.getIsland(), entity.getIsland() );
        }
        if ( dto.getRisk() != null ) {
            if ( entity.getRisk() == null ) {
                entity.setRisk( new Risk() );
            }
            riskMapperLite.partialUpdate( dto.getRisk(), entity.getRisk() );
        }

        linkShip( entity );
        linkVisibilityState( entity );
        linkPositionHistory( entity );
        linkShips( entity );

        return entity;
    }

    protected List<ShipLiteDto> shipListToShipLiteDtoList(List<Ship> list) {
        if ( list == null ) {
            return null;
        }

        List<ShipLiteDto> list1 = new ArrayList<ShipLiteDto>( list.size() );
        for ( Ship ship : list ) {
            list1.add( shipMapperLite.toLiteDto( ship ) );
        }

        return list1;
    }

    protected List<CellStateLiteDto> cellStateListToCellStateLiteDtoList(List<CellState> list) {
        if ( list == null ) {
            return null;
        }

        List<CellStateLiteDto> list1 = new ArrayList<CellStateLiteDto>( list.size() );
        for ( CellState cellState : list ) {
            list1.add( cellStateMapperLite.toDto( cellState ) );
        }

        return list1;
    }

    protected List<PositionHistoryLiteDto> positionHistoryListToPositionHistoryLiteDtoList(List<PositionHistory> list) {
        if ( list == null ) {
            return null;
        }

        List<PositionHistoryLiteDto> list1 = new ArrayList<PositionHistoryLiteDto>( list.size() );
        for ( PositionHistory positionHistory : list ) {
            list1.add( positionHistoryMapperLite.toDto( positionHistory ) );
        }

        return list1;
    }

    protected List<Ship> shipLiteDtoListToShipList(List<ShipLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<Ship> list1 = new ArrayList<Ship>( list.size() );
        for ( ShipLiteDto shipLiteDto : list ) {
            list1.add( shipMapperLite.toEntity( shipLiteDto ) );
        }

        return list1;
    }

    protected List<CellState> cellStateLiteDtoListToCellStateList(List<CellStateLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<CellState> list1 = new ArrayList<CellState>( list.size() );
        for ( CellStateLiteDto cellStateLiteDto : list ) {
            list1.add( cellStateMapperLite.toEntity( cellStateLiteDto ) );
        }

        return list1;
    }

    protected List<PositionHistory> positionHistoryLiteDtoListToPositionHistoryList(List<PositionHistoryLiteDto> list) {
        if ( list == null ) {
            return null;
        }

        List<PositionHistory> list1 = new ArrayList<PositionHistory>( list.size() );
        for ( PositionHistoryLiteDto positionHistoryLiteDto : list ) {
            list1.add( positionHistoryMapperLite.toEntity( positionHistoryLiteDto ) );
        }

        return list1;
    }
}

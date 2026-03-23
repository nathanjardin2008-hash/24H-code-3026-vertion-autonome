package fr.mma.df.codinggame.api.feature.treasure;

import fr.mma.df.codinggame.api.core.enums.CellTypeEnum;
import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.risk.Risk;
import fr.mma.df.codinggame.api.feature.ship.Ship;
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
public class TreasureMapperImpl extends TreasureMapper {

    @Override
    public Treasure toEntity(TreasureDto dto) {
        if ( dto == null ) {
            return null;
        }

        Cell cell = null;
        boolean claimed = false;
        ResourceTypeEnum resourceType = null;
        int money = 0;
        int quantity = 0;
        String id = null;

        cell = treasureCellDtoToCell( dto.getCell() );
        if ( dto.getClaimed() != null ) {
            claimed = dto.getClaimed();
        }
        resourceType = dto.getResourceType();
        if ( dto.getMoney() != null ) {
            money = dto.getMoney();
        }
        if ( dto.getQuantity() != null ) {
            quantity = dto.getQuantity();
        }
        id = dto.getId();

        Player player = null;

        Treasure treasure = new Treasure( id, cell, claimed, resourceType, money, quantity, player );

        return treasure;
    }

    @Override
    public List<TreasureDto> toDto(List<? extends Treasure> entities) {
        if ( entities == null ) {
            return null;
        }

        List<TreasureDto> list = new ArrayList<TreasureDto>( entities.size() );
        for ( Treasure treasure : entities ) {
            list.add( toDto( treasure ) );
        }

        return list;
    }

    @Override
    public List<Treasure> toEntity(List<? extends TreasureDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Treasure> list = new ArrayList<Treasure>( dtos.size() );
        for ( TreasureDto treasureDto : dtos ) {
            list.add( toEntity( treasureDto ) );
        }

        return list;
    }

    @Override
    public Treasure createRequestToEntity(TreasureCreateRequest request) {
        if ( request == null ) {
            return null;
        }

        ResourceTypeEnum resourceType = null;
        int money = 0;
        int quantity = 0;

        resourceType = request.getResourceType();
        money = request.getMoney();
        quantity = request.getQuantity();

        Cell cell = null;
        String id = null;
        boolean claimed = false;
        Player player = null;

        Treasure treasure = new Treasure( id, cell, claimed, resourceType, money, quantity, player );

        return treasure;
    }

    @Override
    public TreasureDto toDto(Treasure treasure) {
        if ( treasure == null ) {
            return null;
        }

        String id = null;
        Boolean claimed = null;
        ResourceTypeEnum resourceType = null;
        Integer quantity = null;
        Integer money = null;

        id = treasure.getId();
        claimed = treasure.getClaimed();
        resourceType = treasure.getResourceType();
        quantity = treasure.getQuantity();
        money = treasure.getMoney();

        TreasureCellDto cell = cellToDto(treasure.getCell());

        TreasureDto treasureDto = new TreasureDto( id, cell, claimed, resourceType, quantity, money );

        return treasureDto;
    }

    @Override
    public Treasure partialUpdate(TreasureDto dto, Treasure entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getClaimed() != null ) {
            entity.setClaimed( dto.getClaimed() );
        }
        if ( dto.getResourceType() != null ) {
            entity.setResourceType( dto.getResourceType() );
        }
        if ( dto.getMoney() != null ) {
            entity.setMoney( dto.getMoney() );
        }
        if ( dto.getQuantity() != null ) {
            entity.setQuantity( dto.getQuantity() );
        }

        return entity;
    }

    protected Cell treasureCellDtoToCell(TreasureCellDto treasureCellDto) {
        if ( treasureCellDto == null ) {
            return null;
        }

        int x = 0;
        int y = 0;
        int zone = 0;
        String id = null;

        if ( treasureCellDto.getX() != null ) {
            x = treasureCellDto.getX();
        }
        if ( treasureCellDto.getY() != null ) {
            y = treasureCellDto.getY();
        }
        if ( treasureCellDto.getZone() != null ) {
            zone = treasureCellDto.getZone();
        }
        id = treasureCellDto.getId();

        CellTypeEnum type = null;
        List<Ship> ships = null;
        List<CellState> visibilityState = null;
        List<PositionHistory> positionHistory = null;
        Island island = null;
        Risk risk = null;

        Cell cell = new Cell( id, x, y, type, zone, ships, visibilityState, positionHistory, island, risk );

        return cell;
    }
}

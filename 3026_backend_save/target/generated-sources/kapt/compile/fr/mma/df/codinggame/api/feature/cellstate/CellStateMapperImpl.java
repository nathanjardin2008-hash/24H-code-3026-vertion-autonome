package fr.mma.df.codinggame.api.feature.cellstate;

import fr.mma.df.codinggame.api.core.enums.CellStateEnum;
import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cell.CellMapperLite;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import fr.mma.df.codinggame.api.feature.ship.ShipMapperLite;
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
public class CellStateMapperImpl extends CellStateMapper {

    @Autowired
    private CellMapperLite cellMapperLite;
    @Autowired
    private ShipMapperLite shipMapperLite;

    @Override
    public CellStateDto toDto(CellState entity) {
        if ( entity == null ) {
            return null;
        }

        CellStateDto cellStateDto = new CellStateDto();

        cellStateDto.setId( entity.getId() );
        cellStateDto.setCell( cellMapperLite.toLiteDto( entity.getCell() ) );
        cellStateDto.setShip( shipMapperLite.toLiteDto( entity.getShip() ) );
        cellStateDto.setStateEnum( entity.getStateEnum() );

        return cellStateDto;
    }

    @Override
    public CellState toEntity(CellStateDto dto) {
        if ( dto == null ) {
            return null;
        }

        Cell cell = null;
        Ship ship = null;
        CellStateEnum stateEnum = null;
        String id = null;

        cell = cellMapperLite.toEntity( dto.getCell() );
        ship = shipMapperLite.toEntity( dto.getShip() );
        stateEnum = dto.getStateEnum();
        id = dto.getId();

        CellState cellState = new CellState( id, cell, ship, stateEnum );

        return cellState;
    }

    @Override
    public List<CellStateDto> toDto(List<? extends CellState> entities) {
        if ( entities == null ) {
            return null;
        }

        List<CellStateDto> list = new ArrayList<CellStateDto>( entities.size() );
        for ( CellState cellState : entities ) {
            list.add( toDto( cellState ) );
        }

        return list;
    }

    @Override
    public List<CellState> toEntity(List<? extends CellStateDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<CellState> list = new ArrayList<CellState>( dtos.size() );
        for ( CellStateDto cellStateDto : dtos ) {
            list.add( toEntity( cellStateDto ) );
        }

        return list;
    }

    @Override
    public CellState partialUpdate(CellStateDto dto, CellState entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getCell() != null ) {
            if ( entity.getCell() == null ) {
                entity.setCell( new Cell() );
            }
            cellMapperLite.partialUpdate( dto.getCell(), entity.getCell() );
        }
        if ( dto.getShip() != null ) {
            if ( entity.getShip() == null ) {
                entity.setShip( new Ship() );
            }
            shipMapperLite.partialUpdate( dto.getShip(), entity.getShip() );
        }
        if ( dto.getStateEnum() != null ) {
            entity.setStateEnum( dto.getStateEnum() );
        }

        return entity;
    }
}

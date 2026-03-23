package fr.mma.df.codinggame.api.feature.cellstate;

import fr.mma.df.codinggame.api.core.enums.CellStateEnum;
import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class CellStateMapperLiteImpl extends CellStateMapperLite {

    @Override
    public CellState toEntity(CellStateLiteDto cellStateLiteDto) {
        if ( cellStateLiteDto == null ) {
            return null;
        }

        CellStateEnum stateEnum = null;
        String id = null;

        stateEnum = cellStateLiteDto.getStateEnum();
        id = cellStateLiteDto.getId();

        Cell cell = null;
        Ship ship = null;

        CellState cellState = new CellState( id, cell, ship, stateEnum );

        return cellState;
    }

    @Override
    public CellStateLiteDto toDto(CellState cellState) {
        if ( cellState == null ) {
            return null;
        }

        String id = null;
        CellStateEnum stateEnum = null;

        id = cellState.getId();
        stateEnum = cellState.getStateEnum();

        CellStateLiteDto cellStateLiteDto = new CellStateLiteDto( id, stateEnum );

        return cellStateLiteDto;
    }

    @Override
    public CellState partialUpdate(CellStateLiteDto cellStateLiteDto, CellState cellState) {
        if ( cellStateLiteDto == null ) {
            return cellState;
        }

        if ( cellStateLiteDto.getStateEnum() != null ) {
            cellState.setStateEnum( cellStateLiteDto.getStateEnum() );
        }

        return cellState;
    }
}

package fr.mma.df.codinggame.api.feature.cell;

import fr.mma.df.codinggame.api.core.enums.CellTypeEnum;
import fr.mma.df.codinggame.api.feature.cellstate.CellState;
import fr.mma.df.codinggame.api.feature.island.Island;
import fr.mma.df.codinggame.api.feature.positionhistory.PositionHistory;
import fr.mma.df.codinggame.api.feature.risk.Risk;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class CellMapperLiteImpl extends CellMapperLite {

    @Override
    public Cell toEntity(CellLiteDto cellLiteDto) {
        if ( cellLiteDto == null ) {
            return null;
        }

        int x = 0;
        int y = 0;
        CellTypeEnum type = null;
        int zone = 0;
        String id = null;

        x = cellLiteDto.getX();
        y = cellLiteDto.getY();
        type = cellLiteDto.getType();
        zone = cellLiteDto.getZone();
        id = cellLiteDto.getId();

        List<Ship> ships = null;
        List<CellState> visibilityState = null;
        List<PositionHistory> positionHistory = null;
        Island island = null;
        Risk risk = null;

        Cell cell = new Cell( id, x, y, type, zone, ships, visibilityState, positionHistory, island, risk );

        return cell;
    }

    @Override
    public CellLiteDto toLiteDto(Cell cell) {
        if ( cell == null ) {
            return null;
        }

        CellTypeEnum type = null;
        String id = null;
        int x = 0;
        int y = 0;
        int zone = 0;

        type = cell.getType();
        id = cell.getId();
        x = cell.getX();
        y = cell.getY();
        zone = cell.getZone();

        CellLiteDto cellLiteDto = new CellLiteDto( id, x, y, type, zone );

        return cellLiteDto;
    }

    @Override
    public CellLiteDto dtoTOLiteDto(CellDto cellDto) {
        if ( cellDto == null ) {
            return null;
        }

        CellTypeEnum type = null;
        String id = null;
        int x = 0;
        int y = 0;
        int zone = 0;

        type = cellDto.getType();
        id = cellDto.getId();
        x = cellDto.getX();
        y = cellDto.getY();
        zone = cellDto.getZone();

        CellLiteDto cellLiteDto = new CellLiteDto( id, x, y, type, zone );

        return cellLiteDto;
    }

    @Override
    public Cell partialUpdate(CellLiteDto cellLiteDto, Cell cell) {
        if ( cellLiteDto == null ) {
            return cell;
        }

        cell.setX( cellLiteDto.getX() );
        cell.setY( cellLiteDto.getY() );
        if ( cellLiteDto.getType() != null ) {
            cell.setType( cellLiteDto.getType() );
        }
        cell.setZone( cellLiteDto.getZone() );

        return cell;
    }
}

package fr.mma.df.codinggame.api.feature.positionhistory;

import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:26+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PositionHistoryMapperLiteImpl extends PositionHistoryMapperLite {

    @Override
    public PositionHistory toEntity(PositionHistoryLiteDto positionHistoryLiteDto) {
        if ( positionHistoryLiteDto == null ) {
            return null;
        }

        LocalDateTime createdAt = null;
        String id = null;

        createdAt = positionHistoryLiteDto.getCreatedAt();
        id = positionHistoryLiteDto.getId();

        Cell cell = null;
        Ship ship = null;

        PositionHistory positionHistory = new PositionHistory( id, cell, ship, createdAt );

        return positionHistory;
    }

    @Override
    public PositionHistoryLiteDto toDto(PositionHistory positionHistory) {
        if ( positionHistory == null ) {
            return null;
        }

        PositionHistoryLiteDto positionHistoryLiteDto = new PositionHistoryLiteDto();

        return positionHistoryLiteDto;
    }

    @Override
    public PositionHistory partialUpdate(PositionHistoryLiteDto positionHistoryLiteDto, PositionHistory positionHistory) {
        if ( positionHistoryLiteDto == null ) {
            return positionHistory;
        }

        if ( positionHistoryLiteDto.getCreatedAt() != null ) {
            positionHistory.setCreatedAt( positionHistoryLiteDto.getCreatedAt() );
        }

        return positionHistory;
    }
}

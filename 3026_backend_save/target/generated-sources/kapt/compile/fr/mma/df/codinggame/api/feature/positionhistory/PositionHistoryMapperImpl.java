package fr.mma.df.codinggame.api.feature.positionhistory;

import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.cell.CellMapperLite;
import fr.mma.df.codinggame.api.feature.ship.Ship;
import java.time.LocalDateTime;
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
public class PositionHistoryMapperImpl extends PositionHistoryMapper {

    @Autowired
    private CellMapperLite cellMapperLite;

    @Override
    public PositionHistoryDto toDto(PositionHistory entity) {
        if ( entity == null ) {
            return null;
        }

        PositionHistoryDto positionHistoryDto = new PositionHistoryDto();

        positionHistoryDto.setId( entity.getId() );
        positionHistoryDto.setCell( cellMapperLite.toLiteDto( entity.getCell() ) );
        positionHistoryDto.setCreatedAt( entity.getCreatedAt() );

        return positionHistoryDto;
    }

    @Override
    public PositionHistory toEntity(PositionHistoryDto dto) {
        if ( dto == null ) {
            return null;
        }

        Cell cell = null;
        LocalDateTime createdAt = null;
        String id = null;

        cell = cellMapperLite.toEntity( dto.getCell() );
        createdAt = dto.getCreatedAt();
        id = dto.getId();

        Ship ship = null;

        PositionHistory positionHistory = new PositionHistory( id, cell, ship, createdAt );

        return positionHistory;
    }

    @Override
    public List<PositionHistoryDto> toDto(List<? extends PositionHistory> entities) {
        if ( entities == null ) {
            return null;
        }

        List<PositionHistoryDto> list = new ArrayList<PositionHistoryDto>( entities.size() );
        for ( PositionHistory positionHistory : entities ) {
            list.add( toDto( positionHistory ) );
        }

        return list;
    }

    @Override
    public List<PositionHistory> toEntity(List<? extends PositionHistoryDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<PositionHistory> list = new ArrayList<PositionHistory>( dtos.size() );
        for ( PositionHistoryDto positionHistoryDto : dtos ) {
            list.add( toEntity( positionHistoryDto ) );
        }

        return list;
    }

    @Override
    public PositionHistory partialUpdate(PositionHistoryDto dto, PositionHistory entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getCell() != null ) {
            if ( entity.getCell() == null ) {
                entity.setCell( new Cell() );
            }
            cellMapperLite.partialUpdate( dto.getCell(), entity.getCell() );
        }
        if ( dto.getCreatedAt() != null ) {
            entity.setCreatedAt( dto.getCreatedAt() );
        }

        return entity;
    }
}

package fr.mma.df.codinggame.api.feature.risk;

import fr.mma.df.codinggame.api.feature.shiprisk.ShipRisk;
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
public class RiskMapperLiteImpl extends RiskMapperLite {

    @Override
    public Risk toEntity(RiskLiteDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        int severity = 0;
        RiskTypeEnum type = null;

        id = dto.getId();
        severity = dto.getSeverity();
        type = dto.getType();

        int xOrigin = 0;
        int yOrigin = 0;
        int xRange = 0;
        int yRange = 0;
        List<ShipRisk> ships = null;

        Risk risk = new Risk( id, type, severity, xOrigin, yOrigin, xRange, yRange, ships );

        return risk;
    }

    @Override
    public List<RiskLiteDto> toDto(List<? extends Risk> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RiskLiteDto> list = new ArrayList<RiskLiteDto>( entities.size() );
        for ( Risk risk : entities ) {
            list.add( toDto( risk ) );
        }

        return list;
    }

    @Override
    public List<Risk> toEntity(List<? extends RiskLiteDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Risk> list = new ArrayList<Risk>( dtos.size() );
        for ( RiskLiteDto riskLiteDto : dtos ) {
            list.add( toEntity( riskLiteDto ) );
        }

        return list;
    }

    @Override
    public Risk partialUpdate(RiskLiteDto dto, Risk entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        entity.setSeverity( dto.getSeverity() );

        return entity;
    }

    @Override
    public RiskLiteDto toDto(Risk entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        RiskTypeEnum type = null;
        int severity = 0;

        id = entity.getId();
        type = entity.getType();
        severity = entity.getSeverity();

        RiskLiteDto riskLiteDto = new RiskLiteDto( id, type, severity );

        return riskLiteDto;
    }
}

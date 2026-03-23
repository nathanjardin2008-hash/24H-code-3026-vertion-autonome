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
public class RiskMapperImpl extends RiskMapper {

    @Override
    public RiskDto toDto(Risk entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        int severity = 0;
        RiskTypeEnum type = null;

        id = entity.getId();
        severity = entity.getSeverity();
        type = entity.getType();

        int xOrigin = 0;
        int yOrigin = 0;
        int xRange = 0;
        int yRange = 0;

        RiskDto riskDto = new RiskDto( id, type, severity, xOrigin, yOrigin, xRange, yRange );

        riskDto.setXOrigin( entity.getXOrigin() );
        riskDto.setYOrigin( entity.getYOrigin() );
        riskDto.setXRange( entity.getXRange() );
        riskDto.setYRange( entity.getYRange() );

        return riskDto;
    }

    @Override
    public Risk toEntity(RiskDto dto) {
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

        risk.setXOrigin( dto.getXOrigin() );
        risk.setYOrigin( dto.getYOrigin() );
        risk.setXRange( dto.getXRange() );
        risk.setYRange( dto.getYRange() );

        return risk;
    }

    @Override
    public List<RiskDto> toDto(List<? extends Risk> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RiskDto> list = new ArrayList<RiskDto>( entities.size() );
        for ( Risk risk : entities ) {
            list.add( toDto( risk ) );
        }

        return list;
    }

    @Override
    public List<Risk> toEntity(List<? extends RiskDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Risk> list = new ArrayList<Risk>( dtos.size() );
        for ( RiskDto riskDto : dtos ) {
            list.add( toEntity( riskDto ) );
        }

        return list;
    }

    @Override
    public Risk partialUpdate(RiskDto dto, Risk entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        entity.setSeverity( dto.getSeverity() );
        entity.setXOrigin( dto.getXOrigin() );
        entity.setYOrigin( dto.getYOrigin() );
        entity.setXRange( dto.getXRange() );
        entity.setYRange( dto.getYRange() );

        return entity;
    }
}

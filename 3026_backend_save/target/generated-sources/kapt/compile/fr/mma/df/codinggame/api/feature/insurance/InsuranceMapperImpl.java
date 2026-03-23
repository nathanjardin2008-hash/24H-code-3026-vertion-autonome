package fr.mma.df.codinggame.api.feature.insurance;

import fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum;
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
public class InsuranceMapperImpl extends InsuranceMapper {

    @Override
    public InsuranceDto toDto(Insurance entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        String insuranceName = null;
        RiskTypeEnum coveredRisk = null;
        int coveredLevel = 0;
        int contribution = 0;
        int penaltyPerRisk = 0;

        id = entity.getId();
        insuranceName = entity.getInsuranceName();
        coveredRisk = entity.getCoveredRisk();
        coveredLevel = entity.getCoveredLevel();
        contribution = entity.getContribution();
        penaltyPerRisk = entity.getPenaltyPerRisk();

        InsuranceDto insuranceDto = new InsuranceDto( id, insuranceName, coveredRisk, coveredLevel, contribution, penaltyPerRisk );

        return insuranceDto;
    }

    @Override
    public Insurance toEntity(InsuranceDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        String insuranceName = null;
        RiskTypeEnum coveredRisk = null;
        int coveredLevel = 0;
        int contribution = 0;
        int penaltyPerRisk = 0;

        id = dto.getId();
        insuranceName = dto.getInsuranceName();
        coveredRisk = dto.getCoveredRisk();
        coveredLevel = dto.getCoveredLevel();
        contribution = dto.getContribution();
        penaltyPerRisk = dto.getPenaltyPerRisk();

        Insurance insurance = new Insurance( id, insuranceName, coveredRisk, coveredLevel, contribution, penaltyPerRisk );

        return insurance;
    }

    @Override
    public List<InsuranceDto> toDto(List<? extends Insurance> entities) {
        if ( entities == null ) {
            return null;
        }

        List<InsuranceDto> list = new ArrayList<InsuranceDto>( entities.size() );
        for ( Insurance insurance : entities ) {
            list.add( toDto( insurance ) );
        }

        return list;
    }

    @Override
    public List<Insurance> toEntity(List<? extends InsuranceDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Insurance> list = new ArrayList<Insurance>( dtos.size() );
        for ( InsuranceDto insuranceDto : dtos ) {
            list.add( toEntity( insuranceDto ) );
        }

        return list;
    }

    @Override
    public Insurance partialUpdate(InsuranceDto dto, Insurance entity) {
        if ( dto == null ) {
            return entity;
        }

        return entity;
    }
}

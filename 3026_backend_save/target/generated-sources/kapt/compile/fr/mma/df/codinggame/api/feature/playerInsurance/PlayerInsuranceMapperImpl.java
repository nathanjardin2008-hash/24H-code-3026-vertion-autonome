package fr.mma.df.codinggame.api.feature.playerInsurance;

import fr.mma.df.codinggame.api.feature.insurance.Insurance;
import fr.mma.df.codinggame.api.feature.insurance.InsuranceDto;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.risk.RiskTypeEnum;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class PlayerInsuranceMapperImpl extends PlayerInsuranceMapper {

    @Override
    public PlayerInsuranceDto toDto(PlayerInsurance entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        InsuranceDto insurance = null;
        LocalDateTime subscribedAt = null;

        id = entity.getId();
        insurance = insuranceToInsuranceDto( entity.getInsurance() );
        subscribedAt = entity.getSubscribedAt();

        PlayerInsuranceDto playerInsuranceDto = new PlayerInsuranceDto( id, insurance, subscribedAt );

        return playerInsuranceDto;
    }

    @Override
    public PlayerInsurance toEntity(PlayerInsuranceDto dto) {
        if ( dto == null ) {
            return null;
        }

        String id = null;
        Insurance insurance = null;
        LocalDateTime subscribedAt = null;

        id = dto.getId();
        insurance = insuranceDtoToInsurance( dto.getInsurance() );
        subscribedAt = dto.getSubscribedAt();

        Player player = null;
        int riskCount = 0;

        PlayerInsurance playerInsurance = new PlayerInsurance( id, player, insurance, subscribedAt, riskCount );

        return playerInsurance;
    }

    @Override
    public List<PlayerInsuranceDto> toDto(List<? extends PlayerInsurance> entities) {
        if ( entities == null ) {
            return null;
        }

        List<PlayerInsuranceDto> list = new ArrayList<PlayerInsuranceDto>( entities.size() );
        for ( PlayerInsurance playerInsurance : entities ) {
            list.add( toDto( playerInsurance ) );
        }

        return list;
    }

    @Override
    public List<PlayerInsurance> toEntity(List<? extends PlayerInsuranceDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<PlayerInsurance> list = new ArrayList<PlayerInsurance>( dtos.size() );
        for ( PlayerInsuranceDto playerInsuranceDto : dtos ) {
            list.add( toEntity( playerInsuranceDto ) );
        }

        return list;
    }

    @Override
    public PlayerInsurance partialUpdate(PlayerInsuranceDto dto, PlayerInsurance entity) {
        if ( dto == null ) {
            return entity;
        }

        return entity;
    }

    protected InsuranceDto insuranceToInsuranceDto(Insurance insurance) {
        if ( insurance == null ) {
            return null;
        }

        String id = null;
        String insuranceName = null;
        RiskTypeEnum coveredRisk = null;
        int coveredLevel = 0;
        int contribution = 0;
        int penaltyPerRisk = 0;

        id = insurance.getId();
        insuranceName = insurance.getInsuranceName();
        coveredRisk = insurance.getCoveredRisk();
        coveredLevel = insurance.getCoveredLevel();
        contribution = insurance.getContribution();
        penaltyPerRisk = insurance.getPenaltyPerRisk();

        InsuranceDto insuranceDto = new InsuranceDto( id, insuranceName, coveredRisk, coveredLevel, contribution, penaltyPerRisk );

        return insuranceDto;
    }

    protected Insurance insuranceDtoToInsurance(InsuranceDto insuranceDto) {
        if ( insuranceDto == null ) {
            return null;
        }

        String id = null;
        String insuranceName = null;
        RiskTypeEnum coveredRisk = null;
        int coveredLevel = 0;
        int contribution = 0;
        int penaltyPerRisk = 0;

        id = insuranceDto.getId();
        insuranceName = insuranceDto.getInsuranceName();
        coveredRisk = insuranceDto.getCoveredRisk();
        coveredLevel = insuranceDto.getCoveredLevel();
        contribution = insuranceDto.getContribution();
        penaltyPerRisk = insuranceDto.getPenaltyPerRisk();

        Insurance insurance = new Insurance( id, insuranceName, coveredRisk, coveredLevel, contribution, penaltyPerRisk );

        return insurance;
    }
}

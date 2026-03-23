package fr.mma.df.codinggame.api.feature.purchase;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.player.Player;
import java.time.LocalDateTime;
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
public class PurchaseMapperImpl extends PurchaseMapper {

    @Override
    public PurchaseDto toDto(Purchase entity) {
        if ( entity == null ) {
            return null;
        }

        Integer quantity = null;
        Player buyer = null;
        Player owner = null;

        quantity = entity.getQuantity();
        buyer = entity.getBuyer();
        owner = entity.getOwner();

        String offerId = null;

        PurchaseDto purchaseDto = new PurchaseDto( quantity, offerId, buyer, owner );

        return purchaseDto;
    }

    @Override
    public Purchase toEntity(PurchaseDto dto) {
        if ( dto == null ) {
            return null;
        }

        int quantity = 0;
        Player buyer = null;
        Player owner = null;

        if ( dto.getQuantity() != null ) {
            quantity = dto.getQuantity();
        }
        buyer = dto.getBuyer();
        owner = dto.getOwner();

        String id = null;
        float price = 0.0f;
        ResourceTypeEnum resourceType = null;
        LocalDateTime createdAt = null;

        Purchase purchase = new Purchase( id, quantity, price, buyer, owner, resourceType, createdAt );

        return purchase;
    }

    @Override
    public List<PurchaseDto> toDto(List<? extends Purchase> entities) {
        if ( entities == null ) {
            return null;
        }

        List<PurchaseDto> list = new ArrayList<PurchaseDto>( entities.size() );
        for ( Purchase purchase : entities ) {
            list.add( toDto( purchase ) );
        }

        return list;
    }

    @Override
    public List<Purchase> toEntity(List<? extends PurchaseDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Purchase> list = new ArrayList<Purchase>( dtos.size() );
        for ( PurchaseDto purchaseDto : dtos ) {
            list.add( toEntity( purchaseDto ) );
        }

        return list;
    }

    @Override
    public Purchase partialUpdate(PurchaseDto dto, Purchase entity) {
        if ( dto == null ) {
            return entity;
        }

        return entity;
    }
}

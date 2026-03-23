package fr.mma.df.codinggame.api.feature.resource;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.player.Player;
import fr.mma.df.codinggame.api.feature.player.PlayerMapperLite;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:26+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ResourceMapperImpl extends ResourceMapper {

    @Autowired
    private PlayerMapperLite playerMapperLite;

    @Override
    public ResourceDto toDto(Resource entity) {
        if ( entity == null ) {
            return null;
        }

        ResourceDto resourceDto = new ResourceDto();

        resourceDto.setId( entity.getId() );
        resourceDto.setQuantity( entity.getQuantity() );
        resourceDto.setType( entity.getType() );
        resourceDto.setPlayer( playerMapperLite.toDto( entity.getPlayer() ) );

        return resourceDto;
    }

    @Override
    public Resource toEntity(ResourceDto dto) {
        if ( dto == null ) {
            return null;
        }

        int quantity = 0;
        ResourceTypeEnum type = null;
        Player player = null;
        String id = null;

        if ( dto.getQuantity() != null ) {
            quantity = dto.getQuantity();
        }
        type = dto.getType();
        player = playerMapperLite.toEntity( dto.getPlayer() );
        id = dto.getId();

        int maxQuantity = 0;

        Resource resource = new Resource( id, quantity, maxQuantity, type, player );

        return resource;
    }

    @Override
    public List<ResourceDto> toDto(List<? extends Resource> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ResourceDto> list = new ArrayList<ResourceDto>( entities.size() );
        for ( Resource resource : entities ) {
            list.add( toDto( resource ) );
        }

        return list;
    }

    @Override
    public List<Resource> toEntity(List<? extends ResourceDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Resource> list = new ArrayList<Resource>( dtos.size() );
        for ( ResourceDto resourceDto : dtos ) {
            list.add( toEntity( resourceDto ) );
        }

        return list;
    }

    @Override
    public Resource partialUpdate(ResourceDto dto, Resource entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getQuantity() != null ) {
            entity.setQuantity( dto.getQuantity() );
        }
        if ( dto.getType() != null ) {
            entity.setType( dto.getType() );
        }
        if ( dto.getPlayer() != null ) {
            if ( entity.getPlayer() == null ) {
                entity.setPlayer( new Player() );
            }
            playerMapperLite.partialUpdate( dto.getPlayer(), entity.getPlayer() );
        }

        return entity;
    }
}

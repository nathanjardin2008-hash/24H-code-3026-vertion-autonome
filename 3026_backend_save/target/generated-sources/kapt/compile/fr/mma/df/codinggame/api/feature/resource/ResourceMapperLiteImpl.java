package fr.mma.df.codinggame.api.feature.resource;

import fr.mma.df.codinggame.api.core.enums.ResourceTypeEnum;
import fr.mma.df.codinggame.api.feature.player.Player;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:26+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ResourceMapperLiteImpl extends ResourceMapperLite {

    @Override
    public Resource toEntity(ResourceLiteDto resourceLiteDto) {
        if ( resourceLiteDto == null ) {
            return null;
        }

        int quantity = 0;
        ResourceTypeEnum type = null;
        String id = null;

        quantity = resourceLiteDto.getQuantity();
        type = resourceLiteDto.getType();
        id = resourceLiteDto.getId();

        int maxQuantity = 0;
        Player player = null;

        Resource resource = new Resource( id, quantity, maxQuantity, type, player );

        return resource;
    }

    @Override
    public ResourceLiteDto toDto(Resource resource) {
        if ( resource == null ) {
            return null;
        }

        String id = null;
        int quantity = 0;
        ResourceTypeEnum type = null;

        id = resource.getId();
        quantity = resource.getQuantity();
        type = resource.getType();

        ResourceLiteDto resourceLiteDto = new ResourceLiteDto( id, quantity, type );

        return resourceLiteDto;
    }

    @Override
    public Resource partialUpdate(ResourceLiteDto resourceLiteDto, Resource resource) {
        if ( resourceLiteDto == null ) {
            return resource;
        }

        resource.setQuantity( resourceLiteDto.getQuantity() );
        if ( resourceLiteDto.getType() != null ) {
            resource.setType( resourceLiteDto.getType() );
        }

        return resource;
    }
}

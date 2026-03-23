package fr.mma.df.codinggame.api.feature.whitelist;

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
public class WhitelistMapperImpl extends WhitelistMapper {

    @Override
    public WhitelistDto toDto(Whitelist entity) {
        if ( entity == null ) {
            return null;
        }

        String mail = null;

        mail = entity.getMail();

        WhitelistDto whitelistDto = new WhitelistDto( mail );

        return whitelistDto;
    }

    @Override
    public Whitelist toEntity(WhitelistDto dto) {
        if ( dto == null ) {
            return null;
        }

        String mail = null;

        mail = dto.getMail();

        String id = null;

        Whitelist whitelist = new Whitelist( id, mail );

        return whitelist;
    }

    @Override
    public List<WhitelistDto> toDto(List<? extends Whitelist> entities) {
        if ( entities == null ) {
            return null;
        }

        List<WhitelistDto> list = new ArrayList<WhitelistDto>( entities.size() );
        for ( Whitelist whitelist : entities ) {
            list.add( toDto( whitelist ) );
        }

        return list;
    }

    @Override
    public List<Whitelist> toEntity(List<? extends WhitelistDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Whitelist> list = new ArrayList<Whitelist>( dtos.size() );
        for ( WhitelistDto whitelistDto : dtos ) {
            list.add( toEntity( whitelistDto ) );
        }

        return list;
    }

    @Override
    public Whitelist partialUpdate(WhitelistDto dto, Whitelist entity) {
        if ( dto == null ) {
            return entity;
        }

        return entity;
    }
}

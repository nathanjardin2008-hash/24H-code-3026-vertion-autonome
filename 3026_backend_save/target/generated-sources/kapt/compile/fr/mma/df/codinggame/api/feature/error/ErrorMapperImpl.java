package fr.mma.df.codinggame.api.feature.error;

import fr.mma.df.codinggame.api.core.exception.ExceptionCodeEnum;
import fr.mma.df.codinggame.api.feature.player.Player;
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
public class ErrorMapperImpl extends ErrorMapper {

    @Override
    public ErrorDto toDto(Error entity) {
        if ( entity == null ) {
            return null;
        }

        String id = null;
        ExceptionCodeEnum code = null;

        id = entity.getId();
        if ( entity.getCode() != null ) {
            code = Enum.valueOf( ExceptionCodeEnum.class, entity.getCode() );
        }

        ErrorDto errorDto = new ErrorDto( id, code );

        return errorDto;
    }

    @Override
    public Error toEntity(ErrorDto dto) {
        if ( dto == null ) {
            return null;
        }

        String code = null;
        String id = null;

        if ( dto.getCode() != null ) {
            code = dto.getCode().name();
        }
        id = dto.getId();

        LocalDateTime createdAt = null;
        Player player = null;

        Error error = new Error( id, code, createdAt, player );

        return error;
    }

    @Override
    public List<ErrorDto> toDto(List<? extends Error> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ErrorDto> list = new ArrayList<ErrorDto>( entities.size() );
        for ( Error error : entities ) {
            list.add( toDto( error ) );
        }

        return list;
    }

    @Override
    public List<Error> toEntity(List<? extends ErrorDto> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<Error> list = new ArrayList<Error>( dtos.size() );
        for ( ErrorDto errorDto : dtos ) {
            list.add( toEntity( errorDto ) );
        }

        return list;
    }

    @Override
    public Error partialUpdate(ErrorDto dto, Error entity) {
        if ( dto == null ) {
            return entity;
        }

        if ( dto.getCode() != null ) {
            entity.setCode( dto.getCode().name() );
        }

        return entity;
    }
}

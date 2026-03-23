package fr.mma.df.codinggame.api.feature.island;

import fr.mma.df.codinggame.api.feature.cell.Cell;
import fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslands;
import fr.mma.df.codinggame.api.feature.player.Player;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T12:18:27+0100",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class IslandMapperLiteImpl extends IslandMapperLite {

    @Override
    public Island toEntity(IslandLiteDto islandLiteDto) {
        if ( islandLiteDto == null ) {
            return null;
        }

        String id = null;
        String name = null;
        int bonusQuotient = 0;

        id = islandLiteDto.getId();
        name = islandLiteDto.getName();
        bonusQuotient = islandLiteDto.getBonusQuotient();

        Integer zone = null;
        List<Cell> cells = null;
        Player player = null;
        List<DiscoveredIslands> discoveredPlayers = null;

        Island island = new Island( id, name, bonusQuotient, zone, cells, player, discoveredPlayers );

        return island;
    }

    @Override
    public IslandLiteDto toDto(Island island) {
        if ( island == null ) {
            return null;
        }

        String id = null;
        String name = null;
        int bonusQuotient = 0;

        id = island.getId();
        name = island.getName();
        bonusQuotient = island.getBonusQuotient();

        IslandLiteDto islandLiteDto = new IslandLiteDto( id, name, bonusQuotient );

        return islandLiteDto;
    }

    @Override
    public Island partialUpdate(IslandLiteDto islandLiteDto, Island island) {
        if ( islandLiteDto == null ) {
            return island;
        }

        if ( islandLiteDto.getId() != null ) {
            island.setId( islandLiteDto.getId() );
        }
        if ( islandLiteDto.getName() != null ) {
            island.setName( islandLiteDto.getName() );
        }
        island.setBonusQuotient( islandLiteDto.getBonusQuotient() );

        return island;
    }
}

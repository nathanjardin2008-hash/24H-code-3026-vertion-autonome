package fr.mma.df.codinggame.api.feature.broadcast.listeners;

@org.springframework.stereotype.Component()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lfr/mma/df/codinggame/api/feature/broadcast/listeners/TreasureBroadcastListener;", "", "broadcaster", "Lfr/mma/df/codinggame/api/feature/broadcast/GameBroadcaster;", "(Lfr/mma/df/codinggame/api/feature/broadcast/GameBroadcaster;)V", "onTreasureDiscovered", "", "event", "Lfr/mma/df/codinggame/api/feature/treasure/events/TreasureClaimedEvent;", "3026-backend"})
public class TreasureBroadcastListener {
    @org.jetbrains.annotations.NotNull()
    private final fr.mma.df.codinggame.api.feature.broadcast.GameBroadcaster broadcaster = null;
    
    public TreasureBroadcastListener(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.broadcast.GameBroadcaster broadcaster) {
        super();
    }
    
    @org.springframework.context.event.EventListener()
    public void onTreasureDiscovered(@org.jetbrains.annotations.NotNull()
    fr.mma.df.codinggame.api.feature.treasure.events.TreasureClaimedEvent event) {
    }
}
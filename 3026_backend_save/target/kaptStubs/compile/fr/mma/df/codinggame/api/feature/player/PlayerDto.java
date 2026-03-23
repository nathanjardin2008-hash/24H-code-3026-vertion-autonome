package fr.mma.df.codinggame.api.feature.player;

/**
 * DTO for {@link fr.mma.df.codinggame.api.feature.player.Player}
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00bd\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r\u00a2\u0006\u0002\u0010\u001bJ\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00140\rH\u00c6\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160\rH\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001a0\rH\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u00108J\u0010\u0010S\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010/J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u00c6\u0001\u0010V\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\rH\u00c6\u0001\u00a2\u0006\u0002\u0010WJ\u0013\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u00d6\u0003J\t\u0010\\\u001a\u00020\tH\u00d6\u0001J\u0006\u0010]\u001a\u00020YJ\t\u0010^\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b\'\u0010%R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\r8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010#\"\u0004\b=\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G\u00a8\u0006_"}, d2 = {"Lfr/mma/df/codinggame/api/feature/player/PlayerDto;", "Ljava/io/Serializable;", "id", "", "signUpCode", "name", "color", "discordKey", "quotient", "", "money", "", "friends", "", "Lfr/mma/df/codinggame/api/feature/player/PlayerLiteDto;", "ship", "Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "storage", "Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "offers", "Lfr/mma/df/codinggame/api/feature/offre/OffreLiteDto;", "resources", "Lfr/mma/df/codinggame/api/feature/resource/ResourceLiteDto;", "home", "Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "discoveredIslands", "Lfr/mma/df/codinggame/api/feature/discovered/islands/DiscoveredIslandsDto;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;Ljava/util/List;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;Ljava/util/List;)V", "getColor", "()Ljava/lang/String;", "setColor", "(Ljava/lang/String;)V", "getDiscordKey", "setDiscordKey", "getDiscoveredIslands", "()Ljava/util/List;", "setDiscoveredIslands", "(Ljava/util/List;)V", "getFriends", "setFriends", "getHome", "()Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;", "setHome", "(Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;)V", "getId", "setId", "getMoney", "()Ljava/lang/Float;", "setMoney", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getName", "setName", "getOffers", "setOffers", "getQuotient", "()Ljava/lang/Integer;", "setQuotient", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getResources", "setResources", "getShip", "()Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;", "setShip", "(Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;)V", "getSignUpCode", "setSignUpCode", "getStorage", "()Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;", "setStorage", "(Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Float;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/ship/ShipLiteDto;Lfr/mma/df/codinggame/api/feature/storage/StorageLiteDto;Ljava/util/List;Ljava/util/List;Lfr/mma/df/codinggame/api/feature/island/IslandLiteDto;Ljava/util/List;)Lfr/mma/df/codinggame/api/feature/player/PlayerDto;", "equals", "", "other", "", "hashCode", "isMarketPlaceDiscovered", "toString", "3026-backend"})
public final class PlayerDto implements java.io.Serializable {
    @org.jetbrains.annotations.Nullable()
    private java.lang.String id;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String signUpCode;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String name;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String color;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String discordKey;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Integer quotient;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Float money;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> friends;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storage;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> offers;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> resources;
    @org.jetbrains.annotations.Nullable()
    private fr.mma.df.codinggame.api.feature.island.IslandLiteDto home;
    @jakarta.validation.constraints.NotNull()
    @org.jetbrains.annotations.NotNull()
    private java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> discoveredIslands;
    
    public PlayerDto(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.String signUpCode, @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String color, @org.jetbrains.annotations.Nullable()
    java.lang.String discordKey, @org.jetbrains.annotations.Nullable()
    java.lang.Integer quotient, @org.jetbrains.annotations.Nullable()
    java.lang.Float money, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> friends, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storage, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> offers, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> resources, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto home, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> discoveredIslands) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getId() {
        return null;
    }
    
    public final void setId(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSignUpCode() {
        return null;
    }
    
    public final void setSignUpCode(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getName() {
        return null;
    }
    
    public final void setName(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getColor() {
        return null;
    }
    
    public final void setColor(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getDiscordKey() {
        return null;
    }
    
    public final void setDiscordKey(@org.jetbrains.annotations.Nullable()
    java.lang.String p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getQuotient() {
        return null;
    }
    
    public final void setQuotient(@org.jetbrains.annotations.Nullable()
    java.lang.Integer p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getMoney() {
        return null;
    }
    
    public final void setMoney(@org.jetbrains.annotations.Nullable()
    java.lang.Float p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> getFriends() {
        return null;
    }
    
    public final void setFriends(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.ShipLiteDto getShip() {
        return null;
    }
    
    public final void setShip(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.storage.StorageLiteDto getStorage() {
        return null;
    }
    
    public final void setStorage(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> getOffers() {
        return null;
    }
    
    public final void setOffers(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> getResources() {
        return null;
    }
    
    public final void setResources(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.IslandLiteDto getHome() {
        return null;
    }
    
    public final void setHome(@org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> getDiscoveredIslands() {
        return null;
    }
    
    public final void setDiscoveredIslands(@org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> p0) {
    }
    
    /**
     * @return true if the market place is discovered by the player.
     */
    public final boolean isMarketPlaceDiscovered() {
        return false;
    }
    
    public PlayerDto() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.storage.StorageLiteDto component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.island.IslandLiteDto component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final fr.mma.df.codinggame.api.feature.ship.ShipLiteDto component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final fr.mma.df.codinggame.api.feature.player.PlayerDto copy(@org.jetbrains.annotations.Nullable()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.String signUpCode, @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.Nullable()
    java.lang.String color, @org.jetbrains.annotations.Nullable()
    java.lang.String discordKey, @org.jetbrains.annotations.Nullable()
    java.lang.Integer quotient, @org.jetbrains.annotations.Nullable()
    java.lang.Float money, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.player.PlayerLiteDto> friends, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.ship.ShipLiteDto ship, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.storage.StorageLiteDto storage, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.offre.OffreLiteDto> offers, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.resource.ResourceLiteDto> resources, @org.jetbrains.annotations.Nullable()
    fr.mma.df.codinggame.api.feature.island.IslandLiteDto home, @org.jetbrains.annotations.NotNull()
    java.util.List<fr.mma.df.codinggame.api.feature.discovered.islands.DiscoveredIslandsDto> discoveredIslands) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
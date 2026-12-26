package com.fatfrog.mchost.bridge;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.ads.metadata.MediationMetaData;
import io.github.ladysnake.pal.AbilitySource;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPOutputStream;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockBurnEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.event.block.BlockFromToEvent;
import org.bukkit.event.block.BlockGrowEvent;
import org.bukkit.event.block.BlockPistonExtendEvent;
import org.bukkit.event.block.BlockPistonRetractEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.BlockSpreadEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.world.StructureGrowEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

/* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/LiveMapBridge.class */
public final class LiveMapBridge extends JavaPlugin implements Listener {
    private static final int MAX_TILES = 4096;
    private static final int MAX_DIRTY = 4096;
    private volatile boolean running;
    private Path privateDir;
    private Path spool;
    private volatile long renderMicros;
    private volatile int pending;
    private volatile double playerUpdatesPerSecond;
    private int playerUpdates;
    private ServerSocket listener;
    private World world;
    private String dimension;
    private String secret;
    private static final int IMPORT_IN_FLIGHT = 3;
    private volatile int importTotal;
    private volatile boolean ledgerDirty;
    private int importsInFlight;
    private long ledgerSavedAt;
    private boolean planned;
    private SavedWorld.Ledger ledger;
    private long pluginSnapshotAt;
    private double spawnX;
    private double spawnZ;
    private final DirtyChunks dirty = new DirtyChunks(CodedOutputStream.DEFAULT_BUFFER_SIZE, 750000000);
    private final ConcurrentMap<Long, Tile> tiles = new ConcurrentHashMap();
    private final ConcurrentSkipListMap<Long, Long> revisions = new ConcurrentSkipListMap<>();
    private final AtomicLong revision = new AtomicLong();
    private final AtomicLong bytes = new AtomicLong();
    private final ThreadPoolExecutor render = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS, new ArrayBlockingQueue(8));
    private final ExecutorService transport = Executors.newSingleThreadExecutor();
    private final ExecutorService graveWriter = Executors.newSingleThreadExecutor();
    private final GraveBook graves = new GraveBook();
    private volatile String players = "[]";
    private volatile long playerRevision = 0;
    private volatile long lastContact = 0;
    private volatile long acknowledged = 0;
    private volatile boolean reseed = false;
    private volatile boolean enabled = false;
    private boolean wasEnabled = false;
    private String playerSignature = "";
    private final AtomicLong renderTotal = new AtomicLong();
    private final AtomicLong renderCount = new AtomicLong();
    private final AtomicLong renderMax = new AtomicLong();
    private long playerWindow = System.currentTimeMillis();
    private String epoch = UUID.randomUUID().toString();
    private final ArrayDeque<SavedWorld.Saved> imports = new ArrayDeque<>();
    private final ConcurrentSkipListMap<Long, SavedWorld.Saved> delivered = new ConcurrentSkipListMap<>();
    private final AtomicInteger importDone = new AtomicInteger();
    private volatile String pluginSnapshot = "";

    /* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/LiveMapBridge$Tile.class */
    private static final class Tile extends Record {
        private final long revision;
        private final byte[] hash;
        private final Path file;

        private Tile(long revision, byte[] hash, Path file) {
            this.revision = revision;
            this.hash = hash;
            this.file = file;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, Tile.class), Tile.class, "revision;hash;file", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->revision:J", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->hash:[B", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->file:Ljava/nio/file/Path;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, Tile.class), Tile.class, "revision;hash;file", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->revision:J", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->hash:[B", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->file:Ljava/nio/file/Path;").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o2) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, Tile.class, Object.class), Tile.class, "revision;hash;file", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->revision:J", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->hash:[B", "FIELD:Lcom/fatfrog/mchost/bridge/LiveMapBridge$Tile;->file:Ljava/nio/file/Path;").dynamicInvoker().invoke(this, o2) /* invoke-custom */;
        }

        public long revision() {
            return this.revision;
        }

        public byte[] hash() {
            return this.hash;
        }

        public Path file() {
            return this.file;
        }
    }

    public void onEnable() {
        try {
            this.privateDir = Path.of(Files.readString(getDataFolder().toPath().resolve("private.path")).trim(), new String[0]);
            Path key = this.privateDir.resolve("connection.key");
            this.spool = this.privateDir.resolve("spool");
            Files.createDirectories(this.spool, new FileAttribute[0]);
            this.secret = Files.readString(key).trim();
            if (!this.secret.matches("[a-f0-9]{64}")) {
                throw new IOException("Bridge key missing");
            }
            this.world = (World) getServer().getWorlds().stream().filter(w9 -> {
                return w9.getEnvironment() == World.Environment.NORMAL;
            }).findFirst().orElseThrow();
            this.dimension = this.world.getUID().toString();
            this.ledger = new SavedWorld.Ledger(this.privateDir.resolve("saved-" + this.dimension + ".bin"));
            this.ledger.load();
            loadGraves();
            this.spawnX = this.world.getSpawnLocation().getX();
            this.spawnZ = this.world.getSpawnLocation().getZ();
            this.listener = new ServerSocket();
            this.listener.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 4);
            Files.writeString(this.privateDir.resolve("port"), Integer.toString(this.listener.getLocalPort()), new OpenOption[0]);
            this.running = true;
            getServer().getPluginManager().registerEvents(this, this);
            getServer().getScheduler().runTaskTimer(this, this::tick, 20L, 10L);
            this.transport.execute(this::serve);
            getLogger().info("Live Map bridge 1.0.3 ready (read-only, loaded and saved overworld chunks).");
        } catch (Exception e10) {
            getLogger().warning("Live Map bridge unavailable: " + e10.getClass().getSimpleName());
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    private static long key(int x3, int z2) {
        return (((long) x3) << 32) | (((long) z2) & 4294967295L);
    }

    private void mark(Block b10) {
        if (b10.getWorld().equals(this.world)) {
            mark(b10.getX() >> 4, b10.getZ() >> 4);
        }
    }

    private void mark(int x3, int z2) {
        if (this.enabled) {
            this.dirty.mark(key(x3, z2), System.nanoTime());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void load(ChunkLoadEvent e10) {
        if (e10.getWorld().equals(this.world)) {
            mark(e10.getChunk().getX(), e10.getChunk().getZ());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void place(BlockPlaceEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void remove(BlockBreakEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void flow(BlockFromToEvent e10) {
        mark(e10.getBlock());
        mark(e10.getToBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void grow(BlockGrowEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void fade(BlockFadeEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void burn(BlockBurnEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void leaves(LeavesDecayEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void explode(EntityExplodeEvent e10) {
        e10.blockList().forEach(this::mark);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void explode(BlockExplodeEvent e10) {
        e10.blockList().forEach(this::mark);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void piston(BlockPistonExtendEvent e10) {
        e10.getBlocks().forEach(b10 -> {
            mark(b10);
            mark(b10.getRelative(e10.getDirection()));
        });
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void retract(BlockPistonRetractEvent e10) {
        e10.getBlocks().forEach(b10 -> {
            mark(b10);
            mark(b10.getRelative(e10.getDirection()));
        });
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void form(BlockFormEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void spread(BlockSpreadEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void tree(StructureGrowEvent e10) {
        e10.getBlocks().forEach(b10 -> {
            mark(b10.getBlock());
        });
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void entity(EntityChangeBlockEvent e10) {
        mark(e10.getBlock());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void bucket(PlayerBucketEmptyEvent e10) {
        mark(e10.getBlockClicked());
        mark(e10.getBlockClicked().getRelative(e10.getBlockFace()));
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void bucket(PlayerBucketFillEvent e10) {
        mark(e10.getBlockClicked());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void death(PlayerDeathEvent e10) {
        Player p10 = e10.getEntity();
        Location l10 = p10.getLocation();
        World w9 = l10.getWorld();
        if (w9 == null) {
            return;
        }
        long now = System.currentTimeMillis();
        String message = e10.getDeathMessage();
        this.graves.add(new GraveBook.Grave(UUID.randomUUID().toString(), p10.getUniqueId().toString(), GraveBook.clip(p10.getName(), 32), w9.getUID().toString(), w9.getEnvironment().name(), GraveBook.round(l10.getX()), GraveBook.round(l10.getY()), GraveBook.round(l10.getZ()), now, GraveBook.clip(message, 200)), now);
        saveGraves();
    }

    private void loadGraves() {
        try {
            Path file = this.privateDir.resolve("graves.json");
            if (Files.exists(file, new LinkOption[0])) {
                long now = System.currentTimeMillis();
                for (JsonElement item : JsonParser.parseString(Files.readString(file)).getAsJsonObject().getAsJsonArray("graves")) {
                    JsonObject g3 = item.getAsJsonObject();
                    this.graves.add(new GraveBook.Grave(g3.get("id").getAsString(), g3.get("player").getAsString(), g3.get(MediationMetaData.KEY_NAME).getAsString(), g3.get("world").getAsString(), g3.get("environment").getAsString(), g3.get("x").getAsDouble(), g3.get("y").getAsDouble(), g3.get("z").getAsDouble(), g3.get("time").getAsLong(), g3.has("message") ? g3.get("message").getAsString() : ""), now);
                }
            }
        } catch (Exception e10) {
            getLogger().warning("Saved graves unreadable: " + e10.getClass().getSimpleName());
        }
    }

    private void saveGraves() {
        String json = this.graves.toJson(System.currentTimeMillis());
        this.graveWriter.execute(() -> {
            try {
                Path temp = this.privateDir.resolve("graves.part");
                Files.writeString(temp, json, StandardCharsets.UTF_8, new OpenOption[0]);
                Files.move(temp, this.privateDir.resolve("graves.json"), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e10) {
                getLogger().warning("Could not save graves: " + e10.getClass().getSimpleName());
            }
        });
    }

    private void tick() {
        Long next;
        if (this.running) {
            long snapshotNow = System.currentTimeMillis();
            if (snapshotNow - this.pluginSnapshotAt >= WebViewScreenCapture.CACHE_TTL_MS) {
                JsonObject snapshot = new JsonObject();
                snapshot.addProperty("protocol", 1);
                snapshot.addProperty("epoch", this.epoch);
                snapshot.addProperty("timestamp", Long.valueOf(snapshotNow));
                JsonArray installed = new JsonArray();
                Plugin[] all = getServer().getPluginManager().getPlugins();
                for (int i4 = 0; i4 < Math.min(all.length, 256); i4++) {
                    Plugin plugin = all[i4];
                    JsonObject entry = new JsonObject();
                    entry.addProperty(MediationMetaData.KEY_NAME, plugin.getName());
                    entry.addProperty("enabled", Boolean.valueOf(plugin.isEnabled()));
                    installed.add(entry);
                }
                snapshot.add("plugins", installed);
                snapshot.addProperty("truncated", Boolean.valueOf(all.length > 256));
                this.pluginSnapshot = snapshot.toString();
                this.pluginSnapshotAt = snapshotNow;
            }
            if (System.currentTimeMillis() - this.lastContact > 8000) {
                this.enabled = false;
            }
            if (!this.enabled) {
                this.dirty.clear();
                this.pending = 0;
                if (!this.players.equals("[]")) {
                    this.players = "[]";
                    this.playerRevision++;
                    this.playerSignature = "";
                }
                this.playerUpdatesPerSecond = 0.0d;
                this.playerUpdates = 0;
                this.playerWindow = System.currentTimeMillis();
                this.wasEnabled = false;
                return;
            }
            if (!this.wasEnabled || this.reseed) {
                this.wasEnabled = true;
                Path cleared = this.privateDir.resolve("map.cleared");
                if (Files.exists(cleared, new LinkOption[0])) {
                    this.ledger.received.clear();
                    this.delivered.clear();
                    this.ledgerDirty = false;
                    this.planned = false;
                    try {
                        Files.deleteIfExists(cleared);
                        this.ledger.delete();
                    } catch (IOException e10) {
                        getLogger().warning("Could not reset map progress: " + e10.getClass().getSimpleName());
                    }
                }
                this.reseed = false;
                for (Chunk c10 : this.world.getLoadedChunks()) {
                    mark(c10.getX(), c10.getZ());
                }
            }
            if (!this.planned) {
                planSavedWorld();
            }
            JsonArray<JsonElement> list = new JsonArray();
            this.world.getPlayers().stream().limit(128L).sorted(Comparator.comparing(p10 -> {
                return p10.getUniqueId().toString();
            })).forEach(p11 -> {
                Location l10 = p11.getLocation();
                JsonObject j = new JsonObject();
                j.addProperty("id", p11.getUniqueId().toString());
                j.addProperty(MediationMetaData.KEY_NAME, p11.getName());
                j.addProperty("world", this.dimension);
                j.addProperty("x", Double.valueOf(Math.round(l10.getX() * 20.0d) / 20.0d));
                j.addProperty("y", Double.valueOf(Math.round(l10.getY() * 20.0d) / 20.0d));
                j.addProperty("z", Double.valueOf(Math.round(l10.getZ() * 20.0d) / 20.0d));
                list.add(j);
            });
            String signature = list.toString();
            if (!signature.equals(this.playerSignature)) {
                this.playerSignature = signature;
                for (JsonElement j : list) {
                    j.getAsJsonObject().addProperty("timestamp", Long.valueOf(System.currentTimeMillis()));
                }
                this.players = list.toString();
                this.playerRevision++;
                this.playerUpdates++;
            }
            long now = System.currentTimeMillis();
            if (now - this.playerWindow >= 1000) {
                this.playerUpdatesPerSecond = (((double) this.playerUpdates) * 1000.0d) / (now - this.playerWindow);
                this.playerUpdates = 0;
                this.playerWindow = now;
            }
            this.pending = this.dirty.size();
            int captured = 0;
            while (captured < 2 && this.render.getQueue().remainingCapacity() > 0 && (next = this.dirty.poll(System.nanoTime())) != null) {
                long k10 = next.longValue();
                int x3 = (int) (k10 >> 32);
                int z2 = (int) k10;
                if (this.world.isChunkLoaded(x3, z2)) {
                    ChunkSnapshot snap = this.world.getChunkAt(x3, z2).getChunkSnapshot(true, true, false);
                    int min = this.world.getMinHeight();
                    int max = this.world.getMaxHeight();
                    this.render.execute(() -> {
                        render(k10, snap, min, max, null);
                    });
                    captured++;
                }
            }
            importSavedChunks();
            if (!this.ledgerDirty || System.currentTimeMillis() - this.ledgerSavedAt <= 10000) {
                return;
            }
            saveLedger();
        }
    }

    private void planSavedWorld() {
        this.planned = true;
        this.imports.clear();
        this.importDone.set(0);
        try {
            int cx = ((int) Math.floor(this.spawnX)) >> 4;
            int cz = ((int) Math.floor(this.spawnZ)) >> 4;
            List<SavedWorld.Saved> spawn = SavedWorld.spawnArea(this.ledger.received, cx, cz);
            Set<Long> first = new HashSet<>();
            Iterator<SavedWorld.Saved> it = spawn.iterator();
            while (it.hasNext()) {
                first.add(Long.valueOf(it.next().key()));
            }
            this.imports.addAll(spawn);
            for (SavedWorld.Saved s3 : SavedWorld.plan(SavedWorld.scan(SavedWorld.regionFolder(this.world.getWorldFolder().toPath())), this.ledger.received, cx, cz, 16384)) {
                if (!first.contains(Long.valueOf(s3.key()))) {
                    this.imports.add(s3);
                }
            }
            this.importTotal = this.imports.size();
        } catch (Exception e10) {
            this.importTotal = 0;
            getLogger().warning("Saved map terrain unreadable: " + e10.getClass().getSimpleName());
        }
    }

    private void importSavedChunks() {
        if (this.imports.isEmpty() || this.importsInFlight >= 3 || getServer().getTPS()[0] < 18.0d) {
            return;
        }
        while (this.importsInFlight < 3 && this.render.getQueue().remainingCapacity() > 3 && !this.imports.isEmpty()) {
            SavedWorld.Saved next = this.imports.poll();
            int x3 = (int) (next.key() >> 32);
            int z2 = (int) next.key();
            this.importsInFlight++;
            this.world.getChunkAtAsync(x3, z2, next.mayGenerate()).whenComplete((chunk, error) -> {
                Runnable done = () -> {
                    this.importsInFlight--;
                    if (error == null && this.running) {
                        if (chunk == null) {
                            this.ledger.received.put(Long.valueOf(next.key()), Integer.valueOf(next.stamp()));
                            this.ledgerDirty = true;
                            this.importDone.incrementAndGet();
                        } else {
                            if (!this.enabled) {
                                this.imports.addFirst(next);
                                return;
                            }
                            ChunkSnapshot snap = chunk.getChunkSnapshot(true, true, false);
                            int min = this.world.getMinHeight();
                            int max = this.world.getMaxHeight();
                            try {
                                this.render.execute(() -> {
                                    render(next.key(), snap, min, max, next);
                                });
                            } catch (RejectedExecutionException e10) {
                                this.imports.addFirst(next);
                            }
                        }
                    }
                };
                if (Bukkit.isPrimaryThread()) {
                    done.run();
                } else if (this.running) {
                    getServer().getScheduler().runTask(this, done);
                }
            });
        }
    }

    private void saveLedger() {
        this.ledgerDirty = false;
        this.ledgerSavedAt = System.currentTimeMillis();
        this.graveWriter.execute(() -> {
            try {
                this.ledger.save();
            } catch (IOException e10) {
                this.ledgerDirty = true;
                getLogger().warning("Could not save map progress: " + e10.getClass().getSimpleName());
            }
        });
    }

    private void render(long k10, ChunkSnapshot snap, int min, int max, SavedWorld.Saved saved) {
        long start = System.nanoTime();
        try {
            try {
                if (!this.enabled) {
                    this.renderMicros = (System.nanoTime() - start) / 1000;
                    this.renderTotal.addAndGet(this.renderMicros);
                    this.renderCount.incrementAndGet();
                    this.renderMax.accumulateAndGet(this.renderMicros, Math::max);
                    return;
                }
                if (!this.tiles.containsKey(Long.valueOf(k10)) && this.tiles.size() >= 4096) {
                    Map.Entry<Long, Long> first = this.revisions.firstEntry();
                    if (first == null || first.getKey().longValue() > this.acknowledged) {
                        this.renderMicros = (System.nanoTime() - start) / 1000;
                        this.renderTotal.addAndGet(this.renderMicros);
                        this.renderCount.incrementAndGet();
                        this.renderMax.accumulateAndGet(this.renderMicros, Math::max);
                        return;
                    }
                    Tile expired = this.tiles.remove(first.getValue());
                    this.revisions.remove(first.getKey());
                    if (expired != null) {
                        Files.deleteIfExists(expired.file);
                    }
                }
                ByteArrayOutputStream buf = new ByteArrayOutputStream();
                DataOutputStream out = new DataOutputStream(new GZIPOutputStream(buf));
                try {
                    out.writeInt(1296256305);
                    int[] biomes = new int[256];
                    for (int z2 = 0; z2 < 16; z2++) {
                        for (int x3 = 0; x3 < 16; x3++) {
                            int y2 = Math.max(min, Math.min(max - 1, snap.getHighestBlockYAt(x3, z2)));
                            out.writeInt(SurfacePalette.block(snap.getBlockType(x3, y2, z2).name()));
                            biomes[(z2 * 16) + x3] = SurfacePalette.biome(snap.getBiome(x3, y2, z2).getKey().toString());
                        }
                    }
                    for (int color : biomes) {
                        out.writeInt(color);
                    }
                    out.close();
                    byte[] data = buf.toByteArray();
                    Tile old = this.tiles.get(Long.valueOf(k10));
                    byte[] hash = MessageDigest.getInstance("SHA-256").digest(data);
                    if (this.enabled && (old == null || !Arrays.equals(old.hash, hash))) {
                        Path destination = this.spool.resolve(Long.toHexString(k10) + ".mcm");
                        Path temp = this.spool.resolve(Long.toHexString(k10) + ".part");
                        Files.write(temp, data, new OpenOption[0]);
                        Files.move(temp, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        long rev = this.revision.incrementAndGet();
                        this.tiles.put(Long.valueOf(k10), new Tile(rev, hash, destination));
                        if (old != null) {
                            this.revisions.remove(Long.valueOf(old.revision));
                        }
                        this.revisions.put(Long.valueOf(rev), Long.valueOf(k10));
                        if (saved != null) {
                            this.delivered.put(Long.valueOf(rev), saved);
                        }
                    } else if (saved != null && old != null) {
                        this.delivered.put(Long.valueOf(old.revision), saved);
                    }
                    this.renderMicros = (System.nanoTime() - start) / 1000;
                    this.renderTotal.addAndGet(this.renderMicros);
                    this.renderCount.incrementAndGet();
                    this.renderMax.accumulateAndGet(this.renderMicros, Math::max);
                } catch (Throwable th2) {
                    try {
                        out.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                this.renderMicros = (System.nanoTime() - start) / 1000;
                this.renderTotal.addAndGet(this.renderMicros);
                this.renderCount.incrementAndGet();
                this.renderMax.accumulateAndGet(this.renderMicros, Math::max);
                throw th4;
            }
        } catch (Exception e10) {
            getLogger().warning("Map chunk rendering failed: " + e10.getClass().getSimpleName());
            this.renderMicros = (System.nanoTime() - start) / 1000;
            this.renderTotal.addAndGet(this.renderMicros);
            this.renderCount.incrementAndGet();
            this.renderMax.accumulateAndGet(this.renderMicros, Math::max);
        }
    }

    private void serve() {
        while (this.running) {
            try {
                Socket s3 = this.listener.accept();
                try {
                    s3.setSoTimeout(AbilitySource.FREE);
                    DataInputStream in = new DataInputStream(s3.getInputStream());
                    int requestKind = in.readInt();
                    if (requestKind == 1 || requestKind == 2) {
                        byte[] auth = new byte[64];
                        in.readFully(auth);
                        if (MessageDigest.isEqual(auth, this.secret.getBytes(StandardCharsets.US_ASCII))) {
                            if (requestKind == 2) {
                                byte[] status = this.pluginSnapshot.getBytes(StandardCharsets.UTF_8);
                                if (status.length != 0 && status.length <= 65536) {
                                    DataOutputStream statusOut = new DataOutputStream(s3.getOutputStream());
                                    statusOut.writeInt(status.length);
                                    statusOut.write(status);
                                    statusOut.flush();
                                    if (s3 != null) {
                                        s3.close();
                                    }
                                } else if (s3 != null) {
                                    s3.close();
                                }
                            } else {
                                long cursor = in.readLong();
                                long knownPlayers = in.readLong();
                                this.enabled = in.readBoolean();
                                this.lastContact = System.currentTimeMillis();
                                if (cursor >= 0) {
                                    if (cursor == 0 && this.acknowledged > 0) {
                                        this.reseed = true;
                                    }
                                    this.acknowledged = cursor;
                                    ConcurrentNavigableMap<Long, SavedWorld.Saved> received = this.delivered.headMap(Long.valueOf(cursor), true);
                                    if (!received.isEmpty()) {
                                        for (SavedWorld.Saved item : received.values()) {
                                            this.ledger.received.put(Long.valueOf(item.key()), Integer.valueOf(item.stamp()));
                                            this.importDone.incrementAndGet();
                                        }
                                        received.clear();
                                        this.ledgerDirty = true;
                                    }
                                    List<Map.Entry<Long, Tile>> changes = new ArrayList<>();
                                    if (this.enabled) {
                                        for (Map.Entry<Long, Long> e10 : this.revisions.tailMap(Long.valueOf(cursor), false).entrySet()) {
                                            Tile tile = this.tiles.get(e10.getValue());
                                            if (tile != null && tile.revision == e10.getKey().longValue()) {
                                                changes.add(Map.entry(e10.getValue(), tile));
                                            }
                                            if (changes.size() >= 64) {
                                                break;
                                            }
                                        }
                                    }
                                    JsonObject meta = new JsonObject();
                                    meta.addProperty("protocol", 1);
                                    meta.addProperty("epoch", this.epoch);
                                    meta.addProperty("dimension", this.dimension);
                                    meta.addProperty("bridgeVersion", "1.0.3");
                                    meta.addProperty("spawnX", Double.valueOf(this.spawnX));
                                    meta.addProperty("spawnZ", Double.valueOf(this.spawnZ));
                                    meta.addProperty("playerRevision", Long.valueOf(this.playerRevision));
                                    if (knownPlayers != this.playerRevision) {
                                        meta.add("players", JsonParser.parseString(this.enabled ? this.players : "[]"));
                                    }
                                    meta.addProperty("dirtyChunks", Integer.valueOf(this.pending));
                                    meta.addProperty("queueSize", Integer.valueOf(this.render.getQueue().size()));
                                    meta.addProperty("averageRenderMicros", Long.valueOf(this.renderTotal.get() / Math.max(1L, this.renderCount.get())));
                                    meta.addProperty("maxRenderMicros", Long.valueOf(this.renderMax.get()));
                                    meta.addProperty("mappedChunks", Integer.valueOf(this.tiles.size()));
                                    meta.addProperty("playerUpdatesPerSecond", Double.valueOf(this.playerUpdatesPerSecond));
                                    meta.addProperty("bytesEmitted", Long.valueOf(this.bytes.get()));
                                    meta.addProperty("savedTotal", Integer.valueOf(this.importTotal));
                                    meta.addProperty("savedDone", Integer.valueOf(Math.min(this.importTotal, this.importDone.get())));
                                    byte[] json = meta.toString().getBytes(StandardCharsets.UTF_8);
                                    DataOutputStream out = new DataOutputStream(s3.getOutputStream());
                                    out.writeInt(json.length);
                                    out.write(json);
                                    out.writeInt(changes.size());
                                    for (Map.Entry<Long, Tile> e11 : changes) {
                                        out.writeInt((int) (e11.getKey().longValue() >> 32));
                                        out.writeInt((int) e11.getKey().longValue());
                                        out.writeLong(e11.getValue().revision);
                                        byte[] payload = Files.readAllBytes(e11.getValue().file);
                                        out.writeInt(payload.length);
                                        out.write(payload);
                                        this.bytes.addAndGet(payload.length);
                                    }
                                    out.flush();
                                    if (s3 != null) {
                                        s3.close();
                                    }
                                } else if (s3 != null) {
                                    s3.close();
                                }
                            }
                        } else if (s3 != null) {
                            s3.close();
                        }
                    } else if (s3 != null) {
                        s3.close();
                    }
                } catch (Throwable th2) {
                    if (s3 != null) {
                        try {
                            s3.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (IOException e12) {
                if (!this.running) {
                    return;
                }
            }
        }
    }

    public void onDisable() {
        this.running = false;
        try {
            if (this.listener != null) {
                this.listener.close();
            }
        } catch (IOException e10) {
        }
        if (this.ledger != null && this.ledgerDirty) {
            this.graveWriter.execute(() -> {
                try {
                    this.ledger.save();
                } catch (IOException e11) {
                }
            });
        }
        this.render.shutdownNow();
        this.transport.shutdownNow();
        this.graveWriter.shutdown();
        try {
            this.graveWriter.awaitTermination(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e11) {
            Thread.currentThread().interrupt();
        }
        try {
            if (this.privateDir != null) {
                Files.deleteIfExists(this.privateDir.resolve("port"));
            }
        } catch (IOException e12) {
        }
    }
}

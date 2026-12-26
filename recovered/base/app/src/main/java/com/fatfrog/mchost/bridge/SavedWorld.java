package com.fatfrog.mchost.bridge;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/SavedWorld.class */
final class SavedWorld {
    static final int MAX_PLAN = 16384;
    static final String CLEARED = "map.cleared";
    private static final Pattern REGION = Pattern.compile("r\\.(-?\\d+)\\.(-?\\d+)\\.mca");
    static final int SPAWN = Integer.MIN_VALUE;
    static final int SPAWN_RADIUS = 4;

    SavedWorld() {
    }

    /* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/SavedWorld$Saved.class */
    static final class Saved extends Record {
        private final long key;
        private final int stamp;

        Saved(long key, int stamp) {
            this.key = key;
            this.stamp = stamp;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, Saved.class), Saved.class, "key;stamp", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->key:J", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->stamp:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, Saved.class), Saved.class, "key;stamp", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->key:J", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->stamp:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object o2) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, Saved.class, Object.class), Saved.class, "key;stamp", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->key:J", "FIELD:Lcom/fatfrog/mchost/bridge/SavedWorld$Saved;->stamp:I").dynamicInvoker().invoke(this, o2) /* invoke-custom */;
        }

        public long key() {
            return this.key;
        }

        public int stamp() {
            return this.stamp;
        }

        boolean mayGenerate() {
            return this.stamp == SavedWorld.SPAWN;
        }
    }

    static long key(int x3, int z2) {
        return (((long) x3) << 32) | (((long) z2) & 4294967295L);
    }

    static Path regionFolder(Path worldFolder) {
        for (Path candidate : List.of(worldFolder.resolve("dimensions/minecraft/overworld/region"), worldFolder.resolve("region"))) {
            if (Files.isDirectory(candidate, new LinkOption[0])) {
                return candidate;
            }
        }
        return null;
    }

    static List<Saved> scan(Path regionFolder) throws IOException {
        List<Saved> out = new ArrayList<>();
        if (regionFolder == null) {
            return out;
        }
        DirectoryStream<Path> files = Files.newDirectoryStream(regionFolder, "r.*.mca");
        try {
            for (Path file : files) {
                Matcher m8 = REGION.matcher(file.getFileName().toString());
                if (m8.matches() && Files.size(file) >= 8192) {
                    int rx = Integer.parseInt(m8.group(1));
                    int rz = Integer.parseInt(m8.group(2));
                    byte[] header = new byte[8192];
                    InputStream in = Files.newInputStream(file, new OpenOption[0]);
                    try {
                        if (in.readNBytes(header, 0, 8192) >= 8192) {
                            if (in != null) {
                                in.close();
                            }
                            DataInputStream data = new DataInputStream(new ByteArrayInputStream(header));
                            int[] locations = new int[1024];
                            for (int i4 = 0; i4 < 1024; i4++) {
                                locations[i4] = data.readInt();
                            }
                            for (int i10 = 0; i10 < 1024; i10++) {
                                int stamp = data.readInt();
                                if (locations[i10] != 0) {
                                    out.add(new Saved(key((rx * 32) + (i10 & 31), (rz * 32) + (i10 >> 5)), stamp));
                                }
                            }
                        } else if (in != null) {
                            in.close();
                        }
                    } catch (Throwable th2) {
                        if (in != null) {
                            try {
                                in.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            }
            if (files != null) {
                files.close();
            }
            return out;
        } catch (Throwable th4) {
            if (files != null) {
                try {
                    files.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    static List<Saved> plan(List<Saved> saved, Map<Long, Integer> received, int spawnChunkX, int spawnChunkZ, int limit) {
        List<Saved> missing = new ArrayList<>();
        for (Saved s3 : saved) {
            if (!received.containsKey(Long.valueOf(s3.key()))) {
                missing.add(s3);
            }
        }
        missing.sort(Comparator.comparingLong(s10 -> {
            long dx = ((long) ((int) (s10.key() >> 32))) - ((long) spawnChunkX);
            long dz = ((long) ((int) s10.key())) - ((long) spawnChunkZ);
            return (dx * dx) + (dz * dz);
        }));
        return missing.size() > limit ? new ArrayList(missing.subList(0, limit)) : missing;
    }

    static List<Saved> spawnArea(Map<Long, Integer> received, int spawnChunkX, int spawnChunkZ) {
        List<Saved> out = new ArrayList<>();
        for (int dz = -4; dz <= 4; dz++) {
            for (int dx = -4; dx <= 4; dx++) {
                long key = key(spawnChunkX + dx, spawnChunkZ + dz);
                if (!received.containsKey(Long.valueOf(key))) {
                    out.add(new Saved(key, SPAWN));
                }
            }
        }
        out.sort(Comparator.comparingLong(s3 -> {
            long dx2 = ((long) ((int) (s3.key() >> 32))) - ((long) spawnChunkX);
            long dz2 = ((long) ((int) s3.key())) - ((long) spawnChunkZ);
            return (dx2 * dx2) + (dz2 * dz2);
        }));
        return out;
    }

    /* JADX INFO: loaded from: base.apk:assets/live-map/McHostBridge.jar:com/fatfrog/mchost/bridge/SavedWorld$Ledger.class */
    static final class Ledger {
        private final Path file;
        final Map<Long, Integer> received = new ConcurrentHashMap();

        Ledger(Path file) {
            this.file = file;
        }

        void load() {
            this.received.clear();
            if (Files.exists(this.file, new LinkOption[0])) {
                try {
                    DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(this.file, new OpenOption[0])));
                    try {
                        if (in.readInt() != 1296256049) {
                            in.close();
                            return;
                        }
                        int count = in.readInt();
                        if (count < 0 || count > 1000000) {
                            in.close();
                            return;
                        }
                        for (int i4 = 0; i4 < count; i4++) {
                            this.received.put(Long.valueOf(in.readLong()), Integer.valueOf(in.readInt()));
                        }
                        in.close();
                        return;
                    } catch (Throwable th2) {
                        try {
                            in.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e10) {
                    this.received.clear();
                }
                this.received.clear();
            }
        }

        void delete() throws IOException {
            Files.deleteIfExists(this.file);
        }

        void save() throws IOException {
            Map<Long, Integer> copy = new HashMap<>(this.received);
            Path temp = this.file.resolveSibling(String.valueOf(this.file.getFileName()) + ".part");
            DataOutputStream out = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(temp, new OpenOption[0])));
            try {
                out.writeInt(1296256049);
                out.writeInt(copy.size());
                for (Map.Entry<Long, Integer> e10 : copy.entrySet()) {
                    out.writeLong(e10.getKey().longValue());
                    out.writeInt(e10.getValue().intValue());
                }
                out.close();
                Files.move(temp, this.file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (Throwable th2) {
                try {
                    out.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}

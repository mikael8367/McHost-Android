package cf;

import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v5 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ZipFile f5068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yh.s0 f5069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f5070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f5071d;

    public v5(ZipFile zipFile, yh.s0 s0Var, Map map, File file) {
        this.f5068a = zipFile;
        this.f5069b = s0Var;
        this.f5070c = map;
        this.f5071d = file;
    }

    public final ZipEntry I(String name) {
        ZipEntry entry;
        kotlin.jvm.internal.m.f(name, "name");
        ZipFile zipFile = this.f5068a;
        if (zipFile != null && (entry = zipFile.getEntry(name)) != null) {
            return entry;
        }
        Map map = this.f5070c;
        if (map != null) {
            return (yh.p0) map.get(name);
        }
        return null;
    }

    public final InputStream Q(ZipEntry entry) {
        kotlin.jvm.internal.m.f(entry, "entry");
        ZipFile zipFile = this.f5068a;
        if (zipFile != null) {
            InputStream inputStream = zipFile.getInputStream(entry);
            kotlin.jvm.internal.m.e(inputStream, "getInputStream(...)");
            return inputStream;
        }
        Map map = this.f5070c;
        if (map == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        yh.p0 p0Var = (yh.p0) map.get(entry.getName());
        if (p0Var != entry) {
            throw new IllegalArgumentException("Foreign metadata entry");
        }
        yh.s0 s0Var = this.f5069b;
        if (s0Var == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        InputStream inputStreamQ = s0Var.Q(p0Var);
        kotlin.jvm.internal.m.e(inputStreamQ, "getInputStream(...)");
        return inputStreamQ;
    }

    public final int X() {
        ZipFile zipFile = this.f5068a;
        if (zipFile != null) {
            return zipFile.size();
        }
        Map map = this.f5070c;
        if (map != null) {
            return map.size();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        yh.s0 s0Var = this.f5069b;
        File file = this.f5071d;
        try {
            ZipFile zipFile = this.f5068a;
            if (zipFile != null) {
                zipFile.close();
            }
            if (s0Var != null) {
                try {
                    s0Var.close();
                } finally {
                    if (file != null) {
                        file.delete();
                    }
                }
            }
        } catch (Throwable th2) {
            if (s0Var != null) {
                try {
                    s0Var.close();
                } finally {
                    if (file != null) {
                        file.delete();
                    }
                }
            }
            throw th2;
        }
    }

    public final Enumeration k() {
        Enumeration<? extends ZipEntry> enumerationEntries;
        ZipFile zipFile = this.f5068a;
        if (zipFile != null && (enumerationEntries = zipFile.entries()) != null) {
            return enumerationEntries;
        }
        Map map = this.f5070c;
        if (map == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Enumeration enumeration = Collections.enumeration(map.values());
        kotlin.jvm.internal.m.e(enumeration, "enumeration(...)");
        return enumeration;
    }
}

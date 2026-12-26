package com.unity3d.ads.core.data.model;

import com.google.android.recaptcha.internal.a;
import java.io.File;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CachedFile {
    private final long contentLength;
    private final String extension;
    private final File file;
    private final String name;
    private final int priority;
    private final String protocol;
    private final String url;

    public CachedFile(String url, String name, File file, String str, long j, String protocol, int i4) {
        m.f(url, "url");
        m.f(name, "name");
        m.f(protocol, "protocol");
        this.url = url;
        this.name = name;
        this.file = file;
        this.extension = str;
        this.contentLength = j;
        this.protocol = protocol;
        this.priority = i4;
    }

    public static /* synthetic */ CachedFile copy$default(CachedFile cachedFile, String str, String str2, File file, String str3, long j, String str4, int i4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cachedFile.url;
        }
        if ((i10 & 2) != 0) {
            str2 = cachedFile.name;
        }
        if ((i10 & 4) != 0) {
            file = cachedFile.file;
        }
        if ((i10 & 8) != 0) {
            str3 = cachedFile.extension;
        }
        if ((i10 & 16) != 0) {
            j = cachedFile.contentLength;
        }
        if ((i10 & 32) != 0) {
            str4 = cachedFile.protocol;
        }
        if ((i10 & 64) != 0) {
            i4 = cachedFile.priority;
        }
        long j10 = j;
        File file2 = file;
        String str5 = str3;
        return cachedFile.copy(str, str2, file2, str5, j10, str4, i4);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.name;
    }

    public final File component3() {
        return this.file;
    }

    public final String component4() {
        return this.extension;
    }

    public final long component5() {
        return this.contentLength;
    }

    public final String component6() {
        return this.protocol;
    }

    public final int component7() {
        return this.priority;
    }

    public final CachedFile copy(String url, String name, File file, String str, long j, String protocol, int i4) {
        m.f(url, "url");
        m.f(name, "name");
        m.f(protocol, "protocol");
        return new CachedFile(url, name, file, str, j, protocol, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachedFile)) {
            return false;
        }
        CachedFile cachedFile = (CachedFile) obj;
        return m.a(this.url, cachedFile.url) && m.a(this.name, cachedFile.name) && m.a(this.file, cachedFile.file) && m.a(this.extension, cachedFile.extension) && this.contentLength == cachedFile.contentLength && m.a(this.protocol, cachedFile.protocol) && this.priority == cachedFile.priority;
    }

    public final long getContentLength() {
        return this.contentLength;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final File getFile() {
        return this.file;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iD = a.d(this.url.hashCode() * 31, 31, this.name);
        File file = this.file;
        int iHashCode = (iD + (file == null ? 0 : file.hashCode())) * 31;
        String str = this.extension;
        return Integer.hashCode(this.priority) + a.d(f0.g((iHashCode + (str != null ? str.hashCode() : 0)) * 31, this.contentLength, 31), 31, this.protocol);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CachedFile(url=");
        sb2.append(this.url);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", file=");
        sb2.append(this.file);
        sb2.append(", extension=");
        sb2.append(this.extension);
        sb2.append(", contentLength=");
        sb2.append(this.contentLength);
        sb2.append(", protocol=");
        sb2.append(this.protocol);
        sb2.append(", priority=");
        return a.n(sb2, this.priority, ')');
    }

    public /* synthetic */ CachedFile(String str, String str2, File file, String str3, long j, String str4, int i4, int i10, g gVar) {
        this(str, str2, (i10 & 4) != 0 ? null : file, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? -1L : j, (i10 & 32) != 0 ? "" : str4, (i10 & 64) != 0 ? Integer.MAX_VALUE : i4);
    }
}

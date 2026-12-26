package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3966d;

    public i4(File file, boolean z2, long j, long j10) {
        kotlin.jvm.internal.m.f(file, "file");
        this.f3963a = file;
        this.f3964b = z2;
        this.f3965c = j;
        this.f3966d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return kotlin.jvm.internal.m.a(this.f3963a, i4Var.f3963a) && this.f3964b == i4Var.f3964b && this.f3965c == i4Var.f3965c && this.f3966d == i4Var.f3966d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3966d) + s.f0.g(s.f0.f(this.f3963a.hashCode() * 31, 31, this.f3964b), this.f3965c, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FileEntry(file=");
        sb2.append(this.f3963a);
        sb2.append(", isDir=");
        sb2.append(this.f3964b);
        sb2.append(", size=");
        sb2.append(this.f3965c);
        sb2.append(", lastModified=");
        return s.f0.p(sb2, this.f3966d, ')');
    }
}

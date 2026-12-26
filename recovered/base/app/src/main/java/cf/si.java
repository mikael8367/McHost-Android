package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class si {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f4865b;

    public si(File file, String str) {
        this.f4864a = str;
        this.f4865b = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof si)) {
            return false;
        }
        si siVar = (si) obj;
        return kotlin.jvm.internal.m.a(this.f4864a, siVar.f4864a) && kotlin.jvm.internal.m.a(this.f4865b, siVar.f4865b);
    }

    public final int hashCode() {
        return this.f4865b.hashCode() + (this.f4864a.hashCode() * 31);
    }

    public final String toString() {
        return "RelativeFile(relativePath=" + this.f4864a + ", file=" + this.f4865b + ')';
    }
}

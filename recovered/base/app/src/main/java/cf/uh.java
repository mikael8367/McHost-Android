package cf;

import java.io.File;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f5032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ZipFile f5033b;

    public uh(File file, ZipFile zipFile) {
        this.f5032a = file;
        this.f5033b = zipFile;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) obj;
        return kotlin.jvm.internal.m.a(this.f5032a, uhVar.f5032a) && kotlin.jvm.internal.m.a(this.f5033b, uhVar.f5033b);
    }

    public final int hashCode() {
        return this.f5033b.hashCode() + (this.f5032a.hashCode() * 31);
    }

    public final String toString() {
        return "Inspection(file=" + this.f5032a + ", zip=" + this.f5033b + ')';
    }
}

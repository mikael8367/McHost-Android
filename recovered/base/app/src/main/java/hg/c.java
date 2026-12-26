package hg;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f23433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23434b;

    public c(File file, List list) {
        this.f23433a = file;
        this.f23434b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f23433a.equals(cVar.f23433a) && this.f23434b.equals(cVar.f23434b);
    }

    public final int hashCode() {
        return this.f23434b.hashCode() + (this.f23433a.hashCode() * 31);
    }

    public final String toString() {
        return "FilePathComponents(root=" + this.f23433a + ", segments=" + this.f23434b + ')';
    }
}

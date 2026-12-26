package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f3727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bk f3728b;

    public fj(File root, bk bkVar) {
        kotlin.jvm.internal.m.f(root, "root");
        this.f3727a = root;
        this.f3728b = bkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj)) {
            return false;
        }
        fj fjVar = (fj) obj;
        return kotlin.jvm.internal.m.a(this.f3727a, fjVar.f3727a) && kotlin.jvm.internal.m.a(this.f3728b, fjVar.f3728b);
    }

    public final int hashCode() {
        int iHashCode = this.f3727a.hashCode() * 31;
        bk bkVar = this.f3728b;
        return iHashCode + (bkVar == null ? 0 : bkVar.hashCode());
    }

    public final String toString() {
        return "PinnedExtraction(root=" + this.f3727a + ", recovery=" + this.f3728b + ')';
    }
}

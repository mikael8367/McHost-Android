package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mi f4486b;

    public o4(File root, mi miVar) {
        kotlin.jvm.internal.m.f(root, "root");
        this.f4485a = root;
        this.f4486b = miVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return kotlin.jvm.internal.m.a(this.f4485a, o4Var.f4485a) && kotlin.jvm.internal.m.a(this.f4486b, o4Var.f4486b);
    }

    public final int hashCode() {
        return this.f4486b.hashCode() + (this.f4485a.hashCode() * 31);
    }

    public final String toString() {
        return "ServerArchiveRootSelection(root=" + this.f4485a + ", analysis=" + this.f4486b + ')';
    }
}

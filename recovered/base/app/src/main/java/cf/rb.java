package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jb f4762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f4763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4764c;

    public rb(jb jbVar, File file, String layer) {
        kotlin.jvm.internal.m.f(layer, "layer");
        this.f4762a = jbVar;
        this.f4763b = file;
        this.f4764c = layer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb)) {
            return false;
        }
        rb rbVar = (rb) obj;
        return kotlin.jvm.internal.m.a(this.f4762a, rbVar.f4762a) && kotlin.jvm.internal.m.a(this.f4763b, rbVar.f4763b) && kotlin.jvm.internal.m.a(this.f4764c, rbVar.f4764c);
    }

    public final int hashCode() {
        return this.f4764c.hashCode() + ((this.f4763b.hashCode() + (this.f4762a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Entry(file=");
        sb2.append(this.f4762a);
        sb2.append(", source=");
        sb2.append(this.f4763b);
        sb2.append(", layer=");
        return l.c.m(sb2, this.f4764c, ')');
    }
}

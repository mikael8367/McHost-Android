package cf;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f5203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n6 f5204b;

    public we(File root, n6 descriptor) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        this.f5203a = root;
        this.f5204b = descriptor;
    }

    public final n6 a() {
        return this.f5204b;
    }

    public final File b() {
        return this.f5203a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we)) {
            return false;
        }
        we weVar = (we) obj;
        return kotlin.jvm.internal.m.a(this.f5203a, weVar.f5203a) && kotlin.jvm.internal.m.a(this.f5204b, weVar.f5204b);
    }

    public final int hashCode() {
        return this.f5204b.hashCode() + (this.f5203a.hashCode() * 31);
    }

    public final String toString() {
        return "PreparedModpackPackage(root=" + this.f5203a + ", descriptor=" + this.f5204b + ')';
    }
}

package cf;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f4726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f4728d;

    public r0(File file, LinkedHashSet linkedHashSet, boolean z2, Set set) {
        kotlin.jvm.internal.m.f(file, "file");
        this.f4725a = file;
        this.f4726b = linkedHashSet;
        this.f4727c = z2;
        this.f4728d = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.m.a(this.f4725a, r0Var.f4725a) && this.f4726b.equals(r0Var.f4726b) && this.f4727c == r0Var.f4727c && this.f4728d.equals(r0Var.f4728d);
    }

    public final int hashCode() {
        return this.f4728d.hashCode() + s.f0.f((this.f4726b.hashCode() + (this.f4725a.hashCode() * 31)) * 31, 31, this.f4727c);
    }

    public final String toString() {
        return "Mod(file=" + this.f4725a + ", ids=" + this.f4726b + ", clientOnly=" + this.f4727c + ", requires=" + this.f4728d + ')';
    }
}

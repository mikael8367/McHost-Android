package af;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f637b;

    public /* synthetic */ k() {
        this(0L, wf.t.f35060a);
    }

    public final List a() {
        return this.f636a;
    }

    public final long b() {
        return this.f637b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.m.a(this.f636a, kVar.f636a) && this.f637b == kVar.f637b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f637b) + (this.f636a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraveSnapshot(graves=");
        sb2.append(this.f636a);
        sb2.append(", now=");
        return s.f0.p(sb2, this.f637b, ')');
    }

    public k(long j, List list) {
        this.f636a = list;
        this.f637b = j;
    }
}

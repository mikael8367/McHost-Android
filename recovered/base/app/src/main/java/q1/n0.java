package q1;

import cf.e1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends t1.f0 implements x0.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kg.c f30200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30201d = e1.a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    public n0(kg.c cVar) {
        this.f30200c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        return kotlin.jvm.internal.m.a(this.f30200c, ((n0) obj).f30200c);
    }

    public final int hashCode() {
        return this.f30200c.hashCode();
    }
}

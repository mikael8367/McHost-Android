package gf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f22385c;

    public e(long j, int i4, List list) {
        this.f22383a = j;
        this.f22384b = i4;
        this.f22385c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f22383a == eVar.f22383a && this.f22384b == eVar.f22384b && kotlin.jvm.internal.m.a(this.f22385c, eVar.f22385c);
    }

    public final int hashCode() {
        return this.f22385c.hashCode() + com.google.android.recaptcha.internal.a.u(this.f22384b, Long.hashCode(this.f22383a) * 31, 31);
    }

    public final String toString() {
        return "CachedDirectory(lastModified=" + this.f22383a + ", childCount=" + this.f22384b + ", entries=" + this.f22385c + ')';
    }
}

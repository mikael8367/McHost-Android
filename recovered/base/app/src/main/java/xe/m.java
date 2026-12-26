package xe;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f36010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f36012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36013d;

    public m(l route, boolean z2, Integer num, String description) {
        kotlin.jvm.internal.m.f(route, "route");
        kotlin.jvm.internal.m.f(description, "description");
        this.f36010a = route;
        this.f36011b = z2;
        this.f36012c = num;
        this.f36013d = description;
    }

    public static m a(m mVar, Integer num) {
        l route = mVar.f36010a;
        boolean z2 = mVar.f36011b;
        String description = mVar.f36013d;
        kotlin.jvm.internal.m.f(route, "route");
        kotlin.jvm.internal.m.f(description, "description");
        return new m(route, z2, num, description);
    }

    public final boolean b() {
        return this.f36011b;
    }

    public final l c() {
        return this.f36010a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.m.a(this.f36010a, mVar.f36010a) && this.f36011b == mVar.f36011b && kotlin.jvm.internal.m.a(this.f36012c, mVar.f36012c) && kotlin.jvm.internal.m.a(this.f36013d, mVar.f36013d);
    }

    public final int hashCode() {
        int iF = f0.f(this.f36010a.f36006a.hashCode() * 31, 31, this.f36011b);
        Integer num = this.f36012c;
        return this.f36013d.hashCode() + ((iF + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TunnelRouteStatus(route=");
        sb2.append(this.f36010a);
        sb2.append(", enabled=");
        sb2.append(this.f36011b);
        sb2.append(", pingMs=");
        sb2.append(this.f36012c);
        sb2.append(", description=");
        return l.c.m(sb2, this.f36013d, ')');
    }
}

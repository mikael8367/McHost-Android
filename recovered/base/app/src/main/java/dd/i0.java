package dd;

import cf.j5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public static final h0 Companion = new h0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vf.d[] f19627d = {null, null, j5.y(vf.e.f34442a, new com.unity3d.services.core.di.k(1))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f19628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1 f19629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f19630c;

    public /* synthetic */ i0(int i4, n0 n0Var, j1 j1Var, Map map) {
        if (1 != (i4 & 1)) {
            jh.k.a(i4, 1, g0.f19595a.i());
            throw null;
        }
        this.f19628a = n0Var;
        if ((i4 & 2) == 0) {
            this.f19629b = null;
        } else {
            this.f19629b = j1Var;
        }
        if ((i4 & 4) == 0) {
            this.f19630c = null;
        } else {
            this.f19630c = map;
        }
    }

    public static i0 a(i0 i0Var, n0 sessionDetails, j1 j1Var, Map map, int i4) {
        if ((i4 & 1) != 0) {
            sessionDetails = i0Var.f19628a;
        }
        if ((i4 & 2) != 0) {
            j1Var = i0Var.f19629b;
        }
        if ((i4 & 4) != 0) {
            map = i0Var.f19630c;
        }
        i0Var.getClass();
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        return new i0(sessionDetails, j1Var, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.m.a(this.f19628a, i0Var.f19628a) && kotlin.jvm.internal.m.a(this.f19629b, i0Var.f19629b) && kotlin.jvm.internal.m.a(this.f19630c, i0Var.f19630c);
    }

    public final int hashCode() {
        int iHashCode = this.f19628a.hashCode() * 31;
        j1 j1Var = this.f19629b;
        int iHashCode2 = (iHashCode + (j1Var == null ? 0 : Long.hashCode(j1Var.f19637a))) * 31;
        Map map = this.f19630c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.f19628a + ", backgroundTime=" + this.f19629b + ", processDataMap=" + this.f19630c + ')';
    }

    public i0(n0 sessionDetails, j1 j1Var, Map map) {
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        this.f19628a = sessionDetails;
        this.f19629b = j1Var;
        this.f19630c = map;
    }
}

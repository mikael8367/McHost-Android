package s;

import af.x2;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f31744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f31745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f31746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f31748e;

    public n0(e0 e0Var, l0 l0Var, s sVar, x2 x2Var, boolean z2, Map map) {
        this.f31744a = e0Var;
        this.f31745b = l0Var;
        this.f31746c = sVar;
        this.f31747d = z2;
        this.f31748e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return kotlin.jvm.internal.m.a(this.f31744a, n0Var.f31744a) && kotlin.jvm.internal.m.a(this.f31745b, n0Var.f31745b) && kotlin.jvm.internal.m.a(this.f31746c, n0Var.f31746c) && kotlin.jvm.internal.m.a(null, null) && this.f31747d == n0Var.f31747d && kotlin.jvm.internal.m.a(this.f31748e, n0Var.f31748e);
    }

    public final int hashCode() {
        e0 e0Var = this.f31744a;
        int iHashCode = (e0Var == null ? 0 : e0Var.hashCode()) * 31;
        l0 l0Var = this.f31745b;
        int iHashCode2 = (iHashCode + (l0Var == null ? 0 : l0Var.hashCode())) * 31;
        s sVar = this.f31746c;
        return this.f31748e.hashCode() + f0.f((((iHashCode2 + (sVar == null ? 0 : sVar.hashCode())) * 31) + 0) * 31, 31, this.f31747d);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f31744a + ", slide=" + this.f31745b + ", changeSize=" + this.f31746c + ", scale=" + ((Object) null) + ", hold=" + this.f31747d + ", effectsMap=" + this.f31748e + ')';
    }

    public /* synthetic */ n0(e0 e0Var, l0 l0Var, s sVar, x2 x2Var, LinkedHashMap linkedHashMap, int i4) {
        this((i4 & 1) != 0 ? null : e0Var, (i4 & 2) != 0 ? null : l0Var, (i4 & 4) != 0 ? null : sVar, (i4 & 8) != 0 ? null : x2Var, (i4 & 16) == 0, (i4 & 32) != 0 ? wf.u.f35061a : linkedHashMap);
    }
}

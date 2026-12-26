package s;

import af.x2;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f31703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f31704c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f31705a;

    static {
        LinkedHashMap linkedHashMap = null;
        e0 e0Var = null;
        l0 l0Var = null;
        s sVar = null;
        x2 x2Var = null;
        f31703b = new d0(new n0(e0Var, l0Var, sVar, x2Var, linkedHashMap, 63));
        f31704c = new d0(new n0(e0Var, l0Var, sVar, x2Var, linkedHashMap, 47));
    }

    public d0(n0 n0Var) {
        this.f31705a = n0Var;
    }

    public final d0 a(d0 d0Var) {
        n0 n0Var = this.f31705a;
        e0 e0Var = n0Var.f31744a;
        if (e0Var == null) {
            e0Var = d0Var.f31705a.f31744a;
        }
        l0 l0Var = n0Var.f31745b;
        if (l0Var == null) {
            l0Var = d0Var.f31705a.f31745b;
        }
        s sVar = n0Var.f31746c;
        if (sVar == null) {
            sVar = d0Var.f31705a.f31746c;
        }
        n0 n0Var2 = d0Var.f31705a;
        return new d0(new n0(e0Var, l0Var, sVar, (x2) null, n0Var.f31747d || d0Var.f31705a.f31747d, wf.z.t0(n0Var.f31748e, d0Var.f31705a.f31748e)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d0) && kotlin.jvm.internal.m.a(((d0) obj).f31705a, this.f31705a);
    }

    public final int hashCode() {
        return this.f31705a.hashCode();
    }

    public final String toString() {
        if (equals(f31703b)) {
            return "ExitTransition.None";
        }
        if (equals(f31704c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        n0 n0Var = this.f31705a;
        e0 e0Var = n0Var.f31744a;
        sb2.append(e0Var != null ? e0Var.toString() : null);
        sb2.append(",\nSlide - ");
        l0 l0Var = n0Var.f31745b;
        sb2.append(l0Var != null ? l0Var.toString() : null);
        sb2.append(",\nShrink - ");
        s sVar = n0Var.f31746c;
        sb2.append(sVar != null ? sVar.toString() : null);
        sb2.append(",\nScale - ");
        sb2.append((String) null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(n0Var.f31747d);
        return sb2.toString();
    }
}

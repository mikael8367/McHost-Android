package s;

import af.x2;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f31695b = new c0(new n0((e0) null, (l0) null, (s) null, (x2) null, (LinkedHashMap) null, 63));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f31696a;

    public c0(n0 n0Var) {
        this.f31696a = n0Var;
    }

    public final c0 a(c0 c0Var) {
        n0 n0Var = this.f31696a;
        e0 e0Var = n0Var.f31744a;
        if (e0Var == null) {
            e0Var = c0Var.f31696a.f31744a;
        }
        l0 l0Var = n0Var.f31745b;
        if (l0Var == null) {
            l0Var = c0Var.f31696a.f31745b;
        }
        s sVar = n0Var.f31746c;
        if (sVar == null) {
            sVar = c0Var.f31696a.f31746c;
        }
        n0 n0Var2 = c0Var.f31696a;
        return new c0(new n0(e0Var, l0Var, sVar, (x2) null, wf.z.t0(n0Var.f31748e, c0Var.f31696a.f31748e), 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c0) && kotlin.jvm.internal.m.a(((c0) obj).f31696a, this.f31696a);
    }

    public final int hashCode() {
        return this.f31696a.hashCode();
    }

    public final String toString() {
        if (equals(f31695b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb2 = new StringBuilder("EnterTransition: \nFade - ");
        n0 n0Var = this.f31696a;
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
        return sb2.toString();
    }
}

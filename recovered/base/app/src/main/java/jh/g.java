package jh;

import java.util.List;
import s.f0;
import sg.r;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements hh.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hh.d f25089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hh.d f25090b;

    public g(hh.d keyDesc, hh.d valueDesc) {
        kotlin.jvm.internal.m.f(keyDesc, "keyDesc");
        kotlin.jvm.internal.m.f(valueDesc, "valueDesc");
        this.f25089a = keyDesc;
        this.f25090b = valueDesc;
    }

    @Override // hh.d
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // hh.d
    public final boolean c() {
        return false;
    }

    @Override // hh.d
    public final int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Integer numA0 = r.a0(name);
        if (numA0 != null) {
            return numA0.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // hh.d
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f25089a, gVar.f25089a) && kotlin.jvm.internal.m.a(this.f25090b, gVar.f25090b);
    }

    @Override // hh.d
    public final String f(int i4) {
        return String.valueOf(i4);
    }

    @Override // hh.d
    public final List g(int i4) {
        if (i4 >= 0) {
            return t.f35060a;
        }
        throw new IllegalArgumentException(f0.n("Illegal index ", i4, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // hh.d
    public final List getAnnotations() {
        return t.f35060a;
    }

    @Override // hh.d
    public final cf.f0 getKind() {
        return hh.f.f23472h;
    }

    @Override // hh.d
    public final hh.d h(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Illegal index ", i4, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i10 = i4 % 2;
        if (i10 == 0) {
            return this.f25089a;
        }
        if (i10 == 1) {
            return this.f25090b;
        }
        throw new IllegalStateException("Unreached");
    }

    public final int hashCode() {
        return this.f25090b.hashCode() + ((this.f25089a.hashCode() + 710441009) * 31);
    }

    @Override // hh.d
    public final boolean i(int i4) {
        if (i4 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(f0.n("Illegal index ", i4, ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    @Override // hh.d
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f25089a + ", " + this.f25090b + ')';
    }
}

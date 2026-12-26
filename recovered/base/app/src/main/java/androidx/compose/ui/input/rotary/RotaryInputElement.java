package androidx.compose.ui.input.rotary;

import s1.s0;
import t1.o;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends s0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        Object obj2 = o.f32624c;
        return obj2.equals(obj2);
    }

    @Override // s1.s0
    public final n f() {
        o oVar = o.f32624c;
        p1.a aVar = new p1.a();
        aVar.J = oVar;
        return aVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return o.f32624c.hashCode() * 31;
    }

    @Override // s1.s0
    public final void m(n nVar) {
        ((p1.a) nVar).J = o.f32624c;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + o.f32624c + ", onPreRotaryScrollEvent=null)";
    }
}

package androidx.compose.ui.input.key;

import kg.c;
import kotlin.jvm.internal.m;
import l1.d;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1198b;

    public KeyInputElement(c cVar, c cVar2) {
        this.f1197a = cVar;
        this.f1198b = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return m.a(this.f1197a, keyInputElement.f1197a) && m.a(this.f1198b, keyInputElement.f1198b);
    }

    @Override // s1.s0
    public final n f() {
        d dVar = new d();
        dVar.J = this.f1197a;
        dVar.K = this.f1198b;
        return dVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        c cVar = this.f1197a;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.f1198b;
        return iHashCode + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        d dVar = (d) nVar;
        dVar.J = this.f1197a;
        dVar.K = this.f1198b;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f1197a + ", onPreKeyEvent=" + this.f1198b + ')';
    }
}

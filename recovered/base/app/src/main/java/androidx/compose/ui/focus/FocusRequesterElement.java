package androidx.compose.ui.focus;

import b1.k;
import kotlin.jvm.internal.m;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1188a;

    public FocusRequesterElement(k kVar) {
        this.f1188a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && m.a(this.f1188a, ((FocusRequesterElement) obj).f1188a);
    }

    @Override // s1.s0
    public final n f() {
        b1.m mVar = new b1.m();
        mVar.J = this.f1188a;
        return mVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1188a.hashCode();
    }

    @Override // s1.s0
    public final void m(n nVar) {
        b1.m mVar = (b1.m) nVar;
        mVar.J.f1841a.l(mVar);
        k kVar = this.f1188a;
        mVar.J = kVar;
        kVar.f1841a.b(mVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f1188a + ')';
    }
}

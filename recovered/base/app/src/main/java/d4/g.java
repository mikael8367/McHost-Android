package d4;

import android.text.InputFilter;
import m.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends v6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f19398e;

    public g(c0 c0Var) {
        this.f19398e = new f(c0Var);
    }

    @Override // v6.a
    public final InputFilter[] i(InputFilter[] inputFilterArr) {
        return !b4.j.c() ? inputFilterArr : this.f19398e.i(inputFilterArr);
    }

    @Override // v6.a
    public final void p(boolean z2) {
        if (b4.j.c()) {
            this.f19398e.p(z2);
        }
    }

    @Override // v6.a
    public final void q(boolean z2) {
        boolean zC = b4.j.c();
        f fVar = this.f19398e;
        if (zC) {
            fVar.q(z2);
        } else {
            fVar.f19397g = z2;
        }
    }
}

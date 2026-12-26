package s4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import l0.a1;
import l0.o0;
import r4.d0;
import r4.i0;
import r4.j0;
import r4.v;
import xg.h1;
import xg.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@i0("composable")
public final class i extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f31943c = l0.p.M(Boolean.FALSE, o0.f26392e);

    @Override // r4.j0
    public final v a() {
        return new h(this, c.f31940a);
    }

    @Override // r4.j0
    public final void d(List list, d0 d0Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r4.k backStackEntry = (r4.k) it.next();
            r4.m mVarB = b();
            s0 s0Var = mVarB.f31354e;
            kotlin.jvm.internal.m.f(backStackEntry, "backStackEntry");
            h1 h1Var = mVarB.f31352c;
            Iterable iterable = (Iterable) h1Var.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((r4.k) it2.next()) == backStackEntry) {
                            Iterable iterable2 = (Iterable) s0Var.f36175a.getValue();
                            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                                Iterator it3 = iterable2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((r4.k) it3.next()) == backStackEntry) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            r4.k kVar = (r4.k) wf.m.u0((List) s0Var.f36175a.getValue());
            if (kVar != null) {
                h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), kVar));
            }
            h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), backStackEntry));
            mVarB.f(backStackEntry);
        }
        this.f31943c.setValue(Boolean.FALSE);
    }

    @Override // r4.j0
    public final void e(r4.k kVar, boolean z2) {
        b().e(kVar, z2);
        this.f31943c.setValue(Boolean.TRUE);
    }
}

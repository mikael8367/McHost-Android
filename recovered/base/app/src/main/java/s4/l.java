package s4;

import cf.th;
import java.util.Iterator;
import java.util.List;
import r4.d0;
import r4.i0;
import r4.j0;
import r4.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@i0("dialog")
public final class l extends j0 {
    @Override // r4.j0
    public final v a() {
        t0.a aVar = e.f31942a;
        return new k(this);
    }

    @Override // r4.j0
    public final void d(List list, d0 d0Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b().f((r4.k) it.next());
        }
    }

    @Override // r4.j0
    public final void e(r4.k kVar, boolean z2) {
        b().e(kVar, z2);
        int iO0 = wf.m.o0((Iterable) b().f31355f.f36175a.getValue(), kVar);
        int i4 = 0;
        for (Object obj : (Iterable) b().f31355f.f36175a.getValue()) {
            int i10 = i4 + 1;
            if (i4 < 0) {
                th.N();
                throw null;
            }
            r4.k kVar2 = (r4.k) obj;
            if (i4 > iO0) {
                b().b(kVar2);
            }
            i4 = i10;
        }
    }
}

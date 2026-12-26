package aj;

import bb.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements c {
    @Override // aj.c
    public final void a(hj.d dVar, Object obj) {
        if (dVar.f23481e) {
            throw new IllegalStateException("Not Implemented in ".concat(getClass().getName()));
        }
        throw new m("Unexpected recursive structure for Node: " + dVar, 1);
    }
}

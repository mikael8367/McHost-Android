package l0;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 implements Iterable, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1 f26437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26439c;

    public u1(t1 t1Var, int i4, int i10) {
        this.f26437a = t1Var;
        this.f26438b = i4;
        this.f26439c = i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i4;
        ArrayList arrayList;
        int iU;
        t1 t1Var = this.f26437a;
        if (t1Var.C != this.f26439c) {
            throw new ConcurrentModificationException();
        }
        HashMap map = t1Var.E;
        c cVar = null;
        int i10 = this.f26438b;
        if (map != null) {
            if (t1Var.f26433f) {
                p.z("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i10 >= 0 && i10 < (i4 = t1Var.f26429b) && (iU = p.U((arrayList = t1Var.D), i10, i4)) >= 0) {
                cVar = (c) arrayList.get(iU);
            }
            if (cVar != null) {
            }
        }
        return new g0(t1Var, i10 + 1, t1Var.f26428a[(i10 * 5) + 3] + i10);
    }
}

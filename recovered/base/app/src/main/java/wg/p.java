package wg;

import java.util.concurrent.atomic.AtomicReferenceArray;
import ug.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends zg.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f35110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35111f;

    public p(long j, p pVar, h hVar, int i4) {
        super(j, pVar, i4);
        this.f35110e = hVar;
        this.f35111f = new AtomicReferenceArray(j.f35088b * 2);
    }

    @Override // zg.r
    public final int g() {
        return j.f35088b;
    }

    @Override // zg.r
    public final void h(int i4, ag.h hVar) {
        h hVar2;
        int i10 = j.f35088b;
        boolean z2 = i4 >= i10;
        if (z2) {
            i4 -= i10;
        }
        this.f35111f.get(i4 * 2);
        while (true) {
            Object objL = l(i4);
            boolean z8 = objL instanceof l2;
            hVar2 = this.f35110e;
            if (z8 || (objL instanceof y)) {
                if (k(i4, objL, z2 ? j.j : j.f35096k)) {
                    n(i4, null);
                    m(i4, !z2);
                    if (z2) {
                        kotlin.jvm.internal.m.c(hVar2);
                        return;
                    }
                    return;
                }
            } else {
                if (objL == j.j || objL == j.f35096k) {
                    break;
                }
                if (objL != j.f35093g && objL != j.f35092f) {
                    if (objL == j.f35095i || objL == j.f35090d || objL == j.f35097l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
        n(i4, null);
        if (z2) {
            kotlin.jvm.internal.m.c(hVar2);
        }
    }

    public final boolean k(int i4, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i10 = (i4 * 2) + 1;
        do {
            atomicReferenceArray = this.f35111f;
            if (atomicReferenceArray.compareAndSet(i10, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i10) == obj);
        return false;
    }

    public final Object l(int i4) {
        return this.f35111f.get((i4 * 2) + 1);
    }

    public final void m(int i4, boolean z2) {
        if (z2) {
            h hVar = this.f35110e;
            kotlin.jvm.internal.m.c(hVar);
            hVar.J((this.f37551c * ((long) j.f35088b)) + ((long) i4));
        }
        i();
    }

    public final void n(int i4, Object obj) {
        this.f35111f.set(i4 * 2, obj);
    }

    public final void o(int i4, Object obj) {
        this.f35111f.set((i4 * 2) + 1, obj);
    }
}

package wg;

import af.y2;
import cf.hj;
import cf.kk;
import cf.n5;
import cf.th;
import com.google.android.gms.internal.ads.vy1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s.f0;
import ug.e0;
import ug.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class h implements l {
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35085a;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35080b = AtomicLongFieldUpdater.newUpdater(h.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35081c = AtomicLongFieldUpdater.newUpdater(h.class, "receivers$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35082d = AtomicLongFieldUpdater.newUpdater(h.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35083e = AtomicLongFieldUpdater.newUpdater(h.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35084f = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater E = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater F = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "closeHandler$volatile");

    public h(int i4) {
        this.f35085a = i4;
        if (i4 < 0) {
            throw new IllegalArgumentException(f0.n("Invalid channel capacity: ", i4, ", should be >=0").toString());
        }
        p pVar = j.f35087a;
        this.bufferEnd$volatile = i4 != 0 ? i4 != Integer.MAX_VALUE ? i4 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f35082d.get(this);
        p pVar2 = new p(0L, null, this, 3);
        this.sendSegment$volatile = pVar2;
        this.receiveSegment$volatile = pVar2;
        if (z()) {
            pVar2 = j.f35087a;
            kotlin.jvm.internal.m.d(pVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = pVar2;
        this._closeCause$volatile = j.f35104s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object C(h hVar, cg.c cVar) {
        f fVar;
        p pVar;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i4 = fVar.f35076c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                fVar.f35076c = i4 - Integer.MIN_VALUE;
            } else {
                fVar = new f(hVar, cVar);
            }
        } else {
            fVar = new f(hVar, cVar);
        }
        f fVar2 = fVar;
        Object obj = fVar2.f35074a;
        bg.a aVar = bg.a.f2840a;
        int i10 = fVar2.f35076c;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return ((o) obj).f35109a;
        }
        n5.y(obj);
        p pVar2 = (p) C.get(hVar);
        while (!hVar.w()) {
            long andIncrement = f35081c.getAndIncrement(hVar);
            long j = j.f35088b;
            long j10 = andIncrement / j;
            int i11 = (int) (andIncrement % j);
            if (pVar2.f37551c != j10) {
                p pVarO = hVar.o(j10, pVar2);
                if (pVarO == null) {
                    continue;
                } else {
                    pVar = pVarO;
                }
            } else {
                pVar = pVar2;
            }
            h hVar2 = hVar;
            Object objH = hVar2.H(pVar, i11, andIncrement, null);
            if (objH == j.f35098m) {
                throw new IllegalStateException("unexpected");
            }
            if (objH != j.f35100o) {
                if (objH != j.f35099n) {
                    pVar.a();
                    return objH;
                }
                fVar2.f35076c = 1;
                Object objD = hVar2.D(pVar, i11, andIncrement, fVar2);
                return objD == aVar ? aVar : objD;
            }
            if (andIncrement < hVar2.t()) {
                pVar.a();
            }
            hVar = hVar2;
            pVar2 = pVar;
        }
        return new m(hVar.p());
    }

    public static final p c(h hVar, long j, p pVar) {
        Object objB;
        h hVar2;
        p pVar2 = j.f35087a;
        i iVar = i.f35086a;
        loop0: while (true) {
            objB = zg.b.b(pVar, j, iVar);
            if (!zg.b.e(objB)) {
                zg.r rVarC = zg.b.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35084f;
                    zg.r rVar = (zg.r) atomicReferenceFieldUpdater.get(hVar);
                    if (rVar.f37551c >= rVarC.f37551c) {
                        break loop0;
                    }
                    if (!rVarC.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, rVar, rVarC)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(hVar) == rVar);
                    if (rVarC.f()) {
                        rVarC.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = zg.b.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35081c;
        if (zE) {
            hVar.x();
            if (pVar.f37551c * ((long) j.f35088b) < atomicLongFieldUpdater.get(hVar)) {
                pVar.a();
                return null;
            }
        } else {
            p pVar3 = (p) zg.b.c(objB);
            long j10 = pVar3.f37551c;
            if (j10 <= j) {
                return pVar3;
            }
            long j11 = ((long) j.f35088b) * j10;
            while (true) {
                long j12 = f35080b.get(hVar);
                long j13 = 1152921504606846975L & j12;
                if (j13 >= j11) {
                    hVar2 = hVar;
                    break;
                }
                hVar2 = hVar;
                if (f35080b.compareAndSet(hVar2, j12, (((long) ((int) (j12 >> 60))) << 60) + j13)) {
                    break;
                }
                hVar = hVar2;
            }
            if (j10 * ((long) j.f35088b) < atomicLongFieldUpdater.get(hVar2)) {
                pVar3.a();
            }
        }
        return null;
    }

    public static final void d(h hVar, Object obj, ug.m mVar) {
        mVar.resumeWith(n5.i(hVar.s()));
    }

    public static final int h(h hVar, p pVar, int i4, Object obj, long j, Object obj2, boolean z2) {
        pVar.n(i4, obj);
        if (z2) {
            return hVar.I(pVar, i4, obj, j, obj2, z2);
        }
        Object objL = pVar.l(i4);
        if (objL == null) {
            if (hVar.i(j)) {
                if (pVar.k(i4, null, j.f35090d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (pVar.k(i4, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof l2) {
            pVar.n(i4, null);
            if (hVar.F(objL, obj)) {
                pVar.o(i4, j.f35095i);
                return 0;
            }
            ea.r rVar = j.f35096k;
            if (pVar.f35111f.getAndSet((i4 * 2) + 1, rVar) == rVar) {
                return 5;
            }
            pVar.m(i4, true);
            return 5;
        }
        return hVar.I(pVar, i4, obj, j, obj2, z2);
    }

    public static void u(h hVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35083e;
        if ((atomicLongFieldUpdater.addAndGet(hVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(hVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void A(long j, p pVar) {
        p pVar2;
        p pVar3;
        while (pVar.f37551c < j && (pVar3 = (p) pVar.c()) != null) {
            pVar = pVar3;
        }
        while (true) {
            if (!pVar.d() || (pVar2 = (p) pVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = D;
                    zg.r rVar = (zg.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f37551c >= pVar.f37551c) {
                        return;
                    }
                    if (!pVar.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, pVar)) {
                            if (rVar.f()) {
                                rVar.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (pVar.f()) {
                        pVar.e();
                    }
                }
            } else {
                pVar = pVar2;
            }
        }
    }

    public final Object B(ag.c cVar, Object obj) {
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        mVar.resumeWith(n5.i(s()));
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object D(p pVar, int i4, long j, cg.c cVar) {
        g gVar;
        p pVar2;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f35079c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f35079c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objR = gVar.f35077a;
        bg.a aVar = bg.a.f2840a;
        int i11 = gVar.f35079c;
        if (i11 == 0) {
            n5.y(objR);
            gVar.f35079c = 1;
            ug.m mVarV = e0.v(hj.l(gVar));
            try {
                v vVar = new v(mVarV);
                Object objH = H(pVar, i4, j, vVar);
                if (objH == j.f35098m) {
                    vVar.a(pVar, i4);
                } else if (objH == j.f35100o) {
                    if (j < t()) {
                        pVar.a();
                    }
                    p pVar3 = (p) C.get(this);
                    while (true) {
                        if (w()) {
                            mVarV.resumeWith(new o(new m(p())));
                            break;
                        }
                        long andIncrement = f35081c.getAndIncrement(this);
                        long j10 = j.f35088b;
                        long j11 = andIncrement / j10;
                        int i12 = (int) (andIncrement % j10);
                        if (pVar3.f37551c != j11) {
                            p pVarO = o(j11, pVar3);
                            if (pVarO != null) {
                                pVar2 = pVarO;
                            }
                        } else {
                            pVar2 = pVar3;
                        }
                        Object objH2 = H(pVar2, i12, andIncrement, vVar);
                        p pVar4 = pVar2;
                        if (objH2 == j.f35098m) {
                            vVar.a(pVar4, i12);
                            break;
                        }
                        if (objH2 != j.f35100o) {
                            if (objH2 == j.f35099n) {
                                throw new IllegalStateException("unexpected");
                            }
                            pVar4.a();
                            mVarV.c(new o(objH2), null);
                            break;
                        }
                        if (andIncrement < t()) {
                            pVar4.a();
                        }
                        pVar3 = pVar4;
                    }
                } else {
                    pVar.a();
                    mVarV.c(new o(objH), null);
                }
                objR = mVarV.r();
                bg.a aVar2 = bg.a.f2840a;
                if (objR == aVar) {
                    return aVar;
                }
            } catch (Throwable th2) {
                mVarV.z();
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objR);
        }
        return ((o) objR).f35109a;
    }

    public final void E(l2 l2Var, boolean z2) {
        if (l2Var instanceof ug.l) {
            ((ag.c) l2Var).resumeWith(n5.i(z2 ? r() : s()));
            return;
        }
        if (l2Var instanceof v) {
            ((v) l2Var).f35116a.resumeWith(new o(new m(p())));
            return;
        }
        if (!(l2Var instanceof c)) {
            if (l2Var instanceof ch.f) {
                ((ch.e) ((ch.f) l2Var)).h(this, j.f35097l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + l2Var).toString());
            }
        }
        c cVar = (c) l2Var;
        ug.m mVar = cVar.f35070b;
        kotlin.jvm.internal.m.c(mVar);
        cVar.f35070b = null;
        cVar.f35069a = j.f35097l;
        Throwable thP = cVar.f35071c.p();
        if (thP == null) {
            mVar.resumeWith(Boolean.FALSE);
        } else {
            mVar.resumeWith(n5.i(thP));
        }
    }

    public final boolean F(Object obj, Object obj2) {
        if (obj instanceof ch.f) {
            return ((ch.e) ((ch.f) obj)).h(this, obj2) == 0;
        }
        if (obj instanceof v) {
            return j.a(((v) obj).f35116a, new o(obj2), null);
        }
        if (!(obj instanceof c)) {
            if (obj instanceof ug.l) {
                return j.a((ug.l) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        c cVar = (c) obj;
        ug.m mVar = cVar.f35070b;
        kotlin.jvm.internal.m.c(mVar);
        cVar.f35070b = null;
        cVar.f35069a = obj2;
        Boolean bool = Boolean.TRUE;
        cVar.f35071c.getClass();
        return j.a(mVar, bool, null);
    }

    public final boolean G(Object obj, p pVar, int i4) {
        ch.h hVar;
        boolean z2 = obj instanceof ug.l;
        vf.r rVar = vf.r.f34459a;
        if (z2) {
            return j.a((ug.l) obj, rVar, null);
        }
        if (!(obj instanceof ch.f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iH = ((ch.e) obj).h(this, rVar);
        if (iH == 0) {
            hVar = ch.h.f5493a;
        } else if (iH == 1) {
            hVar = ch.h.f5494b;
        } else if (iH == 2) {
            hVar = ch.h.f5495c;
        } else {
            if (iH != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iH).toString());
            }
            hVar = ch.h.f5496d;
        }
        if (hVar == ch.h.f5494b) {
            pVar.n(i4, null);
        }
        return hVar == ch.h.f5493a;
    }

    public final Object H(p pVar, int i4, long j, Object obj) {
        Object objL = pVar.l(i4);
        AtomicReferenceArray atomicReferenceArray = pVar.f35111f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35080b;
        if (objL == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return j.f35099n;
                }
                if (pVar.k(i4, objL, obj)) {
                    n();
                    return j.f35098m;
                }
            }
        } else if (objL == j.f35090d && pVar.k(i4, objL, j.f35095i)) {
            n();
            Object obj2 = atomicReferenceArray.get(i4 * 2);
            pVar.n(i4, null);
            return obj2;
        }
        while (true) {
            Object objL2 = pVar.l(i4);
            if (objL2 == null || objL2 == j.f35091e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (pVar.k(i4, objL2, j.f35094h)) {
                        n();
                        return j.f35100o;
                    }
                } else {
                    if (obj == null) {
                        return j.f35099n;
                    }
                    if (pVar.k(i4, objL2, obj)) {
                        n();
                        return j.f35098m;
                    }
                }
            } else if (objL2 != j.f35090d) {
                ea.r rVar = j.j;
                if (objL2 == rVar) {
                    return j.f35100o;
                }
                if (objL2 == j.f35094h) {
                    return j.f35100o;
                }
                if (objL2 == j.f35097l) {
                    n();
                    return j.f35100o;
                }
                if (objL2 != j.f35093g && pVar.k(i4, objL2, j.f35092f)) {
                    boolean z2 = objL2 instanceof y;
                    if (z2) {
                        objL2 = ((y) objL2).f35117a;
                    }
                    if (G(objL2, pVar, i4)) {
                        pVar.o(i4, j.f35095i);
                        n();
                        Object obj3 = atomicReferenceArray.get(i4 * 2);
                        pVar.n(i4, null);
                        return obj3;
                    }
                    pVar.o(i4, rVar);
                    pVar.i();
                    if (z2) {
                        n();
                    }
                    return j.f35100o;
                }
            } else if (pVar.k(i4, objL2, j.f35095i)) {
                n();
                Object obj4 = atomicReferenceArray.get(i4 * 2);
                pVar.n(i4, null);
                return obj4;
            }
        }
    }

    public final int I(p pVar, int i4, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object objL = pVar.l(i4);
            if (objL == null) {
                if (!i(j) || z2) {
                    if (z2) {
                        if (pVar.k(i4, null, j.j)) {
                            pVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (pVar.k(i4, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (pVar.k(i4, null, j.f35090d)) {
                    break;
                }
            } else {
                if (objL != j.f35091e) {
                    ea.r rVar = j.f35096k;
                    if (objL == rVar) {
                        pVar.n(i4, null);
                        return 5;
                    }
                    if (objL == j.f35094h) {
                        pVar.n(i4, null);
                        return 5;
                    }
                    if (objL == j.f35097l) {
                        pVar.n(i4, null);
                        x();
                        return 4;
                    }
                    pVar.n(i4, null);
                    if (objL instanceof y) {
                        objL = ((y) objL).f35117a;
                    }
                    if (F(objL, obj)) {
                        pVar.o(i4, j.f35095i);
                        return 0;
                    }
                    if (pVar.f35111f.getAndSet((i4 * 2) + 1, rVar) != rVar) {
                        pVar.m(i4, true);
                    }
                    return 5;
                }
                if (pVar.k(i4, objL, j.f35090d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void J(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        h hVar = this;
        if (hVar.z()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f35082d;
            if (atomicLongFieldUpdater.get(hVar) > j) {
                break;
            } else {
                hVar = this;
            }
        }
        int i4 = j.f35089c;
        int i10 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35083e;
            if (i10 < i4) {
                long j10 = atomicLongFieldUpdater.get(hVar);
                if (j10 == (4611686018427387903L & atomicLongFieldUpdater2.get(hVar)) && j10 == atomicLongFieldUpdater.get(hVar)) {
                    return;
                } else {
                    i10++;
                }
            } else {
                while (true) {
                    long j11 = atomicLongFieldUpdater2.get(hVar);
                    if (atomicLongFieldUpdater2.compareAndSet(hVar, j11, (j11 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        hVar = this;
                    }
                }
                while (true) {
                    long j12 = atomicLongFieldUpdater.get(hVar);
                    long j13 = atomicLongFieldUpdater2.get(hVar);
                    long j14 = j13 & 4611686018427387903L;
                    boolean z2 = (j13 & 4611686018427387904L) != 0;
                    if (j12 == j14 && j12 == atomicLongFieldUpdater.get(hVar)) {
                        break;
                    }
                    if (z2) {
                        hVar = this;
                    } else {
                        hVar = this;
                        atomicLongFieldUpdater2.compareAndSet(hVar, j13, 4611686018427387904L + j14);
                    }
                }
                while (true) {
                    long j15 = atomicLongFieldUpdater2.get(hVar);
                    if (atomicLongFieldUpdater2.compareAndSet(hVar, j15, j15 & 4611686018427387903L)) {
                        return;
                    } else {
                        hVar = this;
                    }
                }
            }
        }
    }

    @Override // wg.w
    public final Object a(ag.c cVar) {
        p pVar;
        Throwable th2;
        p pVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        p pVar3 = (p) atomicReferenceFieldUpdater.get(this);
        while (!w()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35081c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = j.f35088b;
            long j10 = andIncrement / j;
            int i4 = (int) (andIncrement % j);
            if (pVar3.f37551c != j10) {
                p pVarO = o(j10, pVar3);
                if (pVarO == null) {
                    continue;
                } else {
                    pVar = pVarO;
                }
            } else {
                pVar = pVar3;
            }
            Object objH = H(pVar, i4, andIncrement, null);
            ea.r rVar = j.f35098m;
            if (objH == rVar) {
                throw new IllegalStateException("unexpected");
            }
            ea.r rVar2 = j.f35100o;
            if (objH == rVar2) {
                if (andIncrement < t()) {
                    pVar.a();
                }
                pVar3 = pVar;
            } else {
                if (objH != j.f35099n) {
                    pVar.a();
                    return objH;
                }
                ug.m mVarV = e0.v(hj.l(cVar));
                h hVar = this;
                try {
                    Object objH2 = hVar.H(pVar, i4, andIncrement, mVarV);
                    if (objH2 != rVar) {
                        if (objH2 == rVar2) {
                            if (andIncrement < t()) {
                                pVar.a();
                            }
                            p pVar4 = (p) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (w()) {
                                    mVarV.resumeWith(n5.i(r()));
                                    break;
                                }
                                ug.m mVar = mVarV;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j11 = j.f35088b;
                                    long j12 = andIncrement2 / j11;
                                    int i10 = (int) (andIncrement2 % j11);
                                    if (pVar4.f37551c != j12) {
                                        try {
                                            p pVarO2 = o(j12, pVar4);
                                            if (pVarO2 == null) {
                                                mVarV = mVar;
                                            } else {
                                                pVar2 = pVarO2;
                                            }
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            mVarV = mVar;
                                            mVarV.z();
                                            throw th2;
                                        }
                                    } else {
                                        pVar2 = pVar4;
                                    }
                                    objH2 = hVar.H(pVar2, i10, andIncrement2, mVar);
                                    p pVar5 = pVar2;
                                    mVarV = mVar;
                                    if (objH2 == j.f35098m) {
                                        mVarV.a(pVar5, i10);
                                        break;
                                    }
                                    if (objH2 == j.f35100o) {
                                        if (andIncrement2 < t()) {
                                            pVar5.a();
                                        }
                                        hVar = this;
                                        pVar4 = pVar5;
                                    } else {
                                        if (objH2 == j.f35099n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        pVar5.a();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    mVarV = mVar;
                                    th2 = th;
                                    mVarV.z();
                                    throw th2;
                                }
                            }
                        } else {
                            pVar.a();
                        }
                        mVarV.c(objH2, null);
                        break;
                    }
                    mVarV.a(pVar, i4);
                    Object objR = mVarV.r();
                    bg.a aVar = bg.a.f2840a;
                    return objR;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        Throwable thR = r();
        int i11 = zg.s.f37552a;
        throw thR;
    }

    @Override // wg.w
    public final Object b() {
        p pVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35081c;
        long j = atomicLongFieldUpdater.get(this);
        long j10 = f35080b.get(this);
        if (v(true, j10)) {
            return new m(p());
        }
        long j11 = j10 & 1152921504606846975L;
        n nVar = o.f35108b;
        if (j >= j11) {
            return nVar;
        }
        Object obj = j.f35096k;
        p pVar2 = (p) C.get(this);
        while (!w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = j.f35088b;
            long j13 = andIncrement / j12;
            int i4 = (int) (andIncrement % j12);
            if (pVar2.f37551c != j13) {
                p pVarO = o(j13, pVar2);
                if (pVarO == null) {
                    continue;
                } else {
                    pVar = pVarO;
                }
            } else {
                pVar = pVar2;
            }
            Object objH = H(pVar, i4, andIncrement, obj);
            p pVar3 = pVar;
            if (objH == j.f35098m) {
                l2 l2Var = obj instanceof l2 ? (l2) obj : null;
                if (l2Var != null) {
                    l2Var.a(pVar3, i4);
                }
                J(andIncrement);
                pVar3.i();
                return nVar;
            }
            if (objH != j.f35100o) {
                if (objH == j.f35099n) {
                    throw new IllegalStateException("unexpected");
                }
                pVar3.a();
                return objH;
            }
            if (andIncrement < t()) {
                pVar3.a();
            }
            pVar2 = pVar3;
        }
        return new m(p());
    }

    @Override // wg.w
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        k(cancellationException, true);
    }

    @Override // wg.w
    public final Object e(kk kkVar) {
        return C(this, kkVar);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // wg.x
    public Object f(Object obj) {
        int iH;
        vf.r rVar;
        l2 l2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35080b;
        long j = atomicLongFieldUpdater.get(this);
        boolean z2 = false;
        long j10 = 1152921504606846975L;
        boolean z8 = v(false, j) ? false : !i(j & 1152921504606846975L);
        n nVar = o.f35108b;
        if (z8) {
            return nVar;
        }
        Object obj2 = j.j;
        p pVar = (p) f35084f.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = andIncrement & j10;
            boolean zV = v(z2, andIncrement);
            int i4 = j.f35088b;
            long j12 = i4;
            long j13 = j11 / j12;
            int i10 = (int) (j11 % j12);
            if (pVar.f37551c == j13) {
                iH = h(this, pVar, i10, obj, j11, obj2, zV);
                rVar = vf.r.f34459a;
                if (iH != 0) {
                    pVar.a();
                    return rVar;
                }
                if (iH != 1) {
                    return rVar;
                }
                if (iH != 2) {
                    if (zV) {
                        pVar.i();
                        return new m(s());
                    }
                    if (obj2 instanceof l2) {
                        l2Var = (l2) obj2;
                    } else {
                        l2Var = null;
                    }
                    if (l2Var != null) {
                        l2Var.a(pVar, i10 + i4);
                    }
                    pVar.i();
                    return nVar;
                }
                if (iH != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iH != 4) {
                    if (j11 < f35081c.get(this)) {
                        pVar.a();
                    }
                    return new m(s());
                }
                if (iH == 5) {
                    pVar.a();
                }
                z2 = false;
            } else {
                p pVarC = c(this, j13, pVar);
                if (pVarC != null) {
                    pVar = pVarC;
                    iH = h(this, pVar, i10, obj, j11, obj2, zV);
                    rVar = vf.r.f34459a;
                    if (iH != 0) {
                        pVar.a();
                        return rVar;
                    }
                    if (iH != 1) {
                        return rVar;
                    }
                    if (iH != 2) {
                        if (zV) {
                            pVar.i();
                            return new m(s());
                        }
                        if (obj2 instanceof l2) {
                            l2Var = (l2) obj2;
                        } else {
                            l2Var = null;
                        }
                        if (l2Var != null) {
                            l2Var.a(pVar, i10 + i4);
                        }
                        pVar.i();
                        return nVar;
                    }
                    if (iH != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iH != 4) {
                        if (j11 < f35081c.get(this)) {
                            pVar.a();
                        }
                        return new m(s());
                    }
                    if (iH == 5) {
                        pVar.a();
                    }
                    z2 = false;
                } else {
                    if (zV) {
                        return new m(s());
                    }
                    z2 = false;
                }
            }
            j10 = 1152921504606846975L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173 A[RETURN] */
    @Override // wg.x
    public Object g(ag.c cVar, Object obj) throws Throwable {
        vf.r rVar;
        Object objR;
        bg.a aVar;
        Object obj2;
        h hVar;
        p pVar;
        boolean z2;
        h hVar2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35084f;
        p pVar2 = (p) atomicReferenceFieldUpdater.get(hVar2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35080b;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(hVar2);
            long j = andIncrement & 1152921504606846975L;
            boolean zV = hVar2.v(false, andIncrement);
            int i4 = j.f35088b;
            long j10 = i4;
            long j11 = j / j10;
            int i10 = (int) (j % j10);
            long j12 = pVar2.f37551c;
            rVar = vf.r.f34459a;
            if (j12 != j11) {
                p pVarC = c(hVar2, j11, pVar2);
                if (pVarC != null) {
                    pVar2 = pVarC;
                } else if (zV) {
                    Object objB = B(cVar, obj);
                    if (objB != bg.a.f2840a) {
                        break;
                    }
                    return objB;
                }
            }
            int iH = h(hVar2, pVar2, i10, obj, j, null, zV);
            if (iH == 0) {
                pVar2.a();
                return rVar;
            }
            if (iH == 1) {
                break;
            }
            if (iH != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35081c;
                if (iH == 3) {
                    ug.m mVarV = e0.v(hj.l(cVar));
                    Object obj3 = obj;
                    try {
                        int iH2 = h(hVar2, pVar2, i10, obj3, j, mVarV, false);
                        try {
                            if (iH2 != 0) {
                                if (iH2 == 1) {
                                    mVarV.resumeWith(rVar);
                                } else if (iH2 != 2) {
                                    if (iH2 != 4) {
                                        String str = "unexpected";
                                        if (iH2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        pVar2.a();
                                        p pVar3 = (p) atomicReferenceFieldUpdater.get(hVar2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(hVar2);
                                            long j13 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = hVar2.v(false, andIncrement2);
                                            int i11 = j.f35088b;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j14 = i11;
                                            str = str;
                                            long j15 = j13 / j14;
                                            int i12 = (int) (j13 % j14);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (pVar3.f37551c != j15) {
                                                p pVarC2 = c(hVar2, j15, pVar3);
                                                if (pVarC2 != null) {
                                                    z2 = zV2;
                                                    pVar = pVarC2;
                                                } else if (zV2) {
                                                    d(hVar2, obj3, mVarV);
                                                    break;
                                                }
                                            } else {
                                                pVar = pVar3;
                                                z2 = zV2;
                                            }
                                            int iH3 = h(hVar2, pVar, i12, obj3, j13, mVarV, z2);
                                            Object obj4 = obj3;
                                            hVar = hVar2;
                                            p pVar4 = pVar;
                                            obj2 = obj4;
                                            if (iH3 == 0) {
                                                pVar4.a();
                                            } else if (iH3 != 1) {
                                                if (iH3 == 2) {
                                                    if (!z2) {
                                                        mVarV.a(pVar4, i12 + i11);
                                                        break;
                                                    }
                                                    pVar4.i();
                                                } else {
                                                    if (iH3 == 3) {
                                                        throw new IllegalStateException(str);
                                                    }
                                                    if (iH3 != 4) {
                                                        if (iH3 == 5) {
                                                            pVar4.a();
                                                        }
                                                        pVar3 = pVar4;
                                                        hVar2 = hVar;
                                                        obj3 = obj2;
                                                    } else if (j13 < atomicLongFieldUpdater2.get(hVar)) {
                                                        pVar4.a();
                                                    }
                                                }
                                            }
                                        }
                                        mVarV.z();
                                        throw th;
                                    }
                                    obj2 = obj3;
                                    hVar = hVar2;
                                    if (j < atomicLongFieldUpdater2.get(hVar)) {
                                        pVar2.a();
                                    }
                                    d(hVar, obj2, mVarV);
                                    break;
                                } else {
                                    mVarV.a(pVar2, i10 + i4);
                                }
                                objR = mVarV.r();
                                aVar = bg.a.f2840a;
                                if (objR != aVar) {
                                    objR = rVar;
                                }
                                if (objR == aVar) {
                                    return objR;
                                }
                            } else {
                                pVar2.a();
                            }
                            mVarV.resumeWith(rVar);
                            objR = mVarV.r();
                            aVar = bg.a.f2840a;
                            if (objR != aVar) {
                                objR = rVar;
                            }
                            if (objR == aVar) {
                                return objR;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    if (iH == 4) {
                        if (j < atomicLongFieldUpdater2.get(hVar2)) {
                            pVar2.a();
                        }
                        Object objB2 = B(cVar, obj);
                        if (objB2 != bg.a.f2840a) {
                            break;
                        }
                        return objB2;
                    }
                    if (iH == 5) {
                        pVar2.a();
                    }
                }
            } else if (zV) {
                pVar2.i();
                Object objB3 = B(cVar, obj);
                if (objB3 == bg.a.f2840a) {
                    return objB3;
                }
            }
            return rVar;
        }
        return rVar;
    }

    public final boolean i(long j) {
        return j < f35082d.get(this) || j < f35081c.get(this) + ((long) this.f35085a);
    }

    @Override // wg.w
    public final c iterator() {
        return new c(this);
    }

    public final boolean j(Throwable th2) {
        return k(th2, false);
    }

    public final boolean k(Throwable th2, boolean z2) {
        h hVar;
        boolean z8;
        long j;
        long j10;
        long j11;
        Object obj;
        long j12;
        long j13;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f35080b;
        if (!z2) {
            hVar = this;
            break;
        }
        do {
            j13 = atomicLongFieldUpdater.get(this);
            if (((int) (j13 >> 60)) != 0) {
                hVar = this;
                break;
            }
            p pVar = j.f35087a;
            hVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(hVar, j13, (j13 & 1152921504606846975L) + (((long) 1) << 60)));
        ea.r rVar = j.f35104s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = E;
            if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, th2)) {
                z8 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != rVar) {
                z8 = false;
                break;
            }
        }
        if (z2) {
            do {
                j12 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(hVar, j12, (((long) 3) << 60) + (j12 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j >> 60);
                if (i4 == 0) {
                    j10 = j & 1152921504606846975L;
                    j11 = 2;
                } else {
                    if (i4 != 1) {
                        break;
                    }
                    j10 = j & 1152921504606846975L;
                    j11 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(hVar, j, (j11 << 60) + j10));
        }
        x();
        if (z8) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = F;
                obj = atomicReferenceFieldUpdater2.get(this);
                ea.r rVar2 = obj == null ? j.f35102q : j.f35103r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, rVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                kotlin.jvm.internal.f0.c(1, obj);
                ((kg.c) obj).invoke(p());
                return z8;
            }
        }
        return z8;
    }

    public final p l(long j) {
        Object objF;
        long j10;
        Object obj = D.get(this);
        p pVar = (p) f35084f.get(this);
        if (pVar.f37551c > ((p) obj).f37551c) {
            obj = pVar;
        }
        p pVar2 = (p) C.get(this);
        if (pVar2.f37551c > ((p) obj).f37551c) {
            obj = pVar2;
        }
        zg.c cVar = (zg.c) obj;
        loop0: while (true) {
            cVar.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.c.f37521a;
            Object obj2 = atomicReferenceFieldUpdater.get(cVar);
            ea.r rVar = zg.b.f37514a;
            objF = null;
            if (obj2 == rVar) {
                break;
            }
            zg.c cVar2 = (zg.c) obj2;
            if (cVar2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, rVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(cVar) == null);
            } else {
                cVar = cVar2;
            }
        }
        p pVar3 = (p) cVar;
        if (y()) {
            p pVar4 = pVar3;
            loop2: while (true) {
                int i4 = j.f35088b - 1;
                while (true) {
                    if (-1 < i4) {
                        j10 = (pVar4.f37551c * ((long) j.f35088b)) + ((long) i4);
                        if (j10 >= f35081c.get(this)) {
                            while (true) {
                                Object objL = pVar4.l(i4);
                                if (objL != null && objL != j.f35091e) {
                                    if (objL != j.f35090d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (pVar4.k(i4, objL, j.f35097l)) {
                                    pVar4.i();
                                    break;
                                }
                            }
                            i4--;
                        }
                    } else {
                        pVar4 = (p) ((zg.c) zg.c.f37522b.get(pVar4));
                        if (pVar4 == null) {
                        }
                    }
                    j10 = -1;
                    break;
                }
            }
            if (j10 != -1) {
                m(j10);
            }
        }
        loop5: for (p pVar5 = pVar3; pVar5 != null; pVar5 = (p) ((zg.c) zg.c.f37522b.get(pVar5))) {
            for (int i10 = j.f35088b - 1; -1 < i10; i10--) {
                if ((pVar5.f37551c * ((long) j.f35088b)) + ((long) i10) < j) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = pVar5.l(i10);
                    if (objL2 != null && objL2 != j.f35091e) {
                        if (!(objL2 instanceof y)) {
                            if (!(objL2 instanceof l2)) {
                                break;
                            }
                            if (pVar5.k(i10, objL2, j.f35097l)) {
                                objF = zg.b.f(objF, objL2);
                                pVar5.m(i10, true);
                                break;
                            }
                        } else {
                            if (pVar5.k(i10, objL2, j.f35097l)) {
                                objF = zg.b.f(objF, ((y) objL2).f35117a);
                                pVar5.m(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (pVar5.k(i10, objL2, j.f35097l)) {
                            pVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (!(objF instanceof ArrayList)) {
                E((l2) objF, true);
                return pVar3;
            }
            ArrayList arrayList = (ArrayList) objF;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                E((l2) arrayList.get(size), true);
            }
        }
        return pVar3;
    }

    public final void m(long j) {
        p pVar = (p) C.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35081c;
            long j10 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.f35085a) + j10, f35082d.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j10, 1 + j10)) {
                long j11 = j.f35088b;
                long j12 = j10 / j11;
                int i4 = (int) (j10 % j11);
                if (pVar.f37551c != j12) {
                    p pVarO = o(j12, pVar);
                    if (pVarO != null) {
                        pVar = pVarO;
                    }
                }
                p pVar2 = pVar;
                if (H(pVar2, i4, j10, null) != j.f35100o || j10 < t()) {
                    pVar2.a();
                }
                pVar = pVar2;
            }
        }
    }

    public final void n() {
        Object objB;
        if (z()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = D;
        p pVar = (p) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f35082d.getAndIncrement(this);
            long j = andIncrement / ((long) j.f35088b);
            if (t() <= andIncrement) {
                if (pVar.f37551c < j && pVar.c() != null) {
                    A(j, pVar);
                }
                u(this);
                return;
            }
            if (pVar.f37551c != j) {
                i iVar = i.f35086a;
                while (true) {
                    objB = zg.b.b(pVar, j, iVar);
                    if (!zg.b.e(objB)) {
                        zg.r rVarC = zg.b.c(objB);
                        while (true) {
                            zg.r rVar = (zg.r) atomicReferenceFieldUpdater.get(this);
                            if (rVar.f37551c >= rVarC.f37551c) {
                                break;
                            }
                            if (!rVarC.j()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                                    if (!rVar.f()) {
                                        break;
                                    }
                                    rVar.e();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == rVar);
                            if (rVarC.f()) {
                                rVarC.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                p pVar2 = null;
                if (zg.b.e(objB)) {
                    x();
                    A(j, pVar);
                    u(this);
                } else {
                    p pVar3 = (p) zg.b.c(objB);
                    long j10 = pVar3.f37551c;
                    if (j10 > j) {
                        long j11 = j10 * ((long) j.f35088b);
                        if (f35082d.compareAndSet(this, 1 + andIncrement, j11)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f35083e;
                            if ((atomicLongFieldUpdater.addAndGet(this, j11 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        pVar2 = pVar3;
                    }
                }
                if (pVar2 == null) {
                    continue;
                } else {
                    pVar = pVar2;
                }
            }
            int i4 = (int) (andIncrement % ((long) j.f35088b));
            Object objL = pVar.l(i4);
            boolean z2 = objL instanceof l2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f35081c;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !pVar.k(i4, objL, j.f35093g)) {
                while (true) {
                    Object objL2 = pVar.l(i4);
                    if (objL2 instanceof l2) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (pVar.k(i4, objL2, new y((l2) objL2))) {
                                u(this);
                                return;
                            }
                        } else if (pVar.k(i4, objL2, j.f35093g)) {
                            if (!G(objL2, pVar, i4)) {
                                pVar.o(i4, j.j);
                                pVar.i();
                                break;
                            } else {
                                pVar.o(i4, j.f35090d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == j.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (pVar.k(i4, objL2, j.f35091e)) {
                                u(this);
                                return;
                            }
                        } else if (objL2 == j.f35090d || objL2 == j.f35094h || objL2 == j.f35095i || objL2 == j.f35096k || objL2 == j.f35097l) {
                            u(this);
                            return;
                        } else if (objL2 != j.f35092f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                u(this);
            } else if (G(objL, pVar, i4)) {
                pVar.o(i4, j.f35090d);
                u(this);
                return;
            } else {
                pVar.o(i4, j.j);
                pVar.i();
                u(this);
            }
        }
    }

    public final p o(long j, p pVar) {
        Object objB;
        long j10;
        p pVar2 = j.f35087a;
        i iVar = i.f35086a;
        loop0: while (true) {
            objB = zg.b.b(pVar, j, iVar);
            if (!zg.b.e(objB)) {
                zg.r rVarC = zg.b.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
                    zg.r rVar = (zg.r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f37551c >= rVarC.f37551c) {
                        break loop0;
                    }
                    if (!rVarC.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, rVar, rVarC)) {
                            if (!rVar.f()) {
                                break loop0;
                            }
                            rVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == rVar);
                    if (rVarC.f()) {
                        rVarC.e();
                    }
                }
            } else {
                break;
            }
        }
        if (zg.b.e(objB)) {
            x();
            if (pVar.f37551c * ((long) j.f35088b) < t()) {
                pVar.a();
                return null;
            }
        } else {
            p pVar3 = (p) zg.b.c(objB);
            long j11 = pVar3.f37551c;
            if (!z() && j <= f35082d.get(this) / ((long) j.f35088b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = D;
                    zg.r rVar2 = (zg.r) atomicReferenceFieldUpdater2.get(this);
                    if (rVar2.f37551c >= j11 || !pVar3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, pVar3)) {
                            if (!rVar2.f()) {
                                break loop3;
                            }
                            rVar2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == rVar2);
                    if (pVar3.f()) {
                        pVar3.e();
                    }
                }
            }
            if (j11 <= j) {
                return pVar3;
            }
            long j12 = j11 * ((long) j.f35088b);
            do {
                j10 = f35081c.get(this);
                if (j10 >= j12) {
                    break;
                }
            } while (!f35081c.compareAndSet(this, j10, j12));
            if (j11 * ((long) j.f35088b) < t()) {
                pVar3.a();
            }
        }
        return null;
    }

    public final Throwable p() {
        return (Throwable) E.get(this);
    }

    public final ch.b q() {
        d dVar = d.f35072a;
        kotlin.jvm.internal.f0.c(3, dVar);
        e eVar = e.f35073a;
        kotlin.jvm.internal.f0.c(3, eVar);
        return new y2(this, dVar, eVar, null);
    }

    public final Throwable r() {
        Throwable thP = p();
        return thP == null ? new q("Channel was closed") : thP;
    }

    public final Throwable s() {
        Throwable thP = p();
        return thP == null ? new vy1("Channel was closed") : thP;
    }

    public final long t() {
        return f35080b.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i4 = (int) (f35080b.get(this) >> 60);
        if (i4 == 2) {
            sb2.append("closed,");
        } else if (i4 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f35085a + ',');
        sb2.append("data=[");
        int i10 = 0;
        boolean z2 = true;
        List listF = th.F(C.get(this), f35084f.get(this), D.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((p) obj) != j.f35087a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((p) next).f37551c;
            do {
                Object next2 = it.next();
                long j10 = ((p) next2).f37551c;
                if (j > j10) {
                    next = next2;
                    j = j10;
                }
            } while (it.hasNext());
        }
        p pVar = (p) next;
        long j11 = f35081c.get(this);
        long jT = t();
        loop2: while (true) {
            int i11 = j.f35088b;
            int i12 = i10;
            while (i12 < i11) {
                long j12 = (pVar.f37551c * ((long) j.f35088b)) + ((long) i12);
                if (j12 >= jT && j12 >= j11) {
                    break loop2;
                }
                Object objL = pVar.l(i12);
                boolean z8 = z2;
                Object obj2 = pVar.f35111f.get(i12 * 2);
                if (objL instanceof ug.l) {
                    string = (j12 >= j11 || j12 < jT) ? (j12 >= jT || j12 < j11) ? "cont" : "send" : "receive";
                } else if (objL instanceof ch.f) {
                    string = (j12 >= j11 || j12 < jT) ? (j12 >= jT || j12 < j11) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof v) {
                    string = "receiveCatching";
                } else if (objL instanceof y) {
                    string = "EB(" + objL + ')';
                } else if (kotlin.jvm.internal.m.a(objL, j.f35092f) || kotlin.jvm.internal.m.a(objL, j.f35093g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(j.f35091e) && !objL.equals(j.f35095i) && !objL.equals(j.f35094h) && !objL.equals(j.f35096k) && !objL.equals(j.j) && !objL.equals(j.f35097l)) {
                        string = objL.toString();
                    }
                    i12++;
                    z2 = z8;
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
                i12++;
                z2 = z8;
            }
            boolean z10 = z2;
            pVar = (p) pVar.c();
            if (pVar == null) {
                break;
            }
            z2 = z10;
            i10 = 0;
        }
        if (sg.k.t0(sb2) == ',') {
            kotlin.jvm.internal.m.e(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean v(boolean z2, long j) {
        int i4 = (int) (j >> 60);
        if (i4 != 0 && i4 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35081c;
            if (i4 == 2) {
                l(1152921504606846975L & j);
                if (z2) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
                        p pVarO = (p) atomicReferenceFieldUpdater.get(this);
                        long j10 = atomicLongFieldUpdater.get(this);
                        if (t() <= j10) {
                            break;
                        }
                        long j11 = j.f35088b;
                        long j12 = j10 / j11;
                        if (pVarO.f37551c != j12 && (pVarO = o(j12, pVarO)) == null) {
                            if (((p) atomicReferenceFieldUpdater.get(this)).f37551c < j12) {
                                break;
                            }
                        } else {
                            pVarO.a();
                            int i10 = (int) (j10 % j11);
                            while (true) {
                                Object objL = pVarO.l(i10);
                                if (objL != null && objL != j.f35091e) {
                                    if (objL != j.f35090d && (objL == j.j || objL == j.f35097l || objL == j.f35095i || objL == j.f35094h || (objL != j.f35093g && (objL == j.f35092f || j10 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (pVarO.k(i10, objL, j.f35094h)) {
                                    n();
                                    break;
                                }
                            }
                            f35081c.compareAndSet(this, j10, j10 + 1);
                        }
                    }
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException(l.c.e(i4, "unexpected close status: ").toString());
                }
                p pVarL = l(1152921504606846975L & j);
                Object objF = null;
                loop0: do {
                    for (int i11 = j.f35088b - 1; -1 < i11; i11--) {
                        long j13 = (pVarL.f37551c * ((long) j.f35088b)) + ((long) i11);
                        while (true) {
                            Object objL2 = pVarL.l(i11);
                            if (objL2 == j.f35095i) {
                                break loop0;
                            }
                            if (objL2 != j.f35090d) {
                                if (objL2 != j.f35091e && objL2 != null) {
                                    if (!(objL2 instanceof l2) && !(objL2 instanceof y)) {
                                        ea.r rVar = j.f35093g;
                                        if (objL2 == rVar || objL2 == j.f35092f) {
                                            break loop0;
                                        }
                                        if (objL2 != rVar) {
                                            break;
                                        }
                                    } else {
                                        if (j13 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        l2 l2Var = objL2 instanceof y ? ((y) objL2).f35117a : (l2) objL2;
                                        if (pVarL.k(i11, objL2, j.f35097l)) {
                                            objF = zg.b.f(objF, l2Var);
                                            pVarL.n(i11, null);
                                            pVarL.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (pVarL.k(i11, objL2, j.f35097l)) {
                                        pVarL.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j13 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (pVarL.k(i11, objL2, j.f35097l)) {
                                    pVarL.n(i11, null);
                                    pVarL.i();
                                    break;
                                }
                            }
                        }
                    }
                    pVarL = (p) ((zg.c) zg.c.f37522b.get(pVarL));
                } while (pVarL != null);
                if (objF != null) {
                    if (objF instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objF;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            E((l2) arrayList.get(size), false);
                        }
                    } else {
                        E((l2) objF, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean w() {
        return v(true, f35080b.get(this));
    }

    public final boolean x() {
        return v(false, f35080b.get(this));
    }

    public boolean y() {
        return false;
    }

    public final boolean z() {
        long j = f35082d.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }
}

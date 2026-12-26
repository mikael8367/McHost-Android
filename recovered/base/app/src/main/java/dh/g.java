package dh;

import bf.l2;
import cf.hj;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ug.e0;
import ug.l;
import ug.m;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l2 f20325b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20320c = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20321d = AtomicLongFieldUpdater.newUpdater(g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20322e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f20323f = AtomicLongFieldUpdater.newUpdater(g.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater C = AtomicIntegerFieldUpdater.newUpdater(g.class, "_availablePermits$volatile");

    public g(int i4) {
        this.f20324a = i4;
        if (i4 <= 0) {
            throw new IllegalArgumentException(l.c.e(i4, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "The number of acquired permits should be in 0..").toString());
        }
        j jVar = new j(0L, null, 2);
        this.head$volatile = jVar;
        this.tail$volatile = jVar;
        this._availablePermits$volatile = i4;
        this.f20325b = new l2(this, 2);
    }

    public final Object a(cg.c cVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i4;
        do {
            atomicIntegerFieldUpdater = C;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i4 = this.f20324a;
        } while (andDecrement > i4);
        r rVar = r.f34459a;
        if (andDecrement <= 0) {
            m mVarV = e0.v(hj.l(cVar));
            try {
                if (!b(mVarV)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i4) {
                            if (andDecrement2 > 0) {
                                mVarV.c(rVar, this.f20325b);
                                break;
                            }
                            if (b(mVarV)) {
                                break;
                            }
                        }
                    }
                }
                Object objR = mVarV.r();
                bg.a aVar = bg.a.f2840a;
                if (objR != aVar) {
                    objR = rVar;
                }
                if (objR == aVar) {
                    return objR;
                }
            } catch (Throwable th2) {
                mVarV.z();
                throw th2;
            }
        }
        return rVar;
    }

    public final boolean b(ug.l2 l2Var) {
        Object objB;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20322e;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f20323f.getAndIncrement(this);
        e eVar = e.f20318a;
        long j = andIncrement / ((long) i.f20331f);
        loop0: while (true) {
            objB = zg.b.b(jVar, j, eVar);
            if (!zg.b.e(objB)) {
                zg.r rVarC = zg.b.c(objB);
                while (true) {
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
        j jVar2 = (j) zg.b.c(objB);
        AtomicReferenceArray atomicReferenceArray = jVar2.f20332e;
        int i4 = (int) (andIncrement % ((long) i.f20331f));
        while (!atomicReferenceArray.compareAndSet(i4, null, l2Var)) {
            if (atomicReferenceArray.get(i4) != null) {
                ea.r rVar2 = i.f20327b;
                ea.r rVar3 = i.f20328c;
                while (!atomicReferenceArray.compareAndSet(i4, rVar2, rVar3)) {
                    if (atomicReferenceArray.get(i4) != rVar2) {
                        return false;
                    }
                }
                ((l) l2Var).c(r.f34459a, this.f20325b);
                return true;
            }
        }
        l2Var.a(jVar2, i4);
        return true;
    }

    public final void c() {
        int i4;
        Object objB;
        boolean z2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i10 = this.f20324a;
            if (andIncrement >= i10) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= i10) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, i10));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i10).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f20320c;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f20321d.getAndIncrement(this);
            long j = andIncrement2 / ((long) i.f20331f);
            f fVar = f.f20319a;
            while (true) {
                objB = zg.b.b(jVar, j, fVar);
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
            j jVar2 = (j) zg.b.c(objB);
            AtomicReferenceArray atomicReferenceArray = jVar2.f20332e;
            jVar2.a();
            z2 = false;
            if (jVar2.f37551c <= j) {
                int i11 = (int) (andIncrement2 % ((long) i.f20331f));
                Object andSet = atomicReferenceArray.getAndSet(i11, i.f20327b);
                if (andSet == null) {
                    int i12 = i.f20326a;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            ea.r rVar2 = i.f20327b;
                            ea.r rVar3 = i.f20329d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i11, rVar2, rVar3)) {
                                    z2 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i11) == rVar2);
                            z2 = !z2;
                            break;
                        }
                        if (atomicReferenceArray.get(i11) == i.f20328c) {
                            z2 = true;
                            break;
                        }
                        i13++;
                    }
                } else if (andSet != i.f20330e) {
                    boolean z8 = andSet instanceof l;
                    r rVar4 = r.f34459a;
                    if (z8) {
                        l lVar = (l) andSet;
                        ea.r rVarD = lVar.d(rVar4, this.f20325b);
                        if (rVarD != null) {
                            lVar.i(rVarD);
                            z2 = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof ch.f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((ch.e) ((ch.f) andSet)).h(this, rVar4) == 0) {
                            z2 = true;
                            break;
                            break;
                        }
                    }
                }
            }
        } while (!z2);
    }
}

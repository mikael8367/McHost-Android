package v;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends x0.n implements s1.x {
    public r0 J;
    public i1 K;
    public boolean L;
    public j M;
    public q1.r O;
    public q1.r P;
    public c1.d Q;
    public boolean R;
    public boolean T;
    public final b2 U;
    public final n1.g N = new n1.g(1);
    public long S = 0;

    public l(r0 r0Var, i1 i1Var, boolean z2, j jVar) {
        this.J = r0Var;
        this.K = i1Var;
        this.L = z2;
        this.M = jVar;
        this.U = new b2((t.h) ((oj.a) this.M).f28842b);
    }

    public static final float z0(l lVar) {
        c1.d dVar;
        int iCompare;
        if (m2.k.a(lVar.S, 0L)) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        n0.f fVar = lVar.N.f28304a;
        int i4 = fVar.f28283c;
        if (i4 > 0) {
            int i10 = i4 - 1;
            Object[] objArr = fVar.f28281a;
            dVar = null;
            do {
                c1.d dVar2 = (c1.d) ((k) objArr[i10]).f33748a.invoke();
                if (dVar2 != null) {
                    long jA = kb.a2.a(dVar2.d(), dVar2.c());
                    long jK = cf.e1.K(lVar.S);
                    int iOrdinal = lVar.J.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(c1.f.b(jA), c1.f.b(jK));
                    } else {
                        if (iOrdinal != 1) {
                            throw new bb.m(false);
                        }
                        iCompare = Float.compare(c1.f.d(jA), c1.f.d(jK));
                    }
                    if (iCompare > 0) {
                        if (dVar != null) {
                            break;
                        }
                        dVar = dVar2;
                        break;
                    }
                    dVar = dVar2;
                    i10--;
                } else {
                    i10--;
                }
            } while (i10 >= 0);
        } else {
            dVar = null;
        }
        if (dVar == null) {
            c1.d dVarA0 = lVar.R ? lVar.A0() : null;
            if (dVarA0 == null) {
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            dVar = dVarA0;
        }
        long jK2 = cf.e1.K(lVar.S);
        int iOrdinal2 = lVar.J.ordinal();
        if (iOrdinal2 == 0) {
            j jVar = lVar.M;
            float f10 = dVar.f2943b;
            return ((oj.a) jVar).d(f10, dVar.f2945d - f10, c1.f.b(jK2));
        }
        if (iOrdinal2 != 1) {
            throw new bb.m(false);
        }
        j jVar2 = lVar.M;
        float f11 = dVar.f2942a;
        return ((oj.a) jVar2).d(f11, dVar.f2944c - f11, c1.f.d(jK2));
    }

    public final c1.d A0() {
        q1.r rVar;
        q1.r rVar2 = this.O;
        if (rVar2 != null) {
            if (!rVar2.i()) {
                rVar2 = null;
            }
            if (rVar2 != null && (rVar = this.P) != null) {
                if (!rVar.i()) {
                    rVar = null;
                }
                if (rVar != null) {
                    return rVar2.y(rVar, false);
                }
            }
        }
        return null;
    }

    public final boolean B0(c1.d dVar, long j) {
        long jD0 = D0(dVar, j);
        return Math.abs(c1.c.d(jD0)) <= 0.5f && Math.abs(c1.c.e(jD0)) <= 0.5f;
    }

    public final void C0() {
        if (this.T) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        ug.e0.D(o0(), null, ug.d0.f33525d, new qf.q0(this, (ag.c) null, 12), 1);
    }

    public final long D0(c1.d dVar, long j) {
        long jK = cf.e1.K(j);
        int iOrdinal = this.J.ordinal();
        if (iOrdinal == 0) {
            j jVar = this.M;
            float f10 = dVar.f2943b;
            return d9.a.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ((oj.a) jVar).d(f10, dVar.f2945d - f10, c1.f.b(jK)));
        }
        if (iOrdinal != 1) {
            throw new bb.m(false);
        }
        j jVar2 = this.M;
        float f11 = dVar.f2942a;
        return d9.a.a(((oj.a) jVar2).d(f11, dVar.f2944c - f11, c1.f.d(jK)), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // s1.x
    public final void a0(q1.r rVar) {
        this.O = rVar;
    }

    @Override // s1.x
    public final void m(long j) {
        int iG;
        c1.d dVarA0;
        long j10 = this.S;
        this.S = j;
        int iOrdinal = this.J.ordinal();
        if (iOrdinal == 0) {
            iG = kotlin.jvm.internal.m.g((int) (j & 4294967295L), (int) (4294967295L & j10));
        } else {
            if (iOrdinal != 1) {
                throw new bb.m(false);
            }
            iG = kotlin.jvm.internal.m.g((int) (j >> 32), (int) (j10 >> 32));
        }
        if (iG < 0 && (dVarA0 = A0()) != null) {
            c1.d dVar = this.Q;
            if (dVar == null) {
                dVar = dVarA0;
            }
            if (!this.T && !this.R && B0(dVar, j10) && !B0(dVarA0, j)) {
                this.R = true;
                C0();
            }
            this.Q = dVarA0;
        }
    }
}

package s1;

import com.google.android.gms.internal.ads.c10;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends w0 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final d1.g f31905e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final i1 f31906c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public t f31907d0;

    static {
        d1.g gVarG = d1.h0.g();
        int i4 = d1.u.f19350h;
        gVarG.s(d1.u.f19346d);
        gVarG.z(1.0f);
        gVarG.A(1);
        f31905e0 = gVarG;
    }

    public u(androidx.compose.ui.node.a aVar) {
        super(aVar);
        i1 i1Var = new i1();
        i1Var.f35304d = 0;
        this.f31906c0 = i1Var;
        i1Var.D = this;
        this.f31907d0 = aVar.f1214c != null ? new t(this) : null;
    }

    @Override // q1.g0
    public final q1.q0 B(long j) {
        g0(j);
        androidx.compose.ui.node.a aVar = this.E;
        n0.f fVarU = aVar.u();
        int i4 = fVarU.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarU.f28281a;
            int i10 = 0;
            do {
                ((androidx.compose.ui.node.a) objArr[i10]).T.f31872o.G = 3;
                i10++;
            } while (i10 < i4);
        }
        R0(aVar.L.c(this, aVar.l(), j));
        M0();
        return this;
    }

    @Override // s1.w0
    public final p0 C0() {
        return this.f31907d0;
    }

    @Override // s1.w0
    public final x0.n E0() {
        return this.f31906c0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a A[PHI: r9
      0x013a: PHI (r9v3 s1.s) = (r9v2 s1.s), (r9v4 s1.s), (r9v4 s1.s), (r9v4 s1.s) binds: [B:36:0x0073, B:42:0x00a8, B:44:0x00b1, B:64:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x013f A[LOOP:0: B:35:0x006b->B:91:0x013f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // s1.w0
    public final void I0(d dVar, long j, s sVar, boolean z2, boolean z8) {
        boolean z10;
        boolean z11;
        boolean z12;
        a1 a1Var;
        long j10 = j;
        s sVar2 = sVar;
        int i4 = dVar.f31796a;
        androidx.compose.ui.node.a aVar = this.E;
        switch (i4) {
            case 1:
                z10 = true;
                break;
            default:
                y1.j jVarN = aVar.n();
                boolean z13 = false;
                if (jVarN != null && jVarN.f36424c) {
                    z13 = true;
                }
                z10 = !z13;
                break;
        }
        if (!z10) {
            z11 = z8;
            z12 = false;
        } else if (d9.a.m(j10) && ((a1Var = this.W) == null || !this.I || a1Var.d(j10))) {
            z11 = z8;
            z12 = true;
        } else if (z2) {
            float fV0 = v0(j10, D0());
            if (Float.isInfinite(fV0) || Float.isNaN(fV0)) {
                z11 = z8;
                z12 = false;
            } else {
                z12 = true;
                z11 = false;
            }
        } else {
            z11 = z8;
            z12 = false;
        }
        if (z12) {
            int i10 = sVar2.f31903c;
            n0.f fVarT = aVar.t();
            int i11 = fVarT.f28283c;
            if (i11 > 0) {
                Object[] objArr = fVarT.f28281a;
                int i12 = i11 - 1;
                while (true) {
                    androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i12];
                    if (aVar2.D()) {
                        switch (dVar.f31796a) {
                            case 1:
                                aVar2.v(j10, sVar2, z2, z11);
                                break;
                            default:
                                c10 c10Var = aVar2.S;
                                ((w0) c10Var.f6748d).H0(w0.f31928b0, ((w0) c10Var.f6748d).B0(j10), sVar2, true, z11);
                                sVar2 = sVar;
                                break;
                        }
                        long jA = sVar2.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ((int) (jA & 4294967295L)) == 0) {
                            i12--;
                            if (i12 >= 0) {
                                j10 = j;
                            }
                        } else {
                            x0.n nVarG0 = ((w0) aVar2.S.f6748d).G0(f.s(16));
                            if (nVarG0 != null && nVarG0.I) {
                                x0.n nVar = nVarG0.f35301a;
                                if (!nVar.I) {
                                    throw new IllegalStateException("visitLocalDescendants called on an unattached node");
                                }
                                if ((nVar.f35304d & 16) != 0) {
                                    x0.n nVar2 = nVar.f35306f;
                                    while (true) {
                                        if (nVar2 != null) {
                                            if ((nVar2.f35303c & 16) != 0) {
                                                x0.n F = nVar2;
                                                n0.f fVar = null;
                                                while (true) {
                                                    if (F != null) {
                                                        if (F instanceof f1) {
                                                            if (((f1) F).f0()) {
                                                                sVar2.f31903c = sVar2.f31904d - 1;
                                                            }
                                                        } else if ((F.f35303c & 16) != 0 && (F instanceof n)) {
                                                            x0.n nVar3 = ((n) F).K;
                                                            int i13 = 0;
                                                            F = F;
                                                            fVar = fVar;
                                                            while (nVar3 != null) {
                                                                if ((nVar3.f35303c & 16) != 0) {
                                                                    i13++;
                                                                    fVar = fVar;
                                                                    if (i13 == 1) {
                                                                        F = nVar3;
                                                                    } else {
                                                                        if (fVar == null) {
                                                                            fVar = new n0.f(new x0.n[16]);
                                                                        }
                                                                        if (F != null) {
                                                                            fVar.b(F);
                                                                            F = null;
                                                                        }
                                                                        fVar.b(nVar3);
                                                                    }
                                                                }
                                                                nVar3 = nVar3.f35306f;
                                                                F = F;
                                                                fVar = fVar;
                                                            }
                                                            if (i13 == 1) {
                                                            }
                                                        }
                                                        F = f.f(fVar);
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            }
                                            nVar2 = nVar2.f35306f;
                                        }
                                    }
                                    i12--;
                                    if (i12 >= 0) {
                                        j10 = j;
                                    }
                                }
                            }
                        }
                    } else {
                        i12--;
                        if (i12 >= 0) {
                            j10 = j;
                        }
                    }
                }
            }
            sVar2.f31903c = i10;
        }
    }

    @Override // s1.w0
    public final void O0(d1.s sVar) {
        androidx.compose.ui.node.a aVar = this.E;
        b1 b1VarB = f.B(aVar);
        n0.f fVarT = aVar.t();
        int i4 = fVarT.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVarT.f28281a;
            int i10 = 0;
            do {
                androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr[i10];
                if (aVar2.D()) {
                    aVar2.h(sVar);
                }
                i10++;
            } while (i10 < i4);
        }
        if (((t1.s) b1VarB).getShowLayoutBounds()) {
            x0(sVar, f31905e0);
        }
    }

    @Override // q1.g0
    public final int S(int i4) {
        v vVar = this.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.e((w0) aVar.S.f6748d, aVar.l(), i4);
    }

    @Override // q1.g0
    public final int c(int i4) {
        v vVar = this.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.a((w0) aVar.S.f6748d, aVar.l(), i4);
    }

    @Override // q1.q0
    public final void c0(long j, float f10, kg.c cVar) {
        P0(j, f10, cVar);
        if (this.f31881f) {
            return;
        }
        N0();
        this.E.T.f31872o.p0();
    }

    @Override // s1.o0
    public final int h0(q1.n nVar) {
        t tVar = this.f31907d0;
        if (tVar != null) {
            return tVar.h0(nVar);
        }
        k0 k0Var = this.E.T.f31872o;
        g0 g0Var = k0Var.P;
        if (!k0Var.H) {
            m0 m0Var = k0Var.f31855a0;
            if (m0Var.f31861c == 1) {
                g0Var.f31824f = true;
                if (g0Var.f31820b) {
                    m0Var.f31863e = true;
                    m0Var.f31864f = true;
                }
            } else {
                g0Var.f31825g = true;
            }
        }
        k0Var.g().C = true;
        k0Var.L();
        k0Var.g().C = false;
        Integer num = (Integer) g0Var.f31827i.get(nVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // q1.g0
    public final int m(int i4) {
        v vVar = this.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.b((w0) aVar.S.f6748d, aVar.l(), i4);
    }

    @Override // q1.g0
    public final int r(int i4) {
        v vVar = this.E.M;
        q1.h0 h0VarG = vVar.g();
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) vVar.f31915b;
        return h0VarG.d((w0) aVar.S.f6748d, aVar.l(), i4);
    }

    @Override // s1.w0
    public final void z0() {
        if (this.f31907d0 == null) {
            this.f31907d0 = new t(this);
        }
    }
}

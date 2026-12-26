package s1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import cf.j3;
import cf.j5;
import java.io.File;
import java.util.NoSuchElementException;
import v.o1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31816b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(Object obj, int i4) {
        super(0);
        this.f31815a = i4;
        this.f31816b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x0251 A[PHI: r5
      0x0251: PHI (r5v29 n0.f) = (r5v8 n0.f), (r5v8 n0.f), (r5v31 n0.f) binds: [B:136:0x021b, B:138:0x021f, B:153:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:286:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4 A[Catch: all -> 0x00b4, LOOP:2: B:34:0x007d->B:50:0x00c4, LOOP_END, TryCatch #3 {all -> 0x00b4, blocks: (B:42:0x00ae, B:46:0x00b8, B:52:0x00d1, B:50:0x00c4), top: B:279:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:90:0x014d  */
    /* JADX WARN: Type inference failed for: r0v118, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.a
    public final Object invoke() {
        int i4;
        boolean z2;
        boolean zU;
        boolean z8;
        n0.f fVar;
        boolean z10;
        int i10 = 2;
        boolean z11 = true;
        switch (this.f31815a) {
            case 0:
                m0 m0Var = ((androidx.compose.ui.node.a) this.f31816b).T;
                m0Var.f31872o.R = true;
                j0 j0Var = m0Var.f31873p;
                if (j0Var != null) {
                    j0Var.N = true;
                }
                return vf.r.f34459a;
            case 1:
                k0 k0Var = (k0) this.f31816b;
                m0 m0Var2 = k0Var.f31855a0;
                androidx.compose.ui.node.a aVar = m0Var2.f31859a;
                m0Var2.f31868k = 0;
                n0.f fVarU = m0Var2.f31859a.u();
                int i11 = fVarU.f28283c;
                if (i11 > 0) {
                    Object[] objArr = fVarU.f28281a;
                    int i12 = 0;
                    do {
                        k0 k0Var2 = ((androidx.compose.ui.node.a) objArr[i12]).T.f31872o;
                        k0Var2.C = k0Var2.D;
                        k0Var2.D = Integer.MAX_VALUE;
                        k0Var2.O = false;
                        if (k0Var2.G == 2) {
                            k0Var2.G = 3;
                        }
                        i12++;
                    } while (i12 < i11);
                }
                n0.f fVarU2 = aVar.u();
                int i13 = fVarU2.f28283c;
                if (i13 > 0) {
                    Object[] objArr2 = fVarU2.f28281a;
                    int i14 = 0;
                    do {
                        i4 = 0;
                        ((androidx.compose.ui.node.a) objArr2[i14]).T.f31872o.P.f31822d = false;
                        i14++;
                    } while (i14 < i13);
                } else {
                    i4 = 0;
                }
                k0Var.g().o0().b();
                n0.f fVarU3 = aVar.u();
                int i15 = fVarU3.f28283c;
                if (i15 > 0) {
                    Object[] objArr3 = fVarU3.f28281a;
                    int i16 = i4;
                    do {
                        androidx.compose.ui.node.a aVar2 = (androidx.compose.ui.node.a) objArr3[i16];
                        if (aVar2.T.f31872o.C != aVar2.s()) {
                            aVar.I();
                            aVar.x();
                            if (aVar2.s() == Integer.MAX_VALUE) {
                                aVar2.T.f31872o.l0();
                            }
                        }
                        i16++;
                    } while (i16 < i15);
                }
                n0.f fVarU4 = aVar.u();
                int i17 = fVarU4.f28283c;
                if (i17 > 0) {
                    Object[] objArr4 = fVarU4.f28281a;
                    int i18 = i4;
                    do {
                        g0 g0Var = ((androidx.compose.ui.node.a) objArr4[i18]).T.f31872o.P;
                        g0Var.f31823e = g0Var.f31822d;
                        i18++;
                    } while (i18 < i17);
                }
                return vf.r.f34459a;
            case 2:
                m0 m0Var3 = (m0) this.f31816b;
                m0Var3.a().B(m0Var3.f31874q);
                return vf.r.f34459a;
            case 3:
                w0 w0Var = ((w0) this.f31816b).G;
                if (w0Var != null) {
                    w0Var.J0();
                }
                return vf.r.f34459a;
            case 4:
                ((kg.c) this.f31816b).invoke(w0.X);
                return vf.r.f34459a;
            case 5:
                return androidx.room.p0.c((Context) this.f31816b);
            case 6:
                return Float.valueOf(t.c.l(((ug.c0) this.f31816b).getCoroutineContext()));
            case 7:
                ((t1.o0) this.f31816b).f32628b = null;
                return vf.r.f34459a;
            case 8:
                u.t tVar = (u.t) this.f31816b;
                if (((Boolean) tVar.d(androidx.compose.foundation.gestures.a.f1123c)).booleanValue()) {
                    z2 = true;
                } else {
                    int i19 = u.v.f33174b;
                    ViewParent parent = ((View) f.p(tVar, t1.n0.f32621f)).getParent();
                    while (true) {
                        if (parent == null || !(parent instanceof ViewGroup)) {
                            z2 = false;
                        } else {
                            ViewGroup viewGroup = (ViewGroup) parent;
                            if (!viewGroup.shouldDelayChildPressedState()) {
                                parent = viewGroup.getParent();
                            }
                        }
                    }
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 9:
                ((u.u) this.f31816b).M.invoke();
                return Boolean.TRUE;
            case 10:
                int i20 = 7;
                u.e0 e0Var = (u.e0) this.f31816b;
                b1.h hVar = b1.h.f1827e;
                x0.n nVarF = e0Var.f35301a;
                n0.f fVar2 = null;
                while (nVarF != null) {
                    if (nVarF instanceof b1.o) {
                        b1.o oVar = (b1.o) nVarF;
                        zU = oVar.z0().f1829a ? j3.u(oVar) : j5.n(oVar, i20, hVar);
                        return Boolean.valueOf(zU);
                    }
                    if ((nVarF.f35303c & 1024) == 0 || !(nVarF instanceof n)) {
                        nVarF = f.f(fVar2);
                    } else {
                        int i21 = 0;
                        for (x0.n nVar = ((n) nVarF).K; nVar != null; nVar = nVar.f35306f) {
                            if ((nVar.f35303c & 1024) != 0) {
                                i21++;
                                if (i21 == 1) {
                                    nVarF = nVar;
                                } else {
                                    if (fVar2 == null) {
                                        fVar2 = new n0.f(new x0.n[16]);
                                    }
                                    if (nVarF != null) {
                                        fVar2.b(nVarF);
                                        nVarF = null;
                                    }
                                    fVar2.b(nVar);
                                }
                            }
                        }
                        if (i21 != 1) {
                            nVarF = f.f(fVar2);
                        }
                    }
                    i20 = 7;
                }
                x0.n nVar2 = e0Var.f35301a;
                if (!nVar2.I) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                n0.f fVar3 = new n0.f(new x0.n[16]);
                x0.n nVar3 = nVar2.f35306f;
                if (nVar3 == null) {
                    f.b(fVar3, nVar2);
                } else {
                    fVar3.b(nVar3);
                }
                while (fVar3.k()) {
                    x0.n nVarF2 = (x0.n) fVar3.m(fVar3.f28283c - 1);
                    if ((nVarF2.f35304d & 1024) == 0) {
                        f.b(fVar3, nVarF2);
                    } else {
                        while (nVarF2 != null) {
                            if ((nVarF2.f35303c & 1024) != 0) {
                                n0.f fVar4 = null;
                                while (nVarF2 != null) {
                                    if (nVarF2 instanceof b1.o) {
                                        b1.o oVar2 = (b1.o) nVarF2;
                                        zU = oVar2.z0().f1829a ? j3.u(oVar2) : j5.n(oVar2, 7, hVar);
                                        return Boolean.valueOf(zU);
                                    }
                                    if ((nVarF2.f35303c & 1024) != 0 && (nVarF2 instanceof n)) {
                                        int i22 = 0;
                                        for (x0.n nVar4 = ((n) nVarF2).K; nVar4 != null; nVar4 = nVar4.f35306f) {
                                            if ((nVar4.f35303c & 1024) != 0) {
                                                i22++;
                                                if (i22 == 1) {
                                                    nVarF2 = nVar4;
                                                } else {
                                                    if (fVar4 == null) {
                                                        fVar4 = new n0.f(new x0.n[16]);
                                                    }
                                                    if (nVarF2 != null) {
                                                        fVar4.b(nVarF2);
                                                        nVarF2 = null;
                                                    }
                                                    fVar4.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i22 == 1) {
                                        }
                                    }
                                    nVarF2 = f.f(fVar4);
                                }
                            }
                            nVarF2 = nVarF2.f35306f;
                        }
                    }
                    break;
                }
                zU = false;
                return Boolean.valueOf(zU);
            case 11:
                u0.b bVar = (u0.b) this.f31816b;
                u0.m mVar = bVar.f33199a;
                Object obj = bVar.f33202d;
                if (obj != null) {
                    return mVar.e(bVar, obj);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 12:
                return (Boolean) ((v.k0) this.f31816b).O.invoke();
            case 13:
                vf.r rVar = vf.r.f34459a;
                v.l lVar = (v.l) this.f31816b;
                n1.g gVar = lVar.N;
                while (true) {
                    n0.f fVar5 = gVar.f28304a;
                    if (fVar5.k()) {
                        if (fVar5.j()) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        c1.d dVar = (c1.d) ((v.k) fVar5.f28281a[fVar5.f28283c - 1]).f33748a.invoke();
                        if (dVar == null ? true : lVar.B0(dVar, lVar.S)) {
                            ((v.k) fVar5.m(fVar5.f28283c - 1)).f33749b.resumeWith(rVar);
                        }
                    }
                }
                if (lVar.R) {
                    c1.d dVarA0 = lVar.A0();
                    if (dVarA0 != null && lVar.B0(dVarA0, lVar.S)) {
                        lVar.R = false;
                    }
                }
                lVar.U.f33678e = v.l.z0(lVar);
                return rVar;
            case 14:
                o1 o1Var = ((v.z0) this.f31816b).L;
                if (o1Var.f33786a.a() || ((Boolean) o1Var.f33792g.getValue()).booleanValue()) {
                    z8 = true;
                } else {
                    u.e1 e1Var = o1Var.f33788c;
                    if (e1Var != null ? e1Var.c() : false) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                }
                return Boolean.valueOf(z8);
            case 15:
                f.p((v.h1) this.f31816b, t1.c1.f32534e);
                return vf.r.f34459a;
            case 16:
                break;
            case 17:
                Object obj2 = w3.b0.f34535e;
                File file = (File) this.f31816b;
                synchronized (obj2) {
                    w3.b0.f34534d.remove(file.getAbsolutePath());
                }
                return vf.r.f34459a;
            case 18:
                ((ug.r0) this.f31816b).a();
                return vf.r.f34459a;
            case 19:
                ((kotlin.jvm.internal.n) this.f31816b).invoke();
                return vf.r.f34459a;
            case 20:
                return new w5.c[((xg.g[]) this.f31816b).length];
            case 21:
                return new y6.a((y6.b) this.f31816b);
            default:
                return new z.f0((u0.j) this.f31816b, wf.u.f35061a);
        }
        while (true) {
            v0.w wVar = (v0.w) this.f31816b;
            n0.f fVar6 = wVar.f33989f;
            synchronized (fVar6) {
                try {
                    if (wVar.f33986c) {
                        z10 = z11;
                        fVar = fVar6;
                    } else {
                        wVar.f33986c = z11;
                        try {
                            n0.f fVar7 = wVar.f33989f;
                            int i23 = fVar7.f28283c;
                            if (i23 > 0) {
                                Object[] objArr5 = fVar7.f28281a;
                                int i24 = 0;
                                while (true) {
                                    v0.v vVar = (v0.v) objArr5[i24];
                                    q.q qVar = vVar.f33979g;
                                    kg.c cVar = vVar.f33973a;
                                    Object[] objArr6 = qVar.f30110b;
                                    long[] jArr = qVar.f30109a;
                                    int length = jArr.length - i10;
                                    if (length >= 0) {
                                        int i25 = 0;
                                        while (true) {
                                            long j = jArr[i25];
                                            z10 = z11;
                                            fVar = fVar6;
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i26 = 8;
                                                int i27 = 8 - ((~(i25 - length)) >>> 31);
                                                int i28 = 0;
                                                while (i28 < i27) {
                                                    if ((j & 255) < 128) {
                                                        try {
                                                            cVar.invoke(objArr6[(i25 << 3) + i28]);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            wVar.f33986c = false;
                                                            throw th;
                                                        }
                                                    }
                                                    j >>= i26;
                                                    i28++;
                                                    i26 = i26;
                                                }
                                                if (i27 == i26) {
                                                    if (i25 != length) {
                                                        i25++;
                                                        z11 = z10;
                                                        fVar6 = fVar;
                                                    }
                                                }
                                            } else if (i25 != length) {
                                                i25++;
                                                z11 = z10;
                                                fVar6 = fVar;
                                            }
                                        }
                                    } else {
                                        z10 = z11;
                                        fVar = fVar6;
                                    }
                                    qVar.b();
                                    i24++;
                                    if (i24 < i23) {
                                        z11 = z10;
                                        fVar6 = fVar;
                                        i10 = 2;
                                    }
                                }
                            } else {
                                z10 = z11;
                                fVar = fVar6;
                            }
                            try {
                                wVar.f33986c = false;
                            } catch (Throwable th3) {
                                th = th3;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            fVar = fVar6;
                        }
                    }
                    if (!v0.w.a((v0.w) this.f31816b)) {
                        return vf.r.f34459a;
                    }
                    z11 = z10;
                    i10 = 2;
                } catch (Throwable th5) {
                    th = th5;
                    fVar = fVar6;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f0(kg.a aVar) {
        super(0);
        this.f31815a = 19;
        this.f31816b = (kotlin.jvm.internal.n) aVar;
    }
}

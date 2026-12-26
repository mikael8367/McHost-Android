package d0;

import android.os.Bundle;
import com.unity3d.services.UnityAdsConstants;
import l0.h2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19243e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z1 z1Var, b1.k kVar, f0.k1 k1Var, g2.o oVar) {
        super(1);
        this.f19239a = 1;
        this.f19240b = z1Var;
        this.f19241c = kVar;
        this.f19242d = k1Var;
        this.f19243e = oVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean z2;
        switch (this.f19239a) {
            case 0:
                z1 z1Var = (z1) this.f19240b;
                g2.v vVar = (g2.v) this.f19241c;
                if (vVar != null && z1Var.b()) {
                    g2.u uVar = (g2.u) this.f19242d;
                    com.google.android.gms.internal.p000firebaseauthapi.f fVar = z1Var.f19271d;
                    g2.m mVar = (g2.m) this.f19243e;
                    e0 e0Var = z1Var.f19286t;
                    e0 e0Var2 = z1Var.f19287u;
                    kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                    b1.e eVar = new b1.e(3, fVar, e0Var, c0Var);
                    g2.x xVar = vVar.f21875a;
                    xVar.f21885d = true;
                    xVar.f21888g = uVar;
                    xVar.f21889h = mVar;
                    xVar.f21886e = eVar;
                    xVar.f21887f = e0Var2;
                    xVar.a(g2.w.f21877a);
                    g2.a0 a0Var = new g2.a0(vVar, xVar);
                    vVar.f21876b.set(a0Var);
                    c0Var.f26126a = a0Var;
                    z1Var.f19272e = a0Var;
                }
                return new w();
            case 1:
                long j = ((c1.c) obj).f2940a;
                z1 z1Var2 = (z1) this.f19240b;
                b1.k kVar = (b1.k) this.f19241c;
                if (z1Var2.b()) {
                    t1.a2 a2Var = z1Var2.f19270c;
                    if (a2Var != null) {
                        g2.v vVar2 = ((t1.d1) a2Var).f32551a;
                        if (((g2.a0) vVar2.f21876b.get()) != null) {
                            vVar2.f21875a.a(g2.w.f21879c);
                        }
                    }
                } else {
                    kVar.a();
                }
                if (z1Var2.b()) {
                    if (z1Var2.a() != s0.f19199b) {
                        a2 a2VarD = z1Var2.d();
                        if (a2VarD != null) {
                            g2.o oVar = (g2.o) this.f19243e;
                            com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = z1Var2.f19271d;
                            e0 e0Var3 = z1Var2.f19286t;
                            int iB = oVar.b(a2VarD.b(true, j));
                            e0Var3.invoke(g2.u.a((g2.u) fVar2.f16406b, null, cf.e1.b(iB, iB), 5));
                            if (((a2.g) z1Var2.f19268a.f19065b).f79a.length() > 0) {
                                z1Var2.f19277k.setValue(s0.f19200c);
                            }
                        }
                    } else {
                        ((f0.k1) this.f19242d).e(new c1.c(j));
                    }
                }
                return vf.r.f34459a;
            case 2:
                r4.k it = (r4.k) obj;
                kotlin.jvm.internal.m.f(it, "it");
                ((kotlin.jvm.internal.x) this.f19241c).f26132a = true;
                ((r4.a0) this.f19240b).a((r4.v) this.f19242d, (Bundle) this.f19243e, it, wf.t.f35060a);
                return vf.r.f34459a;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                ug.c0 c0Var2 = (ug.c0) this.f19243e;
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f19242d;
                t.d0 d0Var = (t.d0) this.f19240b;
                h2 h2Var = (h2) ((l0.t0) this.f19241c).getValue();
                long jLongValue2 = h2Var != null ? ((Number) h2Var.getValue()).longValue() : jLongValue;
                long j10 = d0Var.f32359c;
                n0.f fVar3 = d0Var.f32357a;
                int i4 = 0;
                if (j10 == Long.MIN_VALUE || zVar.f26134a != t.c.l(c0Var2.getCoroutineContext())) {
                    d0Var.f32359c = jLongValue;
                    int i10 = fVar3.f28283c;
                    if (i10 > 0) {
                        Object[] objArr = fVar3.f28281a;
                        int i11 = 0;
                        do {
                            ((t.b0) objArr[i11]).f32341f = true;
                            i11++;
                        } while (i11 < i10);
                    }
                    zVar.f26134a = t.c.l(c0Var2.getCoroutineContext());
                }
                float f10 = zVar.f26134a;
                if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int i12 = fVar3.f28283c;
                    if (i12 > 0) {
                        Object[] objArr2 = fVar3.f28281a;
                        do {
                            t.b0 b0Var = (t.b0) objArr2[i4];
                            b0Var.f32338c.setValue(b0Var.f32339d.f32451d);
                            b0Var.f32341f = true;
                            i4++;
                        } while (i4 < i12);
                    }
                } else {
                    long j11 = (long) ((jLongValue2 - d0Var.f32359c) / f10);
                    int i13 = fVar3.f28283c;
                    if (i13 > 0) {
                        Object[] objArr3 = fVar3.f28281a;
                        int i14 = 0;
                        z2 = true;
                        do {
                            t.b0 b0Var2 = (t.b0) objArr3[i14];
                            if (!b0Var2.f32340e) {
                                b0Var2.D.f32358b.setValue(Boolean.FALSE);
                                if (b0Var2.f32341f) {
                                    b0Var2.f32341f = false;
                                    b0Var2.C = j11;
                                }
                                long j12 = j11 - b0Var2.C;
                                b0Var2.f32338c.setValue(b0Var2.f32339d.f(j12));
                                b0Var2.f32340e = b0Var2.f32339d.e(j12);
                            }
                            if (!b0Var2.f32340e) {
                                z2 = false;
                            }
                            i14++;
                        } while (i14 < i13);
                    } else {
                        z2 = true;
                    }
                    d0Var.f32360d.setValue(Boolean.valueOf(!z2));
                }
                return vf.r.f34459a;
            default:
                q1.p0 p0Var = (q1.p0) obj;
                n0.f fVar4 = (n0.f) ((com.google.android.gms.internal.consent_sdk.a) this.f19241c).f15881d;
                x.y0 y0Var = (x.y0) this.f19240b;
                int[] iArr = (int[]) this.f19242d;
                q1.j0 j0Var = (q1.j0) this.f19243e;
                int i15 = fVar4.f28283c;
                if (i15 > 0) {
                    Object[] objArr4 = fVar4.f28281a;
                    int i16 = 0;
                    do {
                        y0Var.b(p0Var, (x.w0) objArr4[i16], iArr[i16], j0Var.getLayoutDirection());
                        i16++;
                    } while (i16 < i15);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        super(1);
        this.f19239a = i4;
        this.f19241c = obj;
        this.f19240b = obj2;
        this.f19242d = obj3;
        this.f19243e = obj4;
    }
}

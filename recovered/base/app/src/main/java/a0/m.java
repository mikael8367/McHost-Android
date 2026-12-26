package a0;

import android.net.ConnectivityManager;
import cf.t5;
import com.google.android.gms.internal.ads.uf;
import j0.f5;
import j0.g5;
import j0.l3;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.x;
import l0.a0;
import q1.r;
import r5.v;
import s1.g0;
import s1.j0;
import s1.m0;
import s1.p0;
import s1.t;
import s1.w0;
import ug.e0;
import v.a2;
import z.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(int i4, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f35a = i4;
        this.f36b = obj;
        this.f37c = obj2;
        this.f38d = obj3;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kg.a, kotlin.jvm.internal.n] */
    @Override // kg.a
    public final Object invoke() {
        switch (this.f35a) {
            case 0:
                n nVar = (n) this.f36b;
                c1.d dVarZ0 = n.z0(nVar, (r) this.f37c, (kotlin.jvm.internal.n) this.f38d);
                if (dVarZ0 == null) {
                    return null;
                }
                v.l lVar = nVar.L;
                if (m2.k.a(lVar.S, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                long jD0 = lVar.D0(dVarZ0, lVar.S);
                return dVarZ0.g(d9.a.a(-c1.c.d(jD0), -c1.c.e(jD0)));
            case 1:
                if (((Boolean) ((kg.c) ((f5) this.f36b).f24123b.f6489c).invoke(g5.f24160b)).booleanValue()) {
                    e0.D((zg.d) this.f37c, null, null, new l3((f5) this.f38d, null, 2), 3);
                }
                return Boolean.TRUE;
            case 2:
                m0 m0Var = (m0) this.f38d;
                j0 j0Var = (j0) this.f36b;
                m0 m0Var2 = j0Var.S;
                int i4 = 0;
                m0Var2.j = 0;
                n0.f fVarU = m0Var2.f31859a.u();
                int i10 = fVarU.f28283c;
                if (i10 > 0) {
                    Object[] objArr = fVarU.f28281a;
                    int i11 = 0;
                    do {
                        j0 j0Var2 = ((androidx.compose.ui.node.a) objArr[i11]).T.f31873p;
                        kotlin.jvm.internal.m.c(j0Var2);
                        j0Var2.C = j0Var2.D;
                        j0Var2.D = Integer.MAX_VALUE;
                        if (j0Var2.E == 2) {
                            j0Var2.E = 3;
                        }
                        i11++;
                    } while (i11 < i10);
                }
                androidx.compose.ui.node.a aVar = m0Var2.f31859a;
                androidx.compose.ui.node.a aVar2 = m0Var2.f31859a;
                n0.f fVarU2 = aVar.u();
                int i12 = fVarU2.f28283c;
                if (i12 > 0) {
                    Object[] objArr2 = fVarU2.f28281a;
                    int i13 = 0;
                    do {
                        j0 j0Var3 = ((androidx.compose.ui.node.a) objArr2[i13]).T.f31873p;
                        kotlin.jvm.internal.m.c(j0Var3);
                        j0Var3.L.f31822d = false;
                        i13++;
                    } while (i13 < i12);
                }
                t tVar = j0Var.g().f31907d0;
                if (tVar != null) {
                    boolean z2 = tVar.C;
                    n0.c cVar = (n0.c) m0Var.f31859a.m();
                    int i14 = cVar.f28275a.f28283c;
                    for (int i15 = 0; i15 < i14; i15++) {
                        p0 p0VarC0 = ((w0) ((androidx.compose.ui.node.a) cVar.get(i15)).S.f6748d).C0();
                        if (p0VarC0 != null) {
                            p0VarC0.C = z2;
                        }
                    }
                }
                ((p0) this.f37c).o0().b();
                if (j0Var.g().f31907d0 != null) {
                    n0.c cVar2 = (n0.c) m0Var.f31859a.m();
                    int i16 = cVar2.f28275a.f28283c;
                    for (int i17 = 0; i17 < i16; i17++) {
                        p0 p0VarC1 = ((w0) ((androidx.compose.ui.node.a) cVar2.get(i17)).S.f6748d).C0();
                        if (p0VarC1 != null) {
                            p0VarC1.C = false;
                        }
                    }
                }
                n0.f fVarU3 = aVar2.u();
                int i18 = fVarU3.f28283c;
                if (i18 > 0) {
                    Object[] objArr3 = fVarU3.f28281a;
                    int i19 = 0;
                    do {
                        j0 j0Var4 = ((androidx.compose.ui.node.a) objArr3[i19]).T.f31873p;
                        kotlin.jvm.internal.m.c(j0Var4);
                        int i20 = j0Var4.C;
                        int i21 = j0Var4.D;
                        if (i20 != i21 && i21 == Integer.MAX_VALUE) {
                            j0Var4.j0();
                        }
                        i19++;
                    } while (i19 < i18);
                }
                n0.f fVarU4 = aVar2.u();
                int i22 = fVarU4.f28283c;
                if (i22 > 0) {
                    Object[] objArr4 = fVarU4.f28281a;
                    do {
                        j0 j0Var5 = ((androidx.compose.ui.node.a) objArr4[i4]).T.f31873p;
                        kotlin.jvm.internal.m.c(j0Var5);
                        g0 g0Var = j0Var5.L;
                        g0Var.f31823e = g0Var.f31822d;
                        i4++;
                    } while (i4 < i22);
                }
                return vf.r.f34459a;
            case 3:
                t1.a aVar3 = (t1.a) this.f36b;
                aVar3.removeOnAttachStateChangeListener((l.e) this.f37c);
                lb.a listener = (lb.a) this.f38d;
                kotlin.jvm.internal.m.f(listener, "listener");
                t5.l(aVar3).f32815a.remove(listener);
                return vf.r.f34459a;
            case 4:
                if (((x) this.f36b).f26132a) {
                    v.e().a(w5.i.f34732a, "NetworkRequestConstraintController unregister callback");
                    ((ConnectivityManager) this.f37c).unregisterNetworkCallback((uf) this.f38d);
                }
                return vf.r.f34459a;
            case 5:
                Object obj = w5.g.f34727b;
                a2 a2Var = (a2) this.f36b;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f37c;
                w5.g gVar = (w5.g) this.f38d;
                synchronized (obj) {
                    LinkedHashMap linkedHashMap = w5.g.f34728c;
                    linkedHashMap.remove(a2Var);
                    if (linkedHashMap.isEmpty()) {
                        v.e().a(w5.i.f34732a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(gVar);
                        w5.g.f34726a.getClass();
                        w5.g.f34729d = null;
                        w5.g.f34730e = false;
                    }
                    break;
                }
                return vf.r.f34459a;
            default:
                y.f fVar = (y.f) ((a0) this.f36b).getValue();
                y.v vVar = (y.v) this.f37c;
                return new y.k(vVar, fVar, (y.c) this.f38d, new com.google.android.gms.common.api.internal.j0((pg.g) ((u) vVar.f36355c.f6011e).getValue(), fVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m(n nVar, r rVar, kg.a aVar) {
        super(0);
        this.f35a = 0;
        this.f36b = nVar;
        this.f37c = rVar;
        this.f38d = (kotlin.jvm.internal.n) aVar;
    }
}

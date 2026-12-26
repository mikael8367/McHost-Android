package j0;

import cf.nj;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n6 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(float f10, long j, kg.e eVar, boolean z2, long j10) {
        super(2);
        this.f24416a = f10;
        this.f24417b = j;
        this.f24418c = eVar;
        this.f24419d = z2;
        this.f24420e = j10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        l2.o oVarA;
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            l0.i2 i2Var = d7.f24060a;
            a2.b0 b0Var = ((c7) oVar.l(i2Var)).j;
            a2.b0 b0Var2 = ((c7) oVar.l(i2Var)).f24017l;
            a2.v vVar = b0Var.f61a;
            a2.v vVar2 = b0Var2.f61a;
            int i4 = a2.w.f145e;
            l2.o oVar2 = vVar.f126a;
            l2.o oVar3 = vVar2.f126a;
            boolean z2 = oVar2 instanceof l2.b;
            float f10 = this.f24416a;
            if (!z2 && !(oVar3 instanceof l2.b)) {
                long jP = d1.h0.p(f10, oVar2.b(), oVar3.b());
                oVarA = jP != d1.u.f19349g ? new l2.c(jP) : l2.m.f26521a;
            } else if (z2 && (oVar3 instanceof l2.b)) {
                l2.b bVar = (l2.b) oVar2;
                l2.b bVar2 = (l2.b) oVar3;
                oVarA = l2.l.a((d1.q) a2.w.b(bVar.f26500a, bVar2.f26500a, f10), nj.p(bVar.f26501b, bVar2.f26501b, f10));
            } else {
                oVarA = (l2.o) a2.w.b(oVar2, oVar3, f10);
            }
            l2.o oVar4 = oVarA;
            f2.i iVar = (f2.i) a2.w.b(vVar.f131f, vVar2.f131f, f10);
            long jC = a2.w.c(f10, vVar.f127b, vVar2.f127b);
            f2.s sVar = vVar.f128c;
            if (sVar == null) {
                sVar = f2.s.f21564e;
            }
            f2.s sVar2 = vVar2.f128c;
            if (sVar2 == null) {
                sVar2 = f2.s.f21564e;
            }
            f2.s sVar3 = new f2.s(cf.l3.n(nj.q(f10, sVar.f21566a, sVar2.f21566a), 1, 1000));
            f2.o oVar5 = (f2.o) a2.w.b(vVar.f129d, vVar2.f129d, f10);
            f2.p pVar = (f2.p) a2.w.b(vVar.f130e, vVar2.f130e, f10);
            String str = (String) a2.w.b(vVar.f132g, vVar2.f132g, f10);
            long jC2 = a2.w.c(f10, vVar.f133h, vVar2.f133h);
            l2.a aVar = vVar.f134i;
            float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            float f12 = aVar != null ? aVar.f26499a : 0.0f;
            l2.a aVar2 = vVar2.f134i;
            if (aVar2 != null) {
                f11 = aVar2.f26499a;
            }
            float fP = nj.p(f12, f11, f10);
            l2.p pVar2 = vVar.j;
            l2.p pVar3 = l2.p.f26524c;
            if (pVar2 == null) {
                pVar2 = pVar3;
            }
            l2.p pVar4 = vVar2.j;
            if (pVar4 != null) {
                pVar3 = pVar4;
            }
            l2.p pVar5 = new l2.p(nj.p(pVar2.f26525a, pVar3.f26525a, f10), nj.p(pVar2.f26526b, pVar3.f26526b, f10));
            h2.b bVar3 = (h2.b) a2.w.b(vVar.f135k, vVar2.f135k, f10);
            long jP2 = d1.h0.p(f10, vVar.f136l, vVar2.f136l);
            l2.j jVar = (l2.j) a2.w.b(vVar.f137m, vVar2.f137m, f10);
            d1.l0 l0Var = vVar.f138n;
            if (l0Var == null) {
                l0Var = new d1.l0();
            }
            d1.l0 l0Var2 = vVar2.f138n;
            if (l0Var2 == null) {
                l0Var2 = new d1.l0();
            }
            long jP3 = d1.h0.p(f10, l0Var.f19330a, l0Var2.f19330a);
            long j = l0Var.f19331b;
            long j10 = l0Var2.f19331b;
            d1.l0 l0Var3 = new d1.l0(nj.p(l0Var.f19332c, l0Var2.f19332c, f10), jP3, d9.a.a(nj.p(c1.c.d(j), c1.c.d(j10), f10), nj.p(c1.c.e(j), c1.c.e(j10), f10)));
            a2.t tVar = vVar.f139o;
            a2.t tVar2 = vVar2.f139o;
            a2.s sVar4 = null;
            if (tVar == null && tVar2 == null) {
                tVar = null;
            } else if (tVar == null) {
                tVar = a2.t.f123a;
            }
            a2.v vVar3 = new a2.v(oVar4, jC, sVar3, oVar5, pVar, iVar, str, jC2, new l2.a(fP), pVar5, bVar3, jP2, jVar, l0Var3, tVar, (f1.e) a2.w.b(vVar.f140p, vVar2.f140p, f10));
            a2.q qVar = b0Var.f62b;
            a2.q qVar2 = b0Var2.f62b;
            int i10 = a2.r.f120b;
            int i11 = ((l2.i) a2.w.b(new l2.i(qVar.f110a), new l2.i(qVar2.f110a), f10)).f26515a;
            int i12 = ((l2.k) a2.w.b(new l2.k(qVar.f111b), new l2.k(qVar2.f111b), f10)).f26520a;
            long jC3 = a2.w.c(f10, qVar.f112c, qVar2.f112c);
            l2.q qVar3 = qVar.f113d;
            if (qVar3 == null) {
                qVar3 = l2.q.f26527c;
            }
            l2.q qVar4 = qVar2.f113d;
            if (qVar4 == null) {
                qVar4 = l2.q.f26527c;
            }
            l2.q qVar5 = new l2.q(a2.w.c(f10, qVar3.f26528a, qVar4.f26528a), a2.w.c(f10, qVar3.f26529b, qVar4.f26529b));
            a2.s sVar5 = qVar.f114e;
            a2.s sVar6 = qVar2.f114e;
            if (sVar5 != null || sVar6 != null) {
                a2.s sVar7 = a2.s.f121b;
                sVar4 = sVar5 == null ? sVar7 : sVar5;
                boolean z8 = sVar4.f122a;
                if (sVar6 == null) {
                    sVar6 = sVar7;
                }
                boolean z10 = sVar6.f122a;
                if (z8 != z10) {
                    ((a2.j) a2.w.b(new a2.j(), new a2.j(), f10)).getClass();
                    sVar4 = new a2.s(((Boolean) a2.w.b(Boolean.valueOf(z8), Boolean.valueOf(z10), f10)).booleanValue());
                }
            }
            a2.b0 b0Var3 = new a2.b0(vVar3, new a2.q(i11, i12, jC3, qVar5, sVar4, (l2.g) a2.w.b(qVar.f115f, qVar2.f115f, f10), ((l2.e) a2.w.b(new l2.e(qVar.f116g), new l2.e(qVar2.f116g), f10)).f26505a, ((l2.d) a2.w.b(new l2.d(qVar.f117h), new l2.d(qVar2.f117h), f10)).f26503a, (l2.r) a2.w.b(qVar.f118i, qVar2.f118i, f10)));
            if (this.f24419d) {
                b0Var3 = a2.b0.a(b0Var3, this.f24420e, 0L, null, null, 0L, 0L, null, 16777214);
            }
            u6.b(this.f24417b, b0Var3, this.f24418c, oVar, 0, 0);
        }
        return vf.r.f34459a;
    }
}

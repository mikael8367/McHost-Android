package e0;

import a2.b0;
import a2.x;
import a2.y;
import d1.u;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f20424b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(m mVar, int i4) {
        super(1);
        this.f20423a = i4;
        this.f20424b = mVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y yVar;
        switch (this.f20423a) {
            case 0:
                List list = (List) obj;
                m mVar = this.f20424b;
                y yVar2 = mVar.A0().f20383n;
                if (yVar2 != null) {
                    x xVar = yVar2.f155a;
                    yVar = new y(new x(xVar.f146a, b0.e(mVar.K, u.f19349g, 0L, null, null, 0L, 0, 0L, 16777214), xVar.f148c, xVar.f149d, xVar.f150e, xVar.f151f, xVar.f152g, xVar.f153h, xVar.f154i, xVar.j), yVar2.f156b, yVar2.f157c);
                    list.add(yVar);
                } else {
                    yVar = null;
                }
                return Boolean.valueOf(yVar != null);
            case 1:
                a2.g gVar = (a2.g) obj;
                m mVar2 = this.f20424b;
                k kVarC0 = mVar2.C0();
                if (kVarC0 == null) {
                    k kVar = new k(mVar2.J, gVar);
                    d dVar = new d(gVar, mVar2.K, mVar2.L, mVar2.N, mVar2.O, mVar2.P, mVar2.Q, mVar2.R);
                    dVar.c(mVar2.A0().f20380k);
                    kVar.f20422d = dVar;
                    mVar2.X.setValue(kVar);
                } else if (!kotlin.jvm.internal.m.a(gVar, kVarC0.f20420b)) {
                    kVarC0.f20420b = gVar;
                    d dVar2 = kVarC0.f20422d;
                    if (dVar2 != null) {
                        b0 b0Var = mVar2.K;
                        f2.h hVar = mVar2.L;
                        int i4 = mVar2.N;
                        boolean z2 = mVar2.O;
                        int i10 = mVar2.P;
                        int i11 = mVar2.Q;
                        List list2 = mVar2.R;
                        dVar2.f20371a = gVar;
                        dVar2.f20372b = b0Var;
                        dVar2.f20373c = hVar;
                        dVar2.f20374d = i4;
                        dVar2.f20375e = z2;
                        dVar2.f20376f = i10;
                        dVar2.f20377g = i11;
                        dVar2.f20378h = list2;
                        dVar2.f20381l = null;
                        dVar2.f20383n = null;
                        dVar2.f20385p = -1;
                        dVar2.f20384o = -1;
                    }
                }
                s1.f.v(mVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                m mVar3 = this.f20424b;
                if (mVar3.C0() == null) {
                    return Boolean.FALSE;
                }
                k kVarC1 = mVar3.C0();
                if (kVarC1 != null) {
                    kVarC1.f20421c = zBooleanValue;
                }
                s1.f.v(mVar3);
                s1.f.u(mVar3);
                s1.f.t(mVar3);
                return Boolean.TRUE;
        }
    }
}

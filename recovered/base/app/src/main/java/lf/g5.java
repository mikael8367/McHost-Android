package lf;

import cf.s8;
import cf.t8;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g5 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.z f26970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f26971c;

    public /* synthetic */ g5(gf.z zVar, xe.g gVar, int i4) {
        this.f26969a = i4;
        this.f26970b = zVar;
        this.f26971c = gVar;
    }

    @Override // kg.a
    public final Object invoke() {
        int i4 = this.f26969a;
        gf.z zVar = this.f26970b;
        vf.r rVar = vf.r.f34459a;
        xe.g gVar = this.f26971c;
        switch (i4) {
            case 0:
                xg.h1 h1Var = zVar.I;
                String str = gVar.f35954a;
                s8 s8VarA = t8.a(gVar);
                if (s8VarA != null && !((Set) h1Var.getValue()).contains(str)) {
                    h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), str));
                    n4.a aVarJ = androidx.lifecycle.t0.j(zVar);
                    bh.e eVar = ug.p0.f33590a;
                    ug.e0.D(aVarJ, bh.d.f2868b, null, new gf.t0(zVar, s8VarA, gVar, null), 2);
                }
                break;
            case 1:
                zVar.j(gVar.f35954a);
                break;
            case 2:
                String id2 = gVar.f35954a;
                kotlin.jvm.internal.m.f(id2, "id");
                gf.z zVar2 = this.f26970b;
                ug.e0.D(androidx.lifecycle.t0.j(zVar2), null, null, new cf.k1(zVar2, id2, -1, null, 2), 3);
                break;
            default:
                String id3 = gVar.f35954a;
                kotlin.jvm.internal.m.f(id3, "id");
                gf.z zVar3 = this.f26970b;
                ug.e0.D(androidx.lifecycle.t0.j(zVar3), null, null, new cf.k1(zVar3, id3, 1, null, 2), 3);
                break;
        }
        return rVar;
    }
}

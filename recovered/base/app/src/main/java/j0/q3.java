package j0;

import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.b70;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q3 extends kotlin.jvm.internal.n implements kg.f {
    public final /* synthetic */ d1.m0 C;
    public final /* synthetic */ long D;
    public final /* synthetic */ long E;
    public final /* synthetic */ float F;
    public final /* synthetic */ kg.e G;
    public final /* synthetic */ zg.d H;
    public final /* synthetic */ t0.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f24482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f5 f24484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0.o f24485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f24486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.c f24487f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(long j, kg.a aVar, f5 f5Var, x0.o oVar, float f10, kg.c cVar, d1.m0 m0Var, long j10, long j11, float f11, kg.e eVar, zg.d dVar, t0.a aVar2) {
        super(3);
        this.f24482a = j;
        this.f24483b = aVar;
        this.f24484c = f5Var;
        this.f24485d = oVar;
        this.f24486e = f10;
        this.f24487f = cVar;
        this.C = m0Var;
        this.D = j10;
        this.E = j11;
        this.F = f11;
        this.G = eVar;
        this.H = dVar;
        this.I = aVar2;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        x.r rVar = (x.r) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.g(rVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            int iG = m2.a.g(rVar.f35247b);
            f5 f5Var = this.f24484c;
            b70 b70Var = f5Var.f24123b;
            int i4 = 0;
            t1.r(this.f24482a, this.f24483b, ((g5) ((l0.a0) b70Var.f6493g).getValue()) != g5.f24159a, oVar, 0);
            String strZ = t1.z(R.string.m3c_bottom_sheet_pane_title, oVar);
            x0.o oVarA = androidx.compose.foundation.layout.b.f1152a.a(androidx.compose.foundation.layout.c.p(this.f24485d, this.f24486e).j(androidx.compose.foundation.layout.c.f1153a), x0.b.f35285b);
            oVar.W(-1482644208);
            boolean zG = oVar.g(strZ);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (zG || objM == o0Var) {
                objM = new f6.w(strZ, 4);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA2 = y1.l.a(oVarA, false, (kg.c) objM);
            oVar.W(-1482644143);
            boolean zG2 = oVar.g(f5Var);
            Object objM2 = oVar.M();
            if (zG2 || objM2 == o0Var) {
                objM2 = new n3(f5Var, 0);
                oVar.i0(objM2);
            }
            oVar.s(false);
            x0.o oVarG = androidx.compose.foundation.layout.a.g(oVarA2, (kg.c) objM2);
            oVar.W(-1482643839);
            boolean zG3 = oVar.g(f5Var);
            Object objM3 = oVar.M();
            kg.c cVar = this.f24487f;
            if (zG3 || objM3 == o0Var) {
                float f10 = e5.f24085a;
                objM3 = new c5(f5Var, cVar);
                oVar.i0(objM3);
            }
            oVar.s(false);
            x0.o oVarA3 = androidx.compose.ui.input.nestedscroll.a.a(oVarG, (m1.a) objM3, null);
            j7 j7Var = (j7) b70Var.f6491e;
            boolean zC = f5Var.c();
            boolean z2 = ((l0.a1) b70Var.j).getValue() != null;
            oVar.W(-1482643097);
            boolean zG4 = oVar.g(cVar);
            Object objM4 = oVar.M();
            if (zG4 || objM4 == o0Var) {
                objM4 = new o3(cVar, null);
                oVar.i0(objM4);
            }
            oVar.s(false);
            k6.a(q1.v0.i(v.i0.j(oVarA3, j7Var, v.r0.f33811a, zC, null, z2, (kg.f) objM4, false, 168), new y3(f5Var, iG, i4)), this.C, this.D, this.E, this.F, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, 1096570852, new e0(this.G, this.f24484c, this.f24483b, this.H, this.I)), oVar, 12582912, 96);
        }
        return vf.r.f34459a;
    }
}

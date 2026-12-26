package lf;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x7 extends kotlin.jvm.internal.n implements kg.g {
    public final /* synthetic */ e.h C;
    public final /* synthetic */ l0.t0 D;
    public final /* synthetic */ l0.t0 E;
    public final /* synthetic */ l0.t0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f27761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0.u f27762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zg.d f27763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0.u f27765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f27766f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(List list, v0.u uVar, zg.d dVar, Context context, v0.u uVar2, String str, e.h hVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        super(4);
        this.f27761a = list;
        this.f27762b = uVar;
        this.f27763c = dVar;
        this.f27764d = context;
        this.f27765e = uVar2;
        this.f27766f = str;
        this.C = hVar;
        this.D = t0Var;
        this.E = t0Var2;
        this.F = t0Var3;
    }

    @Override // kg.g
    public final Object f(Object obj, Object obj2, Object obj3, Object obj4) throws Throwable {
        int i4;
        y.c cVar = (y.c) obj;
        int iIntValue = ((Number) obj2).intValue();
        l0.o oVar = (l0.o) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 14) == 0) {
            i4 = (oVar.g(cVar) ? 4 : 2) | iIntValue2;
        } else {
            i4 = iIntValue2;
        }
        if ((iIntValue2 & 112) == 0) {
            i4 |= oVar.e(iIntValue) ? 32 : 16;
        }
        if ((i4 & 731) == 146 && oVar.E()) {
            oVar.Q();
        } else {
            File file = (File) this.f27761a.get(iIntValue);
            oVar.W(-1807001545);
            j0.k6.a(null, of.h0.a(16), of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, -1805187019, new w7(file, this.f27762b, this.f27763c, this.f27764d, this.f27765e, this.f27766f, this.C, this.D, this.E, this.F)), oVar, 12583296, 121);
            oVar.s(false);
        }
        return vf.r.f34459a;
    }
}

package of;

import af.x2;
import cf.th;
import com.unity3d.services.UnityAdsConstants;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f28770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f28771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f28772d;

    public /* synthetic */ u(float f10, int i4, long j, long j10) {
        this.f28769a = i4;
        this.f28770b = f10;
        this.f28771c = j;
        this.f28772d = j10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f28769a) {
            case 0:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                float fC = c1.f.c(Canvas.f()) / 3.0f;
                int iQ = x2.q(this.f28770b * 8);
                int i4 = 0;
                for (Object obj2 : f0.f28689b) {
                    int i10 = i4 + 1;
                    if (i4 < 0) {
                        th.N();
                        throw null;
                    }
                    vf.g gVar = (vf.g) obj2;
                    int iIntValue = ((Number) gVar.f34445a).intValue();
                    int iIntValue2 = ((Number) gVar.f34446b).intValue();
                    long j = i4 < iQ ? this.f28771c : this.f28772d;
                    float f10 = iIntValue * fC;
                    float f11 = 0.1f * fC;
                    long jA = d9.a.a(f10 + f11, (iIntValue2 * fC) + f11);
                    float f12 = 0.8f * fC;
                    f1.d.s(Canvas, j, jA, a2.a(f12, f12), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                    i4 = i10;
                }
                return vf.r.f34459a;
            default:
                f1.d Canvas2 = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas2, "$this$Canvas");
                f0.p(Canvas2, new e0(this.f28770b, this.f28771c, this.f28772d));
                return vf.r.f34459a;
        }
    }
}

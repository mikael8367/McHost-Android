package of;

import cf.th;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f28756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f28757c;

    public /* synthetic */ q(boolean z2, float f10, int i4) {
        this.f28755a = i4;
        this.f28756b = z2;
        this.f28757c = f10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f28755a;
        vf.r rVar = vf.r.f34459a;
        float f10 = this.f28757c;
        boolean z2 = this.f28756b;
        switch (i4) {
            case 0:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                float fB = c1.f.b(Canvas.f()) / 13.0f;
                f1.d.s(Canvas, d1.u.c(f10, z2 ? k.f28730g : d1.h0.d(4279571994L)), 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
                float f11 = 2 * fB;
                f1.d.s(Canvas, d1.u.c(f10, z2 ? k.f28729f : k.f28727d), d9.a.a(fB, fB), a2.a(c1.f.d(Canvas.f()) - f11, c1.f.b(Canvas.f()) - f11), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                float fD = z2 ? c1.f.d(Canvas.f()) - (12 * fB) : fB;
                float f12 = fD;
                f1.d.s(Canvas, d1.u.c(f10, d1.h0.d(4278914061L)), d9.a.a(fD, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), a2.a(11 * fB, c1.f.b(Canvas.f())), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                long j = z2 ? k.f28742t : k.f28744v;
                float f13 = f12 + fB;
                float f14 = 9 * fB;
                f1.d.s(Canvas, d1.u.c(f10, j), d9.a.a(f13, fB), a2.a(f14, 10 * fB), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                f1.d.s(Canvas, d1.u.c(f10 * 0.25f, d1.u.f19344b), d9.a.a(f13, f14), a2.a(f14, f11), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                return rVar;
            case 1:
                f1.d Canvas2 = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas2, "$this$Canvas");
                float fD2 = c1.f.d(Canvas2.f()) / 11.0f;
                f1.d.s(Canvas2, d1.u.c(f10, z2 ? k.f28729f : k.f28743u), 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
                if (z2) {
                    HashMap map = m.f28750a;
                    long jC = d1.u.c(f10, k.f28731h);
                    long jA = d9.a.a(fD2, fD2);
                    int i10 = 0;
                    List listG0 = sg.k.G0(".........\n.......##\n......##.\n##...##..\n.##.##...\n..###....\n...#.....\n.........\n.........", new char[]{'\n'}, 6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listG0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    int size = arrayList.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList.get(i12);
                        i12++;
                        int i13 = i11 + 1;
                        if (i11 < 0) {
                            th.N();
                            throw null;
                        }
                        String str = (String) obj3;
                        int i14 = i10;
                        int i15 = i14;
                        while (i14 < str.length()) {
                            int i16 = i15 + 1;
                            if (str.charAt(i14) == '#') {
                                f1.d.s(Canvas2, jC, d9.a.a((i15 * fD2) + c1.c.d(jA), (i11 * fD2) + c1.c.e(jA)), a2.a(fD2, fD2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                            }
                            i14++;
                            i15 = i16;
                            i10 = 0;
                        }
                        i11 = i13;
                    }
                } else {
                    float f15 = 9 * fD2;
                    f1.d.s(Canvas2, d1.u.f19344b, d9.a.a(fD2, fD2), a2.a(f15, f15), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                }
                return rVar;
            default:
                f1.d Canvas3 = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas3, "$this$Canvas");
                float fD3 = c1.f.d(Canvas3.f()) / 10.0f;
                f1.d.s(Canvas3, d1.u.c(f10, z2 ? k.f28729f : k.f28743u), 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 126);
                float f16 = 8 * fD3;
                f1.d.s(Canvas3, d1.u.f19344b, d9.a.a(fD3, fD3), a2.a(f16, f16), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                if (z2) {
                    long jC2 = d1.u.c(f10, k.f28729f);
                    float f17 = 3 * fD3;
                    long jA2 = d9.a.a(f17, f17);
                    float f18 = 4 * fD3;
                    f1.d.s(Canvas3, jC2, jA2, a2.a(f18, f18), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 120);
                }
                return rVar;
        }
    }
}

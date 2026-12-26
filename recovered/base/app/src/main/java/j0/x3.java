package j0;

import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x3 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f5 f24716c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(float f10, long j, f5 f5Var) {
        super(1);
        this.f24714a = f10;
        this.f24715b = j;
        this.f24716c = f5Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        x1 x1Var = (x1) obj;
        float f10 = this.f24714a;
        Float fValueOf = Float.valueOf(f10);
        LinkedHashMap linkedHashMap = x1Var.f24707a;
        LinkedHashMap linkedHashMap2 = x1Var.f24707a;
        linkedHashMap.put(g5.f24159a, fValueOf);
        int i4 = (int) (this.f24715b & 4294967295L);
        float f11 = i4;
        if (f11 > f10 / 2 && !this.f24716c.f24122a) {
            linkedHashMap2.put(g5.f24161c, Float.valueOf(f10 / 2.0f));
        }
        if (i4 != 0) {
            linkedHashMap2.put(g5.f24160b, Float.valueOf(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10 - f11)));
        }
        return vf.r.f34459a;
    }
}

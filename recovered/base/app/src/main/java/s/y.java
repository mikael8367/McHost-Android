package s;

import com.unity3d.services.UnityAdsConstants;
import q1.p0;
import q1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f31782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31785e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Object obj, long j, long j10, Object obj2, int i4) {
        super(1);
        this.f31781a = i4;
        this.f31784d = obj;
        this.f31782b = j;
        this.f31783c = j10;
        this.f31785e = obj2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f31781a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f31785e;
        Object obj3 = this.f31784d;
        switch (i4) {
            case 0:
                int i10 = m2.i.f28111c;
                long j = this.f31782b;
                long j10 = this.f31783c;
                ((p0) obj).getClass();
                p0.i((q0) obj3, ((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L)), (b1.e) obj2);
                break;
            default:
                s1.h0 h0Var = (s1.h0) obj;
                h0Var.a();
                f1.d.j(h0Var, (d1.q) obj3, this.f31782b, this.f31783c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (f1.e) obj2, 104);
                break;
        }
        return rVar;
    }
}

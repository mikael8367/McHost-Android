package a1;

import cf.c1;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.n;
import m2.l;
import q1.p0;
import q1.q0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f47b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(q0 q0Var, int i4) {
        super(1);
        this.f46a = i4;
        this.f47b = q0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f46a) {
            case 0:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 1:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 2:
                p0.d((p0) obj, this.f47b, 0, 0);
                break;
            case 3:
                p0.d((p0) obj, this.f47b, 0, 0);
                break;
            case 4:
                p0.d((p0) obj, this.f47b, 0, 0);
                break;
            case 5:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 6:
                p0.h((p0) obj, this.f47b, 0, 0);
                break;
            case 7:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 8:
                p0.d((p0) obj, this.f47b, 0, 0);
                break;
            case 9:
                p0.d((p0) obj, this.f47b, 0, 0);
                break;
            case 10:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 11:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 12:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            case 13:
                p0 p0Var = (p0) obj;
                long j = m2.i.f28110b;
                l lVarA = p0Var.a();
                l lVar = l.f28118a;
                q0 q0Var = this.f47b;
                if (lVarA == lVar || p0Var.b() == 0) {
                    long j10 = q0Var.f30212e;
                    q0Var.c0(c1.a(((int) (j >> 32)) + ((int) (j10 >> 32)), ((int) (j & 4294967295L)) + ((int) (j10 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
                } else {
                    long jA = c1.a((p0Var.b() - q0Var.f30208a) - ((int) (j >> 32)), (int) (j & 4294967295L));
                    long j11 = q0Var.f30212e;
                    q0Var.c0(c1.a(((int) (jA >> 32)) + ((int) (j11 >> 32)), ((int) (jA & 4294967295L)) + ((int) (j11 & 4294967295L))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null);
                }
                break;
            case 14:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
            default:
                p0.g((p0) obj, this.f47b, 0, 0);
                break;
        }
        return r.f34459a;
    }
}

package af;

import android.net.Uri;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f409d;

    public /* synthetic */ a0(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, int i4) {
        this.f406a = i4;
        this.f407b = t0Var;
        this.f408c = t0Var2;
        this.f409d = t0Var3;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f406a) {
            case 0:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                for (w3 w3Var : (List) this.f407b.getValue()) {
                    l0.t0 t0Var = this.f408c;
                    float f10 = ((int) (((m2.k) t0Var.getValue()).f28117a >> 32)) / 2.0f;
                    int i4 = w3Var.f906a;
                    int i10 = w3Var.f907b;
                    double d10 = ((double) i4) * 16.0d;
                    l0.t0 t0Var2 = this.f409d;
                    float f11 = f10 + ((float) ((d10 - ((o2) t0Var2.getValue()).f727a) * ((double) ((o2) t0Var2.getValue()).f729c)));
                    float f12 = (((int) (((m2.k) t0Var.getValue()).f28117a & 4294967295L)) / 2.0f) + ((float) (((((double) i10) * 16.0d) - ((o2) t0Var2.getValue()).f728b) * ((double) ((o2) t0Var2.getValue()).f729c)));
                    float f13 = (((int) (((m2.k) t0Var.getValue()).f28117a >> 32)) / 2.0f) + ((float) (((((double) (w3Var.f906a + 1)) * 16.0d) - ((o2) t0Var2.getValue()).f727a) * ((double) ((o2) t0Var2.getValue()).f729c)));
                    float f14 = (((int) (((m2.k) t0Var.getValue()).f28117a & 4294967295L)) / 2.0f) + ((float) (((((double) (i10 + 1)) * 16.0d) - ((o2) t0Var2.getValue()).f728b) * ((double) ((o2) t0Var2.getValue()).f729c)));
                    double d11 = f11;
                    double d12 = f12;
                    f1.d.I(Canvas, w3Var.f908c, 0L, 0L, cf.c1.a((int) Math.floor(d11), (int) Math.floor(d12)), cf.e1.a(((int) Math.ceil(f13)) - ((int) Math.floor(d11)), ((int) Math.ceil(f14)) - ((int) Math.floor(d12))), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 0, 486);
                }
                break;
            default:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    this.f407b.setValue("import");
                    this.f408c.setValue(null);
                    this.f409d.setValue(uri);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

package af;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f608b;

    public /* synthetic */ i0(l0.t0 t0Var, int i4) {
        this.f607a = i4;
        this.f608b = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f607a) {
            case 0:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 1:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 2:
                l0.t0 t0Var = this.f608b;
                o2 o2Var = (o2) t0Var.getValue();
                float f10 = ((o2) t0Var.getValue()).f729c * 1.4f;
                t0Var.setValue(o2.a(o2Var, 0.0d, 0.0d, f10 > 32.0f ? 32.0f : f10, false, 11));
                break;
            case 3:
                this.f608b.setValue(null);
                break;
            case 4:
                this.f608b.setValue(null);
                break;
            case 5:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 6:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 7:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 8:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 9:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 10:
                l0.t0 t0Var2 = this.f608b;
                t0Var2.setValue(o2.a((o2) t0Var2.getValue(), 0.0d, 0.0d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, 7));
                break;
            case 11:
                l0.t0 t0Var3 = this.f608b;
                t0Var3.setValue(o2.a((o2) t0Var3.getValue(), 0.0d, 0.0d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, 7));
                break;
            case 12:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 13:
                this.f608b.setValue(null);
                break;
            case 14:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 15:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 16:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 17:
                this.f608b.setValue(null);
                break;
            case 18:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 19:
                this.f608b.setValue(null);
                break;
            case 20:
                l0.t0 t0Var4 = this.f608b;
                t0Var4.setValue(Boolean.valueOf(!((Boolean) t0Var4.getValue()).booleanValue()));
                break;
            case 21:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 22:
                l0.t0 t0Var5 = this.f608b;
                t0Var5.setValue(Boolean.valueOf(!((Boolean) t0Var5.getValue()).booleanValue()));
                break;
            case 23:
                l0.t0 t0Var6 = this.f608b;
                t0Var6.setValue(Boolean.valueOf(!ef.p1.s(t0Var6)));
                break;
            case 24:
                l0.t0 t0Var7 = this.f608b;
                t0Var7.setValue(Boolean.valueOf(!ef.p1.s(t0Var7)));
                break;
            case 25:
                this.f608b.setValue(Boolean.TRUE);
                break;
            case 26:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 27:
                this.f608b.setValue(Boolean.FALSE);
                break;
            case 28:
                this.f608b.setValue(Boolean.TRUE);
                break;
            default:
                l0.t0 t0Var8 = this.f608b;
                t0Var8.setValue(Boolean.valueOf(!((Boolean) t0Var8.getValue()).booleanValue()));
                break;
        }
        return vf.r.f34459a;
    }
}

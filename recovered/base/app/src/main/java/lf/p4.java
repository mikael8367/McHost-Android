package lf;

import android.util.Log;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p4 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27333d;

    public /* synthetic */ p4(int i4, Object obj, Object obj2, boolean z2) {
        this.f27330a = i4;
        this.f27331b = z2;
        this.f27332c = obj;
        this.f27333d = obj2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27330a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f27332c;
                l0.t0 t0Var2 = (l0.t0) this.f27333d;
                if (this.f27331b) {
                    t0Var.setValue(Boolean.TRUE);
                } else {
                    x.y0(t0Var2, true);
                }
                break;
            case 1:
                l0.t0 t0Var3 = (l0.t0) this.f27332c;
                l0.t0 t0Var4 = (l0.t0) this.f27333d;
                if (this.f27331b) {
                    t0Var3.setValue(Boolean.TRUE);
                } else {
                    x.y0(t0Var4, true);
                }
                break;
            default:
                qf.h5 h5Var = (qf.h5) this.f27332c;
                String str = (String) this.f27333d;
                boolean z2 = this.f27331b;
                LinkedHashSet linkedHashSet = h5Var.f30693k;
                if (z2 ? linkedHashSet.add(str) : linkedHashSet.remove(str)) {
                    StringBuilder sb2 = new StringBuilder("rewarded_demand ");
                    a4.a.u(sb2, z2 ? "on" : "off", " key=", str, " screens=");
                    sb2.append(h5Var.f30693k.size());
                    Log.d("MChostAds", sb2.toString());
                    h5Var.d();
                }
                break;
        }
        return vf.r.f34459a;
    }
}

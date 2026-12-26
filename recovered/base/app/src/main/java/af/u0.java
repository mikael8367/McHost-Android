package af;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f859c;

    public /* synthetic */ u0(gf.z zVar, String str, l0.t0 t0Var) {
        this.f857a = 2;
        this.f858b = str;
        this.f859c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f857a) {
            case 0:
                this.f859c.setValue(this.f858b);
                break;
            case 1:
                this.f859c.setValue(this.f858b);
                break;
            case 2:
                l0.t0 t0Var = this.f859c;
                kotlin.jvm.internal.m.c((Uri) t0Var.getValue());
                String name = this.f858b;
                kotlin.jvm.internal.m.f(name, "name");
                t0Var.setValue(null);
                break;
            default:
                l0.t0 t0Var2 = this.f859c;
                String str = (String) t0Var2.getValue();
                String str2 = this.f858b;
                if (kotlin.jvm.internal.m.a(str, str2)) {
                    str2 = null;
                }
                t0Var2.setValue(str2);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ u0(String str, l0.t0 t0Var, int i4) {
        this.f857a = i4;
        this.f858b = str;
        this.f859c = t0Var;
    }
}

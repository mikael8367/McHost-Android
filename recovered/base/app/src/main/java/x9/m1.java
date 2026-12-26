package x9;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f35634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f35636f;

    public /* synthetic */ m1(Object obj, String str, String str2, Object obj2, long j, int i4) {
        this.f35631a = i4;
        this.f35632b = str;
        this.f35633c = str2;
        this.f35635e = obj2;
        this.f35634d = j;
        this.f35636f = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f35631a) {
            case 0:
                String str = (String) this.f35633c;
                p1 p1Var = (p1) this.f35636f;
                String str2 = (String) this.f35632b;
                if (str2 != null) {
                    r2 r2Var = new r2(this.f35634d, (String) this.f35635e, str2);
                    z3 z3Var = p1Var.f35676a;
                    z3Var.h().x();
                    String str3 = z3Var.f35879c0;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    z3Var.f35879c0 = str;
                    z3Var.f35877b0 = r2Var;
                } else {
                    z3 z3Var2 = p1Var.f35676a;
                    z3Var2.h().x();
                    String str4 = z3Var2.f35879c0;
                    if (str4 == null || str4.equals(str)) {
                        z3Var2.f35879c0 = str;
                        z3Var2.f35877b0 = null;
                    }
                }
                break;
            case 1:
                k2 k2Var = (k2) this.f35636f;
                String str5 = (String) this.f35632b;
                String str6 = (String) this.f35633c;
                k2Var.K(this.f35634d, this.f35635e, str5, str6);
                break;
            default:
                Bundle bundle = (Bundle) this.f35632b;
                bundle.remove("screen_name");
                bundle.remove("screen_class");
                u2 u2Var = (u2) this.f35636f;
                e4 e4Var = ((j1) u2Var.f20791a).E;
                j1.j(e4Var);
                u2Var.E((r2) this.f35633c, (r2) this.f35635e, this.f35634d, true, e4Var.J("screen_view", bundle, null, false));
                break;
        }
    }

    public m1(u2 u2Var, Bundle bundle, r2 r2Var, r2 r2Var2, long j) {
        this.f35631a = 2;
        this.f35632b = bundle;
        this.f35633c = r2Var;
        this.f35635e = r2Var2;
        this.f35634d = j;
        Objects.requireNonNull(u2Var);
        this.f35636f = u2Var;
    }
}

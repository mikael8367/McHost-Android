package qf;

import android.app.Activity;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f30575b;

    public /* synthetic */ d(Activity activity, int i4) {
        this.f30574a = i4;
        this.f30575b = activity;
    }

    public final void a(ja.c cVar) {
        switch (this.f30574a) {
            case 0:
                e.f30600e = false;
                xg.h1 h1Var = e.f30602g;
                Boolean bool = Boolean.TRUE;
                h1Var.getClass();
                h1Var.k(null, bool);
                if (cVar != null) {
                    Log.w("MChostAds", "privacy_options_error code=" + cVar.f24908a);
                }
                e.a(this.f30575b);
                break;
            default:
                e.f30600e = false;
                if (cVar != null) {
                    Log.w("MChostAds", "consent_form_error code=" + cVar.f24908a);
                }
                e.a(this.f30575b);
                xg.h1 h1Var2 = e.f30602g;
                Boolean bool2 = Boolean.TRUE;
                h1Var2.getClass();
                h1Var2.k(null, bool2);
                break;
        }
    }
}

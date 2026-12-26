package jf;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import cf.rc;
import d1.h0;
import e3.a1;
import e3.b1;
import e3.c1;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f25028b;

    public /* synthetic */ g(View view, int i4) {
        this.f25027a = i4;
        this.f25028b = view;
    }

    @Override // kg.a
    public final Object invoke() {
        rc b1Var;
        switch (this.f25027a) {
            case 0:
                this.f25028b.performHapticFeedback(1);
                break;
            default:
                View view = this.f25028b;
                Context context = view.getContext();
                kotlin.jvm.internal.m.d(context, "null cannot be cast to non-null type android.app.Activity");
                Window window = ((Activity) context).getWindow();
                window.setStatusBarColor(h0.u(of.k.f28724a));
                window.setNavigationBarColor(h0.u(of.k.f28728e));
                r8.i iVar = new r8.i(view);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 35) {
                    b1Var = new c1(window, iVar);
                } else {
                    b1Var = i4 >= 30 ? new b1(window, iVar) : new a1(window, iVar);
                }
                b1Var.t();
                break;
        }
        return r.f34459a;
    }
}

package d;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.h0;
import androidx.lifecycle.t0;
import cf.j3;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class p extends Dialog implements androidx.lifecycle.v, c0, f5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.x f18936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f5.g f18937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f18938c;

    public p(Context context, int i4) {
        super(context, i4);
        this.f18937b = new f5.g(this);
        this.f18938c = new a0(new h0(this, 5));
    }

    public static void a(p pVar) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.m.f(view, "view");
        b();
        super.addContentView(view, layoutParams);
    }

    public final void b() {
        Window window = getWindow();
        kotlin.jvm.internal.m.c(window);
        View decorView = window.getDecorView();
        kotlin.jvm.internal.m.e(decorView, "window!!.decorView");
        t0.l(decorView, this);
        Window window2 = getWindow();
        kotlin.jvm.internal.m.c(window2);
        View decorView2 = window2.getDecorView();
        kotlin.jvm.internal.m.e(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        kotlin.jvm.internal.m.c(window3);
        View decorView3 = window3.getDecorView();
        kotlin.jvm.internal.m.e(decorView3, "window!!.decorView");
        j3.w(decorView3, this);
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        androidx.lifecycle.x xVar = this.f18936a;
        if (xVar != null) {
            return xVar;
        }
        androidx.lifecycle.x xVar2 = new androidx.lifecycle.x(this);
        this.f18936a = xVar2;
        return xVar2;
    }

    @Override // d.c0
    public final a0 getOnBackPressedDispatcher() {
        return this.f18938c;
    }

    @Override // f5.h
    public final f5.f getSavedStateRegistry() {
        return this.f18937b.f21603b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f18938c.c();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            kotlin.jvm.internal.m.e(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            a0 a0Var = this.f18938c;
            a0Var.getClass();
            a0Var.f18905e = onBackInvokedDispatcher;
            a0Var.d(a0Var.f18907g);
        }
        this.f18937b.b(bundle);
        androidx.lifecycle.x xVar = this.f18936a;
        if (xVar == null) {
            xVar = new androidx.lifecycle.x(this);
            this.f18936a = xVar;
        }
        xVar.f(androidx.lifecycle.n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        kotlin.jvm.internal.m.e(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f18937b.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        androidx.lifecycle.x xVar = this.f18936a;
        if (xVar == null) {
            xVar = new androidx.lifecycle.x(this);
            this.f18936a = xVar;
        }
        xVar.f(androidx.lifecycle.n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        androidx.lifecycle.x xVar = this.f18936a;
        if (xVar == null) {
            xVar = new androidx.lifecycle.x(this);
            this.f18936a = xVar;
        }
        xVar.f(androidx.lifecycle.n.ON_DESTROY);
        this.f18936a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i4) {
        b();
        super.setContentView(i4);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        b();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.m.f(view, "view");
        b();
        super.setContentView(view, layoutParams);
    }
}

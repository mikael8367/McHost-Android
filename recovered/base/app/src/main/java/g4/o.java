package g4;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.g1;
import androidx.lifecycle.h1;
import cf.pj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends pj implements h1, d.c0, g.j, f5.h, g0 {
    public final Handler C;
    public final c0 D;
    public final /* synthetic */ p E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f22036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f22037f;

    public o(p pVar) {
        this.E = pVar;
        Handler handler = new Handler();
        this.D = new c0();
        this.f22036e = pVar;
        this.f22037f = pVar;
        this.C = handler;
    }

    @Override // g.j
    public final g.i getActivityResultRegistry() {
        return this.E.getActivityResultRegistry();
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.E.f22039b;
    }

    @Override // d.c0
    public final d.a0 getOnBackPressedDispatcher() {
        return this.E.getOnBackPressedDispatcher();
    }

    @Override // f5.h
    public final f5.f getSavedStateRegistry() {
        return this.E.getSavedStateRegistry();
    }

    @Override // androidx.lifecycle.h1
    public final g1 getViewModelStore() {
        return this.E.getViewModelStore();
    }

    @Override // cf.pj
    public final View r(int i4) {
        return this.E.findViewById(i4);
    }

    @Override // cf.pj
    public final boolean s() {
        Window window = this.E.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // g4.g0
    public final void a() {
    }
}

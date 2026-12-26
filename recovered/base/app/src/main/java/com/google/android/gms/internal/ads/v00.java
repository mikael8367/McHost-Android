package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v00 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13729a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13731c;

    public v00(o10 o10Var, bx bxVar) {
        this.f13730b = bxVar;
        this.f13731c = o10Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f13729a) {
            case 0:
                ((o10) this.f13731c).k(view, (bx) this.f13730b, 10);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f13729a) {
            case 0:
                break;
            default:
                ((View) this.f13730b).removeOnAttachStateChangeListener(this);
                ((l0.m1) this.f13731c).r();
                break;
        }
    }

    public v00(View view, l0.m1 m1Var) {
        this.f13730b = view;
        this.f13731c = m1Var;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}

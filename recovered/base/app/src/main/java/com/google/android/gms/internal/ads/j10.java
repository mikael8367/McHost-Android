package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j10 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f9243b;

    public j10(k10 k10Var) {
        this.f9242a = 0;
        this.f9243b = new WeakReference(k10Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9242a) {
            case 0:
                k10 k10Var = (k10) this.f9243b.get();
                if (k10Var != null) {
                    k10Var.c0();
                }
                break;
            case 1:
                o80 o80Var = (o80) this.f9243b.get();
                if (o80Var != null) {
                    o80Var.v1(x70.Q);
                }
                break;
            default:
                o80 o80Var2 = (o80) this.f9243b.get();
                if (o80Var2 != null) {
                    o80Var2.v1(x70.P);
                }
                break;
        }
    }

    public /* synthetic */ j10(o80 o80Var, int i4) {
        this.f9242a = i4;
        switch (i4) {
            case 2:
                this.f9243b = new WeakReference(o80Var);
                break;
            default:
                this.f9243b = new WeakReference(o80Var);
                break;
        }
    }
}

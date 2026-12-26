package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Looper f11757b;

    public pw0(Context context, Looper looper) {
        this.f11756a = context;
        this.f11757b = looper;
    }

    public final void a(String str) {
        tw0 tw0VarZ = uw0.z();
        Context context = this.f11756a;
        String packageName = context.getPackageName();
        tw0VarZ.c();
        ((uw0) tw0VarZ.f6964b).A(packageName);
        tw0VarZ.c();
        ((uw0) tw0VarZ.f6964b).C(2);
        rw0 rw0VarZ = sw0.z();
        rw0VarZ.c();
        ((sw0) rw0VarZ.f6964b).B(str);
        rw0VarZ.c();
        ((sw0) rw0VarZ.f6964b).A();
        tw0VarZ.c();
        ((uw0) tw0VarZ.f6964b).B((sw0) rw0VarZ.e());
        ru0 ru0Var = new ru0(context, this.f11757b, (uw0) tw0VarZ.e());
        synchronized (ru0Var.f12523f) {
            try {
                if (!ru0Var.f12519b) {
                    ru0Var.f12519b = true;
                    ((ax0) ru0Var.f12521d).c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

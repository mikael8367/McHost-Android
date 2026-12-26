package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class db1 extends fa1 implements RunnableFuture {
    public volatile pa1 D;

    public db1(Callable callable) {
        this.D = new cb1(this, callable);
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        pa1 pa1Var;
        if (m() && (pa1Var = this.D) != null) {
            pa1Var.g();
        }
        this.D = null;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        pa1 pa1Var = this.D;
        if (pa1Var == null) {
            return super.h();
        }
        String string = pa1Var.toString();
        return a4.a.j(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        pa1 pa1Var = this.D;
        if (pa1Var != null) {
            pa1Var.run();
        }
        this.D = null;
    }
}

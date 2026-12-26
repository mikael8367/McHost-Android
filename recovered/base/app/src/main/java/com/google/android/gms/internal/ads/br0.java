package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class br0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedBlockingDeque f6660a = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable f6661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ra1 f6662c;

    public br0(jd0 jd0Var, ra1 ra1Var) {
        this.f6661b = jd0Var;
        this.f6662c = ra1Var;
    }

    public final synchronized void a(int i4) {
        LinkedBlockingDeque linkedBlockingDeque = this.f6660a;
        int size = i4 - linkedBlockingDeque.size();
        for (int i10 = 0; i10 < size; i10++) {
            linkedBlockingDeque.add(((jy) this.f6662c).I(this.f6661b));
        }
    }

    public final synchronized ListenableFuture b() {
        a(1);
        return (ListenableFuture) this.f6660a.poll();
    }
}

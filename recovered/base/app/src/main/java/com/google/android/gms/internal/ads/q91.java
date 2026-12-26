package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q91 extends s91 {
    @Override // com.google.android.gms.internal.ads.s91
    public final /* synthetic */ void t(Object obj) {
        n((ListenableFuture) obj);
    }

    @Override // com.google.android.gms.internal.ads.s91
    public final Object u(Object obj, Object obj2) {
        y91 y91Var = (y91) obj;
        ListenableFuture listenableFutureZza = y91Var.zza(obj2);
        if (listenableFutureZza != null) {
            return listenableFutureZza;
        }
        throw new NullPointerException(s80.L("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", y91Var));
    }
}

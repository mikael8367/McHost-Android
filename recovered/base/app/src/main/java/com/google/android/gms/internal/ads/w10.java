package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s10 f14029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final se0 f14030b;

    public w10(s10 s10Var, se0 se0Var) {
        this.f14029a = s10Var;
        this.f14030b = se0Var;
    }

    public final void a(Context context, a8.a aVar) {
        ul ulVar = yl.Vf;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            Executor threadPoolExecutor = ky.f9963a;
            if (((Boolean) wlVar2.a(yl.Xf)).booleanValue()) {
                v10 v10Var = new v10(((Integer) wlVar2.a(yl.Zf)).intValue());
                int iIntValue = ((Integer) wlVar2.a(yl.Yf)).intValue();
                threadPoolExecutor = new ThreadPoolExecutor(iIntValue, iIntValue, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), v10Var);
            }
            threadPoolExecutor.execute(new s1(5, this, context, aVar));
        }
    }
}

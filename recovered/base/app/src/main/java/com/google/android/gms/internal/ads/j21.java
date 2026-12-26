package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j21 extends kw0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a01 f9256f;

    public j21(Context context, ExecutorService executorService, a01 a01Var) {
        super(context, executorService, new TaskCompletionSource().getTask(), false);
        this.f9256f = a01Var;
    }

    @Override // com.google.android.gms.internal.ads.kw0
    public final void b(int i4, long j) {
        ((d01) this.f9256f).a(i4, j, null, null);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(Boolean.TRUE);
        taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.internal.ads.kw0
    public final void c(int i4, long j, Exception exc) {
        ((d01) this.f9256f).a(i4, j, exc, null);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(Boolean.TRUE);
        taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.internal.ads.kw0
    public final void d(int i4, String str) {
        ((d01) this.f9256f).a(i4, -1L, null, str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.setResult(Boolean.TRUE);
        taskCompletionSource.getTask();
    }
}

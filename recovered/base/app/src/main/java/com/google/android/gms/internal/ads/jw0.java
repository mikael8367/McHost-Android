package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f9515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f9516c;

    public /* synthetic */ jw0(Context context, TaskCompletionSource taskCompletionSource, int i4) {
        this.f9514a = i4;
        this.f9515b = context;
        this.f9516c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9514a) {
            case 0:
                this.f9516c.setResult(lx0.a(this.f9515b, "GLAS"));
                break;
            default:
                Context context = this.f9515b;
                TaskCompletionSource taskCompletionSource = this.f9516c;
                try {
                    y9.a.b(context);
                    taskCompletionSource.setResult(null);
                } catch (Exception e10) {
                    taskCompletionSource.setException(e10);
                }
                break;
        }
    }
}

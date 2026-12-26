package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x31 extends BroadcastReceiver implements q31, xz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f14421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14422c = true;

    public x31(Context context, ExecutorService executorService) {
        this.f14420a = context;
        this.f14421b = executorService;
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
        boolean z2;
        synchronized (this) {
            z2 = this.f14422c;
        }
        map.put("up", Boolean.valueOf(z2));
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
        boolean z2;
        synchronized (this) {
            z2 = this.f14422c;
        }
        map.put("up", Boolean.valueOf(z2));
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void c(HashMap map, Context context, View view) {
        boolean z2;
        synchronized (this) {
            z2 = this.f14422c;
        }
        map.put("up", Boolean.valueOf(z2));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            synchronized (this) {
                this.f14422c = true;
            }
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            synchronized (this) {
                this.f14422c = false;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        return r41.F(this.f14421b, new to0(this, 8));
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u31 implements q31, xz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f13470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public NetworkCapabilities f13471c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Network f13472d = null;

    public u31(Context context, ExecutorService executorService) {
        this.f13469a = context;
        this.f13470b = executorService;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[Catch: all -> 0x0019, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x000a, B:9:0x000e, B:11:0x0015, B:15:0x001b, B:17:0x0024, B:19:0x0028, B:21:0x0031, B:23:0x0035), top: B:34:0x000a }] */
    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
        NetworkCapabilities networkCapabilities;
        long j;
        synchronized (this) {
            networkCapabilities = this.f13471c;
        }
        map.put("ntc", networkCapabilities);
        synchronized (this) {
            try {
                NetworkCapabilities networkCapabilities2 = this.f13471c;
                if (networkCapabilities2 != null) {
                    if (networkCapabilities2.hasTransport(4)) {
                        j = 2;
                    } else if (this.f13471c.hasTransport(1)) {
                        j = 1;
                    } else {
                        j = this.f13471c.hasTransport(0) ? 0L : -1L;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        map.put("nt", Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        db1 db1Var = new db1(Executors.callable(new wr0(this, 9), null));
        this.f13470b.execute(db1Var);
        return db1Var;
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void c(HashMap map, Context context, View view) {
    }
}

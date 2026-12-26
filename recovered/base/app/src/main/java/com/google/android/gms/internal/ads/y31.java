package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y31 implements q31, xz0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f14751g = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f14753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14754c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14755d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14756e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14757f = false;

    public y31(Context context, ExecutorService executorService, String[] strArr) {
        this.f14752a = context;
        this.f14753b = executorService;
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
        d();
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
        long j;
        long j10;
        d();
        synchronized (this) {
            try {
                j = this.f14757f ? this.f14755d - this.f14754c : -1L;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        map.put("vs", Long.valueOf(j));
        synchronized (this) {
            j10 = this.f14756e;
            this.f14756e = -1L;
        }
        map.put("vf", Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void c(HashMap map, Context context, View view) {
        d();
    }

    public final void d() {
        synchronized (this) {
            try {
                if (this.f14757f) {
                    this.f14755d = System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        if (Build.VERSION.SDK_INT < 30) {
            return na1.f10830b;
        }
        db1 db1Var = new db1(Executors.callable(new wr0(this, 10), null));
        this.f14753b.execute(db1Var);
        return db1Var;
    }
}

package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pg {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f11647e = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11651d;

    public static pg a(Context context, Executor executor) {
        String[] strArr = f11647e;
        pg pgVar = new pg();
        pgVar.f11648a = 0L;
        pgVar.f11649b = 0L;
        pgVar.f11650c = -1L;
        pgVar.f11651d = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ((AppOpsManager) context.getSystemService("appops")).startWatchingActive(strArr, executor, new ng(pgVar, 0));
            } catch (IllegalArgumentException | NoSuchMethodError unused) {
            }
        }
        return pgVar;
    }
}

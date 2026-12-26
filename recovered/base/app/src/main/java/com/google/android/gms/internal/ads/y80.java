package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y80 implements f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14795b;

    public /* synthetic */ y80(String str, String str2) {
        this.f14794a = str;
        this.f14795b = str2;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((q7.d) obj).c(this.f14794a, this.f14795b);
    }

    public y80(String str) {
        this.f14794a = "LibraryVersion";
        this.f14795b = (str == null || str.length() <= 0) ? null : str;
    }

    public y80(Context context) {
        String packageName = context.getPackageName();
        w8.z.e(packageName);
        this.f14794a = packageName;
        try {
            byte[] bArrH = b9.b.h(context, packageName);
            if (bArrH == null) {
                Log.e("FBA-PackageInfo", "single cert required: " + packageName);
                this.f14795b = null;
                return;
            }
            this.f14795b = b9.b.c(bArrH);
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("FBA-PackageInfo", "no pkg: " + packageName);
            this.f14795b = null;
        }
    }
}

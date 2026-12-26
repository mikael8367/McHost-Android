package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ix implements ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9198d;

    public ix(Context context, String str) {
        this.f9195a = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f9197c = str;
        this.f9198d = false;
        this.f9196b = new Object();
    }

    public final void b(boolean z2) {
        u7.k kVar = u7.k.C;
        kx kxVar = kVar.f33330y;
        Context context = this.f9195a;
        if (kxVar.a(context)) {
            synchronized (this.f9196b) {
                try {
                    if (this.f9198d == z2) {
                        return;
                    }
                    this.f9198d = z2;
                    String str = this.f9197c;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.f9198d) {
                        kx kxVar2 = kVar.f33330y;
                        if (kxVar2.a(context)) {
                            kxVar2.j(context, str, "beginAdUnitExposure");
                        }
                    } else {
                        kx kxVar3 = kVar.f33330y;
                        if (kxVar3.a(context)) {
                            kxVar3.j(context, str, "endAdUnitExposure");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final void s(di diVar) {
        b(diVar.j);
    }
}

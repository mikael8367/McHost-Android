package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fv0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile fv0 f8097d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Boolean f8098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Boolean f8099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8100c;

    public fv0(Context context) {
        this.f8100c = context;
        b();
    }

    public static fv0 a(Context context) {
        if (f8097d == null) {
            synchronized (fv0.class) {
                try {
                    if (f8097d == null) {
                        f8097d = new fv0(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f8097d;
    }

    public final boolean b() {
        if (this.f8098a != null) {
            return this.f8098a.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f8098a != null) {
                    return this.f8098a.booleanValue();
                }
                boolean z2 = false;
                if (this.f8100c != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30) {
                    z2 = true;
                }
                this.f8098a = Boolean.valueOf(z2);
                return z2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

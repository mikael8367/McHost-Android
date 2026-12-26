package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ng implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10889b;

    public /* synthetic */ ng(Object obj, int i4) {
        this.f10888a = i4;
        this.f10889b = obj;
    }

    public final void onOpActiveChanged(String str, int i4, String str2, boolean z2) {
        switch (this.f10888a) {
            case 0:
                if (z2) {
                    pg pgVar = (pg) this.f10889b;
                    pgVar.f11648a = System.currentTimeMillis();
                    pgVar.f11651d = true;
                    return;
                }
                pg pgVar2 = (pg) this.f10889b;
                long j = pgVar2.f11649b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j > 0) {
                    long j10 = pgVar2.f11649b;
                    if (jCurrentTimeMillis >= j10) {
                        pgVar2.f11650c = jCurrentTimeMillis - j10;
                    }
                }
                pgVar2.f11651d = false;
                return;
            default:
                y31 y31Var = (y31) this.f10889b;
                synchronized (y31Var) {
                    try {
                        if (z2) {
                            y31Var.f14754c = System.currentTimeMillis();
                            y31Var.f14757f = true;
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            long j11 = y31Var.f14755d;
                            if (j11 > 0 && jCurrentTimeMillis2 >= j11) {
                                y31Var.f14756e = jCurrentTimeMillis2 - j11;
                            }
                            y31Var.f14757f = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}

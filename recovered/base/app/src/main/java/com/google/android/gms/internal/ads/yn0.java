package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yn0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qy0 f15337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final qy0 f15338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15341e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15342f;

    public yn0(qy0 qy0Var, qy0 qy0Var2, boolean z2, boolean z8, boolean z10) {
        this.f15337a = qy0Var;
        this.f15338b = qy0Var2;
        this.f15339c = z2;
        this.f15340d = z8;
        this.f15342f = z10;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026 A[DONT_INVERT] */
    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        String str;
        long j;
        String str2;
        long j10;
        Bundle bundle = (Bundle) obj;
        if (this.f15341e) {
            return;
        }
        Bundle bundleC = tt.c(bundle, "pii");
        boolean z2 = this.f15342f;
        if (!z2) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.i4)).booleanValue()) {
                qy0 qy0Var = this.f15337a;
                str2 = qy0Var.f12194a;
                j10 = qy0Var.f12195b;
                if (str2 != null) {
                    bundleC.putString("paidv1_id_android", str2);
                    bundleC.putLong("paidv1_creation_time_android", j10);
                }
            } else if (z2) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15062k4)).booleanValue()) {
                    qy0 qy0Var2 = this.f15337a;
                    str2 = qy0Var2.f12194a;
                    j10 = qy0Var2.f12195b;
                    if (str2 != null && j10 > 0) {
                        bundleC.putString("paidv1_id_android", str2);
                        bundleC.putLong("paidv1_creation_time_android", j10);
                    }
                }
            }
        } else if (z2) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15062k4)).booleanValue()) {
                qy0 qy0Var3 = this.f15337a;
                str2 = qy0Var3.f12194a;
                j10 = qy0Var3.f12195b;
                if (str2 != null) {
                    bundleC.putString("paidv1_id_android", str2);
                    bundleC.putLong("paidv1_creation_time_android", j10);
                }
            }
        }
        if (!z2) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15045j4)).booleanValue()) {
                qy0 qy0Var4 = this.f15338b;
                str = qy0Var4.f12194a;
                j = qy0Var4.f12195b;
                if (str != null) {
                    bundleC.putString("paidv2_id_android", str);
                    bundleC.putLong("paidv2_creation_time_android", j);
                }
                bundleC.putBoolean("paidv2_pub_option_android", this.f15339c);
                bundleC.putBoolean("paidv2_user_option_android", this.f15340d);
            } else if (z2) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15080l4)).booleanValue()) {
                    qy0 qy0Var5 = this.f15338b;
                    str = qy0Var5.f12194a;
                    j = qy0Var5.f12195b;
                    if (str != null && j > 0) {
                        bundleC.putString("paidv2_id_android", str);
                        bundleC.putLong("paidv2_creation_time_android", j);
                    }
                    bundleC.putBoolean("paidv2_pub_option_android", this.f15339c);
                    bundleC.putBoolean("paidv2_user_option_android", this.f15340d);
                }
            }
        } else if (z2) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15080l4)).booleanValue()) {
                qy0 qy0Var6 = this.f15338b;
                str = qy0Var6.f12194a;
                j = qy0Var6.f12195b;
                if (str != null) {
                    bundleC.putString("paidv2_id_android", str);
                    bundleC.putLong("paidv2_creation_time_android", j);
                }
                bundleC.putBoolean("paidv2_pub_option_android", this.f15339c);
                bundleC.putBoolean("paidv2_user_option_android", this.f15340d);
            }
        }
        if (bundleC.isEmpty()) {
            return;
        }
        bundle.putBundle("pii", bundleC);
    }

    public yn0(boolean z2) {
        this.f15342f = z2;
    }
}

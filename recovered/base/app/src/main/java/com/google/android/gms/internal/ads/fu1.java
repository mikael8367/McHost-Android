package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jy1 f8093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jy1 f8094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8096e;

    public fu1(String str, jy1 jy1Var, jy1 jy1Var2, int i4, int i10) {
        boolean z2;
        if (i4 != 0) {
            z2 = false;
            if (i10 == 0) {
                i10 = 0;
                z2 = true;
            }
        } else {
            z2 = true;
        }
        iz.l(z2);
        iz.l(true ^ TextUtils.isEmpty(str));
        this.f8092a = str;
        this.f8093b = jy1Var;
        jy1Var2.getClass();
        this.f8094c = jy1Var2;
        this.f8095d = i4;
        this.f8096e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fu1.class == obj.getClass()) {
            fu1 fu1Var = (fu1) obj;
            if (this.f8095d == fu1Var.f8095d && this.f8096e == fu1Var.f8096e && this.f8092a.equals(fu1Var.f8092a) && this.f8093b.equals(fu1Var.f8093b) && this.f8094c.equals(fu1Var.f8094c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8094c.hashCode() + ((this.f8093b.hashCode() + ((this.f8092a.hashCode() + ((((this.f8095d + 527) * 31) + this.f8096e) * 31)) * 31)) * 31);
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10003b;

    public l02(int i4, boolean z2) {
        this.f10002a = i4;
        this.f10003b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l02.class != obj.getClass()) {
            return false;
        }
        l02 l02Var = (l02) obj;
        return this.f10002a == l02Var.f10002a && this.f10003b == l02Var.f10003b;
    }

    public final int hashCode() {
        return (this.f10002a * 31) + (this.f10003b ? 1 : 0);
    }
}

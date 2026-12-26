package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f8665c;

    public hi0(String str, String str2, Drawable drawable) {
        this.f8663a = str;
        if (str2 == null) {
            throw new NullPointerException("Null imageUrl");
        }
        this.f8664b = str2;
        this.f8665c = drawable;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof hi0) {
            hi0 hi0Var = (hi0) obj;
            Drawable drawable2 = hi0Var.f8665c;
            String str = hi0Var.f8663a;
            String str2 = this.f8663a;
            if (str2 != null ? str2.equals(str) : str == null) {
                if (this.f8664b.equals(hi0Var.f8664b) && ((drawable = this.f8665c) != null ? drawable.equals(drawable2) : drawable2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8663a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f8664b.hashCode();
        Drawable drawable = this.f8665c;
        return (drawable != null ? drawable.hashCode() : 0) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8665c);
        String str = this.f8663a;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        String str2 = this.f8664b;
        StringBuilder sb2 = new StringBuilder(str2.length() + length + 42 + 7 + length2 + 1);
        a4.a.u(sb2, "OfflineAdAssets{advertiserName=", str, ", imageUrl=", str2);
        return a4.a.j(sb2, ", icon=", strValueOf, "}");
    }
}

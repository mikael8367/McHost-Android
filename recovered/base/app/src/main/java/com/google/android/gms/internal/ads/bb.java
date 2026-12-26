package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6531b;

    public bb(String str, String str2) {
        this.f6530a = str;
        this.f6531b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bb.class == obj.getClass()) {
            bb bbVar = (bb) obj;
            if (TextUtils.equals(this.f6530a, bbVar.f6530a) && TextUtils.equals(this.f6531b, bbVar.f6531b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6531b.hashCode() + (this.f6530a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.f6530a;
        int length = String.valueOf(str).length();
        String str2 = this.f6531b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(str2).length() + 1);
        a4.a.u(sb2, "Header[name=", str, ",value=", str2);
        sb2.append("]");
        return sb2.toString();
    }
}

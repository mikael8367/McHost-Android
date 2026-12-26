package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6787d;

    public c5(String str, String str2, String str3) {
        super("----");
        this.f6785b = str;
        this.f6786c = str2;
        this.f6787d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c5.class == obj.getClass()) {
            c5 c5Var = (c5) obj;
            if (Objects.equals(this.f6786c, c5Var.f6786c) && Objects.equals(this.f6785b, c5Var.f6785b) && Objects.equals(this.f6787d, c5Var.f6787d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6787d.hashCode() + ((this.f6786c.hashCode() + ((this.f6785b.hashCode() + 527) * 31)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length() + 9;
        String str2 = this.f6785b;
        int length2 = str2.length() + length + 14;
        String str3 = this.f6786c;
        StringBuilder sb2 = new StringBuilder(str3.length() + length2);
        a4.a.u(sb2, str, ": domain=", str2, ", description=");
        sb2.append(str3);
        return sb2.toString();
    }
}

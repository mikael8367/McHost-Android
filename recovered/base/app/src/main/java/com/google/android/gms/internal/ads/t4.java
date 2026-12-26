package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t4 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f13097e;

    public t4(String str, String str2, int i4, byte[] bArr) {
        super("APIC");
        this.f13094b = str;
        this.f13095c = str2;
        this.f13096d = i4;
        this.f13097e = bArr;
    }

    @Override // com.google.android.gms.internal.ads.m7
    public final void a(h6 h6Var) {
        h6Var.a(this.f13096d, this.f13097e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t4.class == obj.getClass()) {
            t4 t4Var = (t4) obj;
            if (this.f13096d == t4Var.f13096d && Objects.equals(this.f13094b, t4Var.f13094b) && Objects.equals(this.f13095c, t4Var.f13095c) && Arrays.equals(this.f13097e, t4Var.f13097e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f13094b;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.f13095c;
        return Arrays.hashCode(this.f13097e) + ((((((this.f13096d + 527) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length();
        String str2 = this.f13094b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f13095c;
        StringBuilder sb2 = new StringBuilder(length + 11 + length2 + 14 + String.valueOf(str3).length());
        a4.a.u(sb2, str, ": mimeType=", str2, ", description=");
        sb2.append(str3);
        return sb2.toString();
    }
}

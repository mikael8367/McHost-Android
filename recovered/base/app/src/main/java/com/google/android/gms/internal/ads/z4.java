package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z4 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f15547e;

    public z4(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f15544b = str;
        this.f15545c = str2;
        this.f15546d = str3;
        this.f15547e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z4.class == obj.getClass()) {
            z4 z4Var = (z4) obj;
            if (Objects.equals(this.f15544b, z4Var.f15544b) && Objects.equals(this.f15545c, z4Var.f15545c) && Objects.equals(this.f15546d, z4Var.f15546d) && Arrays.equals(this.f15547e, z4Var.f15547e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f15544b;
        return Arrays.hashCode(this.f15547e) + ((this.f15546d.hashCode() + ((this.f15545c.hashCode() + (((str != null ? str.hashCode() : 0) + 527) * 31)) * 31)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length();
        String str2 = this.f15544b;
        int iB = l.c.b(length, 11, String.valueOf(str2).length(), 11);
        String str3 = this.f15545c;
        int length2 = str3.length() + iB + 14;
        String str4 = this.f15546d;
        StringBuilder sb2 = new StringBuilder(str4.length() + length2);
        a4.a.u(sb2, str, ": mimeType=", str2, ", filename=");
        return a4.a.j(sb2, str3, ", description=", str4);
    }
}

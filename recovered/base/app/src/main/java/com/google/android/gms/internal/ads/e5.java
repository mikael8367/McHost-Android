package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e5 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f7558c;

    public e5(String str, byte[] bArr) {
        super("PRIV");
        this.f7557b = str;
        this.f7558c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e5.class == obj.getClass()) {
            e5 e5Var = (e5) obj;
            if (Objects.equals(this.f7557b, e5Var.f7557b) && Arrays.equals(this.f7558c, e5Var.f7558c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7558c) + ((this.f7557b.hashCode() + 527) * 31);
    }

    @Override // com.google.android.gms.internal.ads.a5
    public final String toString() {
        String str = this.f6140a;
        int length = String.valueOf(str).length() + 8;
        String str2 = this.f7557b;
        return a4.a.j(new StringBuilder(str2.length() + length), str, ": owner=", str2);
    }
}

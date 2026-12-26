package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u4 extends a5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f13473b;

    public u4(String str, byte[] bArr) {
        super(str);
        this.f13473b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u4.class == obj.getClass()) {
            u4 u4Var = (u4) obj;
            if (this.f6140a.equals(u4Var.f6140a) && Arrays.equals(this.f13473b, u4Var.f13473b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f13473b) + ((this.f6140a.hashCode() + 527) * 31);
    }
}

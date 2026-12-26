package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i5 extends j5 {
    @Override // com.google.android.gms.internal.consent_sdk.j5
    public final byte a(int i4) {
        if (((47 - (i4 + 1)) | i4) >= 0) {
            return this.f15983b[i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(l.c.e(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(s.f0.n("Index > length: ", i4, ", 47"));
    }

    @Override // com.google.android.gms.internal.consent_sdk.j5
    public final byte b(int i4) {
        return this.f15983b[i4];
    }

    @Override // com.google.android.gms.internal.consent_sdk.j5
    public final int d() {
        return 47;
    }
}

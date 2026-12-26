package com.google.android.recaptcha.internal;

import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzkz extends zzlc {
    private final int zzc;

    public zzkz(byte[] bArr, int i4, int i10) {
        super(bArr);
        zzle.zzi(0, i10, bArr.length);
        this.zzc = i10;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zza(int i4) {
        int i10 = this.zzc;
        if (((i10 - (i4 + 1)) | i4) >= 0) {
            return ((zzlc) this).zza[i4];
        }
        if (i4 < 0) {
            throw new ArrayIndexOutOfBoundsException(c.e(i4, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a.k("Index > length: ", i4, i10, ", "));
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zzb(int i4) {
        return ((zzlc) this).zza[i4];
    }

    @Override // com.google.android.recaptcha.internal.zzlc
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final void zze(byte[] bArr, int i4, int i10, int i11) {
        System.arraycopy(((zzlc) this).zza, 0, bArr, 0, i11);
    }
}

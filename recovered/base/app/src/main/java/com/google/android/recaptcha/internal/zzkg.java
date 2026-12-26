package com.google.android.recaptcha.internal;

import java.math.RoundingMode;
import java.util.Objects;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
class zzkg extends zzkh {
    final zzkd zza;
    final Character zzb;

    public zzkg(zzkd zzkdVar, Character ch2) {
        this.zza = zzkdVar;
        if (ch2 != null && zzkdVar.zzd('=')) {
            throw new IllegalArgumentException(zzji.zza("Padding character %s was already in alphabet", ch2));
        }
        this.zzb = ch2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzkg) {
            zzkg zzkgVar = (zzkg) obj;
            if (this.zza.equals(zzkgVar.zza) && Objects.equals(this.zzb, zzkgVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch2 = this.zzb;
        return Objects.hashCode(ch2) ^ this.zza.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.zza);
        if (8 % this.zza.zzb != 0) {
            if (this.zzb == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.zzb);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public int zza(byte[] bArr, CharSequence charSequence) throws zzkf {
        zzkd zzkdVar;
        CharSequence charSequenceZze = zze(charSequence);
        if (!this.zza.zzc(charSequenceZze.length())) {
            throw new zzkf(c.e(charSequenceZze.length(), "Invalid input length "));
        }
        int i4 = 0;
        int i10 = 0;
        while (i4 < charSequenceZze.length()) {
            long jZzb = 0;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                zzkdVar = this.zza;
                if (i11 >= zzkdVar.zzc) {
                    break;
                }
                jZzb <<= zzkdVar.zzb;
                if (i4 + i11 < charSequenceZze.length()) {
                    jZzb |= (long) this.zza.zzb(charSequenceZze.charAt(i12 + i4));
                    i12++;
                }
                i11++;
            }
            int i13 = zzkdVar.zzd;
            int i14 = i12 * zzkdVar.zzb;
            int i15 = (i13 - 1) * 8;
            while (i15 >= (i13 * 8) - i14) {
                bArr[i10] = (byte) ((jZzb >>> i15) & 255);
                i15 -= 8;
                i10++;
            }
            i4 += this.zza.zzc;
        }
        return i10;
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public void zzb(Appendable appendable, byte[] bArr, int i4, int i10) {
        int i11 = 0;
        zzjf.zzd(0, i10, bArr.length);
        while (i11 < i10) {
            zzf(appendable, bArr, i11, Math.min(this.zza.zzd, i10 - i11));
            i11 += this.zza.zzd;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzc(int i4) {
        return (int) (((((long) this.zza.zzb) * ((long) i4)) + 7) / 8);
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzd(int i4) {
        zzkd zzkdVar = this.zza;
        return zzkdVar.zzc * zzkj.zza(i4, zzkdVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final CharSequence zze(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzb == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final void zzf(Appendable appendable, byte[] bArr, int i4, int i10) {
        zzjf.zzd(i4, i4 + i10, bArr.length);
        int i11 = 0;
        zzjf.zza(i10 <= this.zza.zzd);
        long j = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            j = (j | ((long) (bArr[i4 + i12] & 255))) << 8;
        }
        int i13 = (i10 + 1) * 8;
        zzkd zzkdVar = this.zza;
        while (i11 < i10 * 8) {
            long j10 = j >>> ((i13 - zzkdVar.zzb) - i11);
            zzkd zzkdVar2 = this.zza;
            appendable.append(zzkdVar2.zza(((int) j10) & zzkdVar2.zza));
            i11 += this.zza.zzb;
        }
        if (this.zzb != null) {
            while (i11 < this.zza.zzd * 8) {
                this.zzb.getClass();
                appendable.append('=');
                i11 += this.zza.zzb;
            }
        }
    }

    public zzkg(String str, String str2, Character ch2) {
        this(new zzkd(str, str2.toCharArray()), ch2);
    }
}

package na;

import cf.nh;
import cf.sj;
import cf.th;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f28431c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f28433b;

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        f28431c = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new b();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public d(a aVar, Character ch2) {
        boolean z2;
        this.f28432a = aVar;
        if (ch2 != null) {
            char cCharValue = ch2.charValue();
            byte[] bArr = aVar.f28429g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        th.j(z2, "Padding character %s was already in alphabet", ch2);
        this.f28433b = ch2;
    }

    public final String a(byte[] bArr) {
        int length = bArr.length;
        th.o(0, length, bArr.length);
        a aVar = this.f28432a;
        int i4 = aVar.f28427e;
        int i10 = aVar.f28428f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(sj.e(length, i10) * i4);
        try {
            c(sb2, bArr, length);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void b(StringBuilder sb2, byte[] bArr, int i4, int i10) {
        th.o(i4, i4 + i10, bArr.length);
        a aVar = this.f28432a;
        int i11 = aVar.f28428f;
        int i12 = aVar.f28426d;
        int i13 = 0;
        th.i(i10 <= i11);
        long j = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            j = (j | ((long) (bArr[i4 + i14] & 255))) << 8;
        }
        int i15 = ((i10 + 1) * 8) - i12;
        while (i13 < i10 * 8) {
            sb2.append(aVar.f28424b[((int) (j >>> (i15 - i13))) & aVar.f28425c]);
            i13 += i12;
        }
        Character ch2 = this.f28433b;
        if (ch2 != null) {
            while (i13 < aVar.f28428f * 8) {
                sb2.append(ch2.charValue());
                i13 += i12;
            }
        }
    }

    public void c(StringBuilder sb2, byte[] bArr, int i4) {
        int i10 = 0;
        th.o(0, i4, bArr.length);
        while (i10 < i4) {
            a aVar = this.f28432a;
            b(sb2, bArr, i10, Math.min(aVar.f28428f, i4 - i10));
            i10 += aVar.f28428f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f28432a.equals(dVar.f28432a) && nh.f(this.f28433b, dVar.f28433b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28432a.f28424b) ^ Arrays.hashCode(new Object[]{this.f28433b});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        a aVar = this.f28432a;
        sb2.append(aVar.f28423a);
        if (8 % aVar.f28426d != 0) {
            Character ch2 = this.f28433b;
            if (ch2 == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(ch2);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public d(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}

package q9;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f30390d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f30391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Character f30392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d0 f30393c;

    static {
        new c0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new d0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new d0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f30390d = new b0(new a0("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public d0(a0 a0Var, Character ch2) {
        this.f30391a = a0Var;
        if (ch2 != null) {
            byte[] bArr = a0Var.f30385g;
            if (bArr.length > 61 && bArr[61] != -1) {
                throw new IllegalArgumentException(a.c("Padding character %s was already in alphabet", ch2));
            }
        }
        this.f30392b = ch2;
    }

    public void a(StringBuilder sb2, byte[] bArr, int i4) {
        int i10 = 0;
        a.m(0, i4, bArr.length);
        while (i10 < i4) {
            a0 a0Var = this.f30391a;
            b(sb2, bArr, i10, Math.min(a0Var.f30384f, i4 - i10));
            i10 += a0Var.f30384f;
        }
    }

    public final void b(StringBuilder sb2, byte[] bArr, int i4, int i10) {
        a.m(i4, i4 + i10, bArr.length);
        a0 a0Var = this.f30391a;
        int i11 = a0Var.f30384f;
        int i12 = a0Var.f30382d;
        if (i10 > i11) {
            throw new IllegalArgumentException();
        }
        int i13 = 0;
        long j = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            j = (j | ((long) (bArr[i4 + i14] & 255))) << 8;
        }
        int i15 = (i10 + 1) * 8;
        while (i13 < i10 * 8) {
            sb2.append(a0Var.f30380b[((int) (j >>> ((i15 - i12) - i13))) & a0Var.f30381c]);
            i13 += i12;
        }
        if (this.f30392b != null) {
            while (i13 < a0Var.f30384f * 8) {
                sb2.append('=');
                i13 += i12;
            }
        }
    }

    public final String c(int i4, byte[] bArr) {
        a.m(0, i4, bArr.length);
        a0 a0Var = this.f30391a;
        int i10 = a0Var.f30384f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(a0Var.f30383e * a.a(i4, i10));
        try {
            a(sb2, bArr, i4);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (this.f30391a.equals(d0Var.f30391a) && Objects.equals(this.f30392b, d0Var.f30392b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f30391a.hashCode() ^ Objects.hashCode(this.f30392b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        a0 a0Var = this.f30391a;
        sb2.append(a0Var);
        if (8 % a0Var.f30382d != 0) {
            Character ch2 = this.f30392b;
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

    public d0(String str, String str2) {
        this(new a0(str, str2.toCharArray()), (Character) '=');
    }
}

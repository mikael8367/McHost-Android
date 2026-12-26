package jj;

import bb.m;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringReader f25122b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25125e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25127g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25128h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25129i = 0;
    public int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25121a = "'reader'";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f25123c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25124d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25126f = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final char[] f25130k = new char[1024];

    public b(StringReader stringReader) {
        this.f25122b = stringReader;
    }

    public final boolean a(int i4) {
        if (!this.f25126f && this.f25125e + i4 >= this.f25124d) {
            String str = this.f25121a;
            StringReader stringReader = this.f25122b;
            char[] cArr = this.f25130k;
            try {
                int i10 = stringReader.read(cArr, 0, cArr.length - 1);
                if (i10 > 0) {
                    int i11 = this.f25124d;
                    int i12 = this.f25125e;
                    int i13 = i11 - i12;
                    this.f25123c = Arrays.copyOfRange(this.f25123c, i12, i11 + i10);
                    int i14 = i10 - 1;
                    if (Character.isHighSurrogate(cArr[i14])) {
                        if (stringReader.read(cArr, i10, 1) == -1) {
                            throw new a(str, this.f25127g + i10, cArr[i14], "The last char is HighSurrogate (no LowSurrogate detected).");
                        }
                        i10++;
                    }
                    int iCharCount = 0;
                    int i15 = 32;
                    while (iCharCount < i10) {
                        int iCodePointAt = Character.codePointAt(cArr, iCharCount);
                        this.f25123c[i13] = iCodePointAt;
                        if ((iCodePointAt >= 32 && iCodePointAt <= 126) || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 13 || iCodePointAt == 133 || ((iCodePointAt >= 160 && iCodePointAt <= 55295) || ((iCodePointAt >= 57344 && iCodePointAt <= 65533) || (iCodePointAt >= 65536 && iCodePointAt <= 1114111)))) {
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            iCharCount = i10;
                            i15 = iCodePointAt;
                        }
                        i13++;
                    }
                    this.f25124d = i13;
                    this.f25125e = 0;
                    if (i15 != 32) {
                        throw new a(str, (this.f25127g + i13) - 1, i15, "special characters are not allowed");
                    }
                } else {
                    this.f25126f = true;
                }
            } catch (IOException e10) {
                throw new m(1, e10);
            }
        }
        return this.f25125e + i4 < this.f25124d;
    }

    public final void b(int i4) {
        for (int i10 = 0; i10 < i4 && a(0); i10++) {
            int[] iArr = this.f25123c;
            int i11 = this.f25125e;
            this.f25125e = i11 + 1;
            int i12 = iArr[i11];
            this.f25127g++;
            this.f25128h++;
            if (mj.a.f28238d.a(i12) || (i12 == 13 && a(0) && this.f25123c[this.f25125e] != 10)) {
                this.f25129i++;
                this.j = 0;
            } else if (i12 != 65279) {
                this.j++;
            }
        }
    }

    public final bj.a c() {
        return new bj.a(this.f25121a, this.f25129i, this.j, this.f25123c, this.f25125e);
    }

    public final int d() {
        if (a(0)) {
            return this.f25123c[this.f25125e];
        }
        return 0;
    }

    public final int e(int i4) {
        if (a(i4)) {
            return this.f25123c[this.f25125e + i4];
        }
        return 0;
    }

    public final String f(int i4) {
        if (i4 == 0) {
            return "";
        }
        if (a(i4)) {
            return new String(this.f25123c, this.f25125e, i4);
        }
        int[] iArr = this.f25123c;
        int i10 = this.f25125e;
        return new String(iArr, i10, Math.min(i4, this.f25124d - i10));
    }

    public final String g(int i4) {
        String strF = f(i4);
        this.f25125e += i4;
        this.f25127g += i4;
        this.f25128h += i4;
        this.j += i4;
        return strF;
    }
}

package bj;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f2918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2919e;

    public a(String str, int i4, int i10, int[] iArr, int i11) {
        this.f2915a = str;
        this.f2916b = i4;
        this.f2917c = i10;
        this.f2918d = iArr;
        this.f2919e = i11;
    }

    public final String toString() {
        String str;
        int[] iArr;
        String str2;
        float f10 = (75 / 2.0f) - 1.0f;
        int i4 = this.f2919e;
        int i10 = i4;
        while (true) {
            str = " ... ";
            iArr = this.f2918d;
            if (i10 > 0) {
                if (!mj.a.f28239e.a(iArr[i10 - 1])) {
                    int i11 = i10 - 1;
                    if (i4 - i11 > f10) {
                        i10 += 4;
                        str2 = " ... ";
                        break;
                    }
                    i10 = i11;
                }
            }
            str2 = "";
            break;
        }
        int i12 = i4;
        while (true) {
            if (i12 < iArr.length) {
                if (!mj.a.f28239e.a(iArr[i12])) {
                    int i13 = i12 + 1;
                    if (i13 - i4 > f10) {
                        i12 -= 4;
                        break;
                    }
                    i12 = i13;
                }
            }
            str = "";
            break;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i14 = 0; i14 < 4; i14++) {
            sb2.append(" ");
        }
        sb2.append(str2);
        for (int i15 = i10; i15 < i12; i15++) {
            sb2.appendCodePoint(iArr[i15]);
        }
        sb2.append(str);
        sb2.append("\n");
        for (int i16 = 0; i16 < str2.length() + ((4 + i4) - i10); i16++) {
            sb2.append(" ");
        }
        sb2.append("^");
        return " in " + this.f2915a + ", line " + (this.f2916b + 1) + ", column " + (this.f2917c + 1) + ":\n" + sb2.toString();
    }
}

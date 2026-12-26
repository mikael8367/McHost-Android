package wd;

import id.m;
import id.n;
import id.o;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f34957c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f34958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f34959b;

    public i(int i4) {
        switch (i4) {
            case 1:
                this.f34958a = new int[4];
                this.f34959b = new StringBuilder();
                break;
            default:
                this.f34958a = new int[4];
                this.f34959b = new StringBuilder();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:67:0x011d  */
    public m a(int i4, od.a aVar, int[] iArr) throws id.i {
        String str;
        String str2;
        EnumMap enumMap;
        StringBuilder sb2 = this.f34959b;
        sb2.setLength(0);
        int[] iArr2 = this.f34958a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        byte b10 = 2;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i10 = aVar.f28605b;
        int iG = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 5 && iG < i10; i12++) {
            int i13 = k.i(aVar, iArr2, iG, k.f34966g);
            sb2.append((char) ((i13 % 10) + 48));
            for (int i14 : iArr2) {
                iG += i14;
            }
            if (i13 >= 10) {
                i11 |= 1 << (4 - i12);
            }
            if (i12 != 4) {
                iG = aVar.g(aVar.f(iG));
            }
        }
        if (sb2.length() != 5) {
            throw id.i.f23856c;
        }
        for (int i15 = 0; i15 < 10; i15++) {
            if (i11 == f34957c[i15]) {
                String string = sb2.toString();
                int length = string.length();
                int iCharAt = 0;
                for (int i16 = length - 2; i16 >= 0; i16 -= 2) {
                    iCharAt += string.charAt(i16) - '0';
                }
                int iCharAt2 = iCharAt * 3;
                for (int i17 = length - 1; i17 >= 0; i17 -= 2) {
                    iCharAt2 += string.charAt(i17) - '0';
                }
                if ((iCharAt2 * 3) % 10 != i15) {
                    throw id.i.f23856c;
                }
                String string2 = sb2.toString();
                if (string2.length() == 5) {
                    char cCharAt = string2.charAt(0);
                    if (cCharAt == '0') {
                        str = "£";
                    } else if (cCharAt != '5') {
                        str = "";
                        if (cCharAt == '9') {
                            switch (string2.hashCode()) {
                                case 54118329:
                                    b10 = string2.equals("90000") ? (byte) 0 : (byte) -1;
                                    break;
                                case 54395376:
                                    b10 = string2.equals("99990") ? (byte) 1 : (byte) -1;
                                    break;
                                case 54395377:
                                    if (!string2.equals("99991")) {
                                        b10 = -1;
                                    }
                                    break;
                                default:
                                    b10 = -1;
                                    break;
                            }
                            switch (b10) {
                                case 0:
                                    str2 = null;
                                    break;
                                case 1:
                                    str2 = "Used";
                                    break;
                                case 2:
                                    str2 = "0.00";
                                    break;
                            }
                        }
                        if (str2 == null) {
                            enumMap = null;
                        } else {
                            enumMap = new EnumMap(n.class);
                            enumMap.put(n.f23871e, str2);
                        }
                    } else {
                        str = "$";
                    }
                    int i18 = Integer.parseInt(string2.substring(1));
                    String strValueOf = String.valueOf(i18 / 100);
                    int i19 = i18 % 100;
                    str2 = str + strValueOf + '.' + (i19 < 10 ? "0".concat(String.valueOf(i19)) : String.valueOf(i19));
                    if (str2 == null) {
                        enumMap = null;
                    } else {
                        enumMap = new EnumMap(n.class);
                        enumMap.put(n.f23871e, str2);
                    }
                } else {
                    enumMap = null;
                }
                float f10 = i4;
                m mVar = new m(string2, null, new o[]{new o((iArr[0] + iArr[1]) / 2.0f, f10), new o(iG, f10)}, id.a.M);
                if (enumMap != null) {
                    mVar.a(enumMap);
                }
                return mVar;
            }
        }
        throw id.i.f23856c;
    }
}

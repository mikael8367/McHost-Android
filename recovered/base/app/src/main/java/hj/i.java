package hj;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f23493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f23494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f23495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f23496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f23497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f23498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f23499i;
    public static final i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f23500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f23501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f23502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f23503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f23504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f23505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashSet f23506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i f23507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final HashMap f23508s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23510b;

    static {
        i iVar = new i("tag:yaml.org,2002:yaml");
        f23493c = iVar;
        i iVar2 = new i("tag:yaml.org,2002:merge");
        f23494d = iVar2;
        i iVar3 = new i("tag:yaml.org,2002:set");
        f23495e = iVar3;
        i iVar4 = new i("tag:yaml.org,2002:pairs");
        f23496f = iVar4;
        i iVar5 = new i("tag:yaml.org,2002:omap");
        f23497g = iVar5;
        i iVar6 = new i("tag:yaml.org,2002:binary");
        f23498h = iVar6;
        i iVar7 = new i("tag:yaml.org,2002:int");
        f23499i = iVar7;
        i iVar8 = new i("tag:yaml.org,2002:float");
        j = iVar8;
        i iVar9 = new i("tag:yaml.org,2002:timestamp");
        f23500k = iVar9;
        i iVar10 = new i("tag:yaml.org,2002:bool");
        f23501l = iVar10;
        i iVar11 = new i("tag:yaml.org,2002:null");
        f23502m = iVar11;
        i iVar12 = new i("tag:yaml.org,2002:str");
        f23503n = iVar12;
        i iVar13 = new i("tag:yaml.org,2002:seq");
        f23504o = iVar13;
        i iVar14 = new i("tag:yaml.org,2002:map");
        f23505p = iVar14;
        HashSet hashSet = new HashSet(15);
        f23506q = hashSet;
        hashSet.add(iVar);
        hashSet.add(iVar2);
        hashSet.add(iVar3);
        hashSet.add(iVar4);
        hashSet.add(iVar5);
        hashSet.add(iVar6);
        hashSet.add(iVar7);
        hashSet.add(iVar8);
        hashSet.add(iVar9);
        hashSet.add(iVar10);
        hashSet.add(iVar11);
        hashSet.add(iVar12);
        hashSet.add(iVar13);
        hashSet.add(iVar14);
        f23507r = new i("tag:yaml.org,2002:comment");
        HashMap map = new HashMap();
        f23508s = map;
        HashSet hashSet2 = new HashSet();
        hashSet2.add(Double.class);
        hashSet2.add(Float.class);
        hashSet2.add(BigDecimal.class);
        map.put(iVar8, hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add(Integer.class);
        hashSet3.add(Long.class);
        hashSet3.add(BigInteger.class);
        map.put(iVar7, hashSet3);
        HashSet hashSet4 = new HashSet();
        hashSet4.add(Date.class);
        try {
            hashSet4.add(Class.forName("java.sql.Date"));
            hashSet4.add(Class.forName("java.sql.Timestamp"));
        } catch (ClassNotFoundException unused) {
        }
        f23508s.put(f23500k, hashSet4);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e7  */
    public i(String str) {
        String str2;
        int i4;
        char[] cArr;
        char[] cArr2;
        int i10;
        char cCharAt;
        int i11;
        int i12;
        int length;
        char[] cArr3;
        this.f23510b = false;
        if (str == null) {
            throw new NullPointerException("Tag must be provided.");
        }
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Tag must not be empty.");
        }
        if (str.trim().length() != str.length()) {
            throw new IllegalArgumentException("Tag must not contain leading or trailing spaces.");
        }
        boolean[] zArr = oj.c.f28846b.f20343b;
        int length2 = str.length();
        int i13 = 0;
        while (true) {
            int i14 = 1;
            if (i13 >= length2) {
                str2 = str;
                break;
            }
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 >= zArr.length || !zArr[cCharAt2]) {
                int length3 = str.length();
                char[] cArr4 = (char[]) dj.b.f20344a.get();
                int i15 = 0;
                int length4 = 0;
                while (i13 < length3) {
                    if (i13 >= length3) {
                        throw new IndexOutOfBoundsException("Index exceeds specified range");
                    }
                    int i16 = i13 + 1;
                    char cCharAt3 = str.charAt(i13);
                    int codePoint = cCharAt3;
                    if (cCharAt3 >= 55296) {
                        codePoint = cCharAt3;
                        if (cCharAt3 <= 57343) {
                            if (cCharAt3 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i13);
                            }
                            if (i16 == length3) {
                                codePoint = -cCharAt3;
                            } else {
                                char cCharAt4 = str.charAt(i16);
                                if (!Character.isLowSurrogate(cCharAt4)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt4 + "' with value " + ((int) cCharAt4) + " at index " + i16);
                                }
                                codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        throw new IllegalArgumentException("Trailing high surrogate at end of input");
                    }
                    char[] cArr5 = dj.a.f20342c;
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        if (codePoint <= 127) {
                            char[] cArr6 = new char[3];
                            cArr6[0] = '%';
                            cArr6[2] = cArr5[codePoint & 15];
                            cArr6[i14] = cArr5[codePoint >>> 4];
                            cArr2 = cArr6;
                        } else {
                            i14 = i14;
                            i4 = 2;
                            if (codePoint <= 2047) {
                                char[] cArr7 = new char[6];
                                cArr7[0] = '%';
                                cArr7[3] = '%';
                                cArr7[5] = cArr5[codePoint & 15];
                                cArr7[4] = cArr5[((codePoint >>> 4) & 3) | 8];
                                cArr7[2] = cArr5[(codePoint >>> 6) & 15];
                                cArr7[i14] = cArr5[12 | (codePoint >>> 10)];
                                cArr2 = cArr7;
                            } else {
                                if (codePoint <= 65535) {
                                    cArr = new char[9];
                                    cArr[0] = '%';
                                    cArr[i14] = 'E';
                                    cArr[3] = '%';
                                    cArr[6] = '%';
                                    cArr[8] = cArr5[codePoint & 15];
                                    cArr[7] = cArr5[((codePoint >>> 4) & 3) | 8];
                                    cArr[5] = cArr5[(codePoint >>> 6) & 15];
                                    cArr[4] = cArr5[((codePoint >>> 10) & 3) | 8];
                                    cArr[2] = cArr5[codePoint >>> 12];
                                } else {
                                    if (codePoint > 1114111) {
                                        throw new IllegalArgumentException(l.c.e(codePoint, "Invalid unicode character value "));
                                    }
                                    cArr = new char[12];
                                    cArr[0] = '%';
                                    cArr[i14] = 'F';
                                    cArr[3] = '%';
                                    cArr[6] = '%';
                                    cArr[9] = '%';
                                    cArr[11] = cArr5[codePoint & 15];
                                    cArr[10] = cArr5[((codePoint >>> 4) & 3) | 8];
                                    cArr[8] = cArr5[(codePoint >>> 6) & 15];
                                    cArr[7] = cArr5[((codePoint >>> 10) & 3) | 8];
                                    cArr[5] = cArr5[(codePoint >>> 12) & 15];
                                    cArr[4] = cArr5[((codePoint >>> 16) & 3) | 8];
                                    cArr[2] = cArr5[(codePoint >>> 18) & 7];
                                }
                                cArr2 = cArr;
                            }
                        }
                        if (cArr2 != null) {
                            i11 = i13 - i15;
                            i12 = length4 + i11;
                            length = cArr2.length + i12;
                            if (cArr4.length < length) {
                                cArr3 = new char[(length3 - i13) + length + 32];
                                if (length4 > 0) {
                                    System.arraycopy(cArr4, 0, cArr3, 0, length4);
                                }
                                cArr4 = cArr3;
                            }
                            if (i11 > 0) {
                                str.getChars(i15, i13, cArr4, length4);
                                length4 = i12;
                            }
                            if (cArr2.length > 0) {
                                System.arraycopy(cArr2, 0, cArr4, length4, cArr2.length);
                                length4 += cArr2.length;
                            }
                        }
                        if (Character.isSupplementaryCodePoint(codePoint)) {
                            i10 = i4;
                        } else {
                            i10 = i14;
                        }
                        i15 = i13 + i10;
                        i13 = i15;
                        while (i13 < length3) {
                            cCharAt = str.charAt(i13);
                            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        i14 = i14;
                    } else {
                        cArr2 = null;
                    }
                    i4 = 2;
                    if (cArr2 != null) {
                        i11 = i13 - i15;
                        i12 = length4 + i11;
                        length = cArr2.length + i12;
                        if (cArr4.length < length) {
                            cArr3 = new char[(length3 - i13) + length + 32];
                            if (length4 > 0) {
                                System.arraycopy(cArr4, 0, cArr3, 0, length4);
                            }
                            cArr4 = cArr3;
                        }
                        if (i11 > 0) {
                            str.getChars(i15, i13, cArr4, length4);
                            length4 = i12;
                        }
                        if (cArr2.length > 0) {
                            System.arraycopy(cArr2, 0, cArr4, length4, cArr2.length);
                            length4 += cArr2.length;
                        }
                    }
                    if (Character.isSupplementaryCodePoint(codePoint)) {
                        i10 = i4;
                    } else {
                        i10 = i14;
                    }
                    i15 = i13 + i10;
                    i13 = i15;
                    while (i13 < length3) {
                        cCharAt = str.charAt(i13);
                        if (cCharAt >= zArr.length) {
                            break;
                        }
                        break;
                        break;
                    }
                    i14 = i14;
                }
                int i17 = length3 - i15;
                if (i17 > 0) {
                    int i18 = i17 + length4;
                    if (cArr4.length < i18) {
                        char[] cArr8 = new char[i18];
                        if (length4 > 0) {
                            System.arraycopy(cArr4, 0, cArr8, 0, length4);
                        }
                        cArr4 = cArr8;
                    }
                    str.getChars(i15, length3, cArr4, length4);
                    length4 = i18;
                }
                str2 = new String(cArr4, 0, length4);
                break;
            }
            i13++;
        }
        this.f23509a = str2;
        this.f23510b = !str.startsWith("tag:yaml.org,2002:");
    }

    public final boolean a() {
        return (this.f23510b || f23506q.contains(this)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return this.f23509a.equals(((i) obj).f23509a);
    }

    public final int hashCode() {
        return this.f23509a.hashCode();
    }

    public final String toString() {
        return this.f23509a;
    }
}

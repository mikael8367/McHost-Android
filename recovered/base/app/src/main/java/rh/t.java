package rh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f31678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f31679f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f31680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f31681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f31682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31683d;

    static {
        String[] strArr = new String[0];
        f31678e = strArr;
        f31679f = new t(strArr, strArr, strArr);
    }

    public t(String[] strArr, String[] strArr2, String[] strArr3) {
        this.f31680a = strArr;
        this.f31681b = strArr2;
        strArr3 = strArr3 == null ? f31678e : strArr3;
        this.f31682c = strArr3;
        this.f31683d = Math.max(strArr3.length, Math.max(strArr.length, strArr2.length)) - 1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    public final String a(int i4) {
        String str;
        String str2;
        if (i4 >= 0) {
            String[] strArr = this.f31682c;
            if (i4 < strArr.length && (str2 = strArr[i4]) != null) {
                return str2;
            }
        }
        if (i4 >= 0) {
            String[] strArr2 = this.f31680a;
            if (i4 < strArr2.length) {
                str = strArr2[i4];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String strB = b(i4);
        return strB != null ? strB : Integer.toString(i4);
    }

    public final String b(int i4) {
        if (i4 >= 0) {
            String[] strArr = this.f31681b;
            if (i4 < strArr.length) {
                return strArr[i4];
            }
        }
        if (i4 == -1) {
            return "EOF";
        }
        return null;
    }
}

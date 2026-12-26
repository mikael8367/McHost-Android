package qd;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f30467h = new a(4201, CodedOutputStream.DEFAULT_BUFFER_SIZE, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f30468i = new a(1033, 1024, 1);
    public static final a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f30469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f30470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f30471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f30472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f30473o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f30474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f30475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f30476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f30477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30480g;

    static {
        a aVar = new a(67, 64, 1);
        j = aVar;
        f30469k = new a(19, 16, 1);
        f30470l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f30471m = aVar2;
        f30472n = aVar2;
        f30473o = aVar;
    }

    public a(int i4, int i10, int i11) {
        this.f30479f = i4;
        this.f30478e = i10;
        this.f30480g = i11;
        this.f30474a = new int[i10];
        this.f30475b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f30474a[i13] = i12;
            i12 <<= 1;
            if (i12 >= i10) {
                i12 = (i12 ^ i4) & (i10 - 1);
            }
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f30475b[this.f30474a[i14]] = i14;
        }
        this.f30476c = new b(this, new int[]{0});
        this.f30477d = new b(this, new int[]{1});
    }

    public final b a(int i4, int i10) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (i10 == 0) {
            return this.f30476c;
        }
        int[] iArr = new int[i4 + 1];
        iArr[0] = i10;
        return new b(this, iArr);
    }

    public final int b(int i4) {
        if (i4 == 0) {
            throw new ArithmeticException();
        }
        return this.f30474a[(this.f30478e - this.f30475b[i4]) - 1];
    }

    public final int c(int i4, int i10) {
        if (i4 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f30475b;
        return this.f30474a[(iArr[i4] + iArr[i10]) % (this.f30478e - 1)];
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f30479f));
        sb2.append(',');
        return com.google.android.recaptcha.internal.a.n(sb2, this.f30478e, ')');
    }
}

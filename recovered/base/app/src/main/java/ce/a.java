package ce;

import com.google.android.gms.internal.ads.oa0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3170e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3171a = new int[929];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3172b = new int[929];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oa0 f3173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oa0 f3174d;

    public a() {
        int i4 = 1;
        for (int i10 = 0; i10 < 929; i10++) {
            this.f3171a[i10] = i4;
            i4 = (i4 * 3) % 929;
        }
        for (int i11 = 0; i11 < 928; i11++) {
            this.f3172b[this.f3171a[i11]] = i11;
        }
        this.f3173c = new oa0(this, new int[]{0});
        this.f3174d = new oa0(this, new int[]{1});
    }

    public final int a(int i4, int i10) {
        return (i4 + i10) % 929;
    }

    public final int b(int i4) {
        if (i4 == 0) {
            throw new ArithmeticException();
        }
        return this.f3171a[928 - this.f3172b[i4]];
    }

    public final int c(int i4, int i10) {
        if (i4 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f3172b;
        return this.f3171a[(iArr[i4] + iArr[i10]) % 928];
    }
}

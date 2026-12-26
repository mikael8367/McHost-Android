package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ho1 f8072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f8074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8075d;

    public fq1(ho1 ho1Var, String str, Object[] objArr) {
        this.f8072a = ho1Var;
        this.f8073b = str;
        this.f8074c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f8075d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 < 55296) {
                this.f8075d = i4 | (cCharAt2 << i11);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    public final int a() {
        int i4 = this.f8075d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}

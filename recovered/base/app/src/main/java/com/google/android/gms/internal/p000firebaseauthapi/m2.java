package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f16637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f16639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16640d;

    public m2(c1 c1Var, String str, Object[] objArr) {
        this.f16637a = c1Var;
        this.f16638b = str;
        this.f16639c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f16640d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f16640d = i4 | (cCharAt2 << i10);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    public final int a() {
        int i4 = this.f16640d;
        if ((i4 & 1) != 0) {
            return 1;
        }
        return (i4 & 4) == 4 ? 3 : 2;
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mc1 implements ja1, f90 {
    public static final mc1 C;
    public static final mc1 D;
    public static final mc1 E;
    public static final mc1 F;
    public static final mc1 G;
    public static final mc1 H;
    public static final mc1 I;
    public static final mc1 J;
    public static final mc1 K;
    public static final mc1 L;
    public static final mc1 M;
    public static final mc1 N;
    public static final mc1 O;
    public static final mc1 P;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mc1 f10569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final mc1 f10570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final mc1 f10571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final mc1 f10572f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10574b;

    static {
        int i4 = 0;
        f10569c = new mc1("SHA1", i4);
        f10570d = new mc1("SHA224", i4);
        f10571e = new mc1("SHA256", i4);
        f10572f = new mc1("SHA384", i4);
        C = new mc1("SHA512", i4);
        int i10 = 1;
        D = new mc1("TINK", i10);
        E = new mc1("CRUNCHY", i10);
        F = new mc1("NO_PREFIX", i10);
        int i11 = 2;
        G = new mc1("TINK", i11);
        H = new mc1("NO_PREFIX", i11);
        int i12 = 3;
        I = new mc1("TINK", i12);
        J = new mc1("CRUNCHY", i12);
        K = new mc1("LEGACY", i12);
        L = new mc1("NO_PREFIX", i12);
        int i13 = 4;
        M = new mc1("TINK", i13);
        N = new mc1("CRUNCHY", i13);
        O = new mc1("LEGACY", i13);
        P = new mc1("NO_PREFIX", i13);
    }

    public /* synthetic */ mc1(String str, int i4) {
        this.f10573a = i4;
        this.f10574b = str;
    }

    public static mc1 a(bn0 bn0Var) {
        String str;
        bn0Var.G(2);
        int iK = bn0Var.K();
        int i4 = iK >> 1;
        int i10 = iK & 1;
        int iK2 = bn0Var.K() >> 3;
        if (i4 == 4 || i4 == 5 || i4 == 7 || i4 == 8) {
            str = "dvhe";
        } else if (i4 == 9) {
            str = "dvav";
        } else {
            if (i4 != 10) {
                return null;
            }
            str = "dav1";
        }
        int i11 = iK2 | (i10 << 5);
        String str2 = i4 < 10 ? ".0" : ".";
        int length = str2.length() + 4;
        int length2 = String.valueOf(i4).length();
        int length3 = String.valueOf(i11).length();
        String str3 = i11 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(a4.a.c(length + length2, length3, str3));
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i4);
        sb2.append(str3);
        sb2.append(i11);
        return new mc1(sb2.toString(), 7);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        u7.k.C.f33314h.e(this.f10574b, th2);
    }

    public String toString() {
        switch (this.f10573a) {
            case 0:
                return this.f10574b;
            case 1:
                return this.f10574b;
            case 2:
                return this.f10574b;
            case 3:
                return this.f10574b;
            case 4:
                return this.f10574b;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((k90) obj).zza(this.f10574b);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
    }
}

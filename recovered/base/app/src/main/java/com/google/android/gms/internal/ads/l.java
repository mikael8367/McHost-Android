package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o implements Comparable {
    public final boolean C;
    public final boolean D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9992f;

    public l(int i4, ii iiVar, int i10, k kVar, int i11, String str, String str2) {
        int iH;
        super(i4, iiVar, i10);
        int i12 = 0;
        this.f9992f = yy1.H(i11, false);
        int i13 = this.f11069d.f9551e;
        kVar.getClass();
        v61 v61Var = kVar.f11698r;
        this.C = 1 == (i13 & 1);
        this.D = (i13 & 2) != 0;
        v61 v61VarJ = str2 != null ? v61.j(str2) : v61Var.isEmpty() ? v61.j("") : v61Var;
        int i14 = 0;
        while (true) {
            if (i14 >= v61VarJ.size()) {
                iH = 0;
                i14 = Integer.MAX_VALUE;
                break;
            } else {
                iH = q.h(this.f11069d, (String) v61VarJ.get(i14), false);
                if (iH > 0) {
                    break;
                } else {
                    i14++;
                }
            }
        }
        this.E = i14;
        this.F = iH;
        int i15 = str2 != null ? 1088 : 0;
        int i16 = this.f11069d.f9552f;
        int iBitCount = (i16 == 0 || i16 != i15) ? Integer.bitCount(i15 & i16) : Integer.MAX_VALUE;
        this.G = iBitCount;
        jy1 jy1Var = this.f11069d;
        this.J = (1088 & jy1Var.f9552f) != 0;
        int i17 = q.i(jy1Var, kVar.f11699s);
        this.H = i17;
        int iH2 = q.h(this.f11069d, str, q.g(str) == null);
        this.I = iH2;
        boolean z2 = iH > 0 || (v61Var.isEmpty() && iBitCount > 0) || ((v61Var.isEmpty() && i17 != Integer.MAX_VALUE) || this.C || (this.D && iH2 > 0));
        if (yy1.H(i11, kVar.B) && z2) {
            i12 = 1;
        }
        this.f9991e = i12;
    }

    @Override // com.google.android.gms.internal.ads.o
    public final /* bridge */ /* synthetic */ boolean a(o oVar) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        n61 n61VarD = n61.f10794a.d(this.f9992f, lVar.f9992f);
        Integer numValueOf = Integer.valueOf(this.E);
        Integer numValueOf2 = Integer.valueOf(lVar.E);
        p71 p71Var = p71.f11547b;
        p71 p71Var2 = p71.f11548c;
        n61 n61VarA = n61VarD.a(numValueOf, numValueOf2, p71Var2);
        int i4 = lVar.F;
        int i10 = this.F;
        n61 n61VarB = n61VarA.b(i10, i4);
        int i11 = lVar.G;
        int i12 = this.G;
        n61 n61VarD2 = n61VarB.b(i12, i11).a(Integer.valueOf(this.H), Integer.valueOf(lVar.H), p71Var2).d(this.C, lVar.C);
        Boolean boolValueOf = Boolean.valueOf(this.D);
        Boolean boolValueOf2 = Boolean.valueOf(lVar.D);
        if (i10 != 0) {
            p71Var = p71Var2;
        }
        n61 n61VarB2 = n61VarD2.a(boolValueOf, boolValueOf2, p71Var).b(this.I, lVar.I);
        if (i12 == 0) {
            n61VarB2 = n61VarB2.c(this.J, lVar.J);
        }
        return n61VarB2.e();
    }

    @Override // com.google.android.gms.internal.ads.o
    public final int zza() {
        return this.f9991e;
    }
}

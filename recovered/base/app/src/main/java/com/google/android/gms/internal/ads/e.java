package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends o implements Comparable {
    public final String C;
    public final k D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final boolean J;
    public final int K;
    public final int L;
    public final boolean M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final boolean R;
    public final boolean S;
    public final boolean T;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7482f;

    public e(int i4, ii iiVar, int i10, k kVar, int i11, boolean z2, f fVar) {
        int i12;
        int iH;
        int iHashCode;
        int iH2;
        boolean z8;
        super(i4, iiVar, i10);
        this.D = kVar;
        boolean z10 = kVar.f9584z;
        v61 v61Var = kVar.f11696p;
        v61 v61Var2 = kVar.f11692l;
        int i13 = 1;
        int i14 = true != z10 ? 16 : 24;
        this.C = q.g(this.f11069d.f9550d);
        this.E = yy1.H(i11, false);
        int i15 = 0;
        while (true) {
            i12 = Integer.MAX_VALUE;
            if (i15 >= v61Var2.size()) {
                iH = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iH = q.h(this.f11069d, (String) v61Var2.get(i15), false);
                if (iH > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.G = i15;
        this.F = iH;
        int i16 = this.f11069d.f9552f;
        this.H = (i16 == 0 || i16 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        this.I = q.i(this.f11069d, kVar.f11693m);
        jy1 jy1Var = this.f11069d;
        int i17 = jy1Var.f9552f;
        this.J = i17 == 0 || (i17 & 1) != 0;
        this.M = 1 == (jy1Var.f9551e & 1);
        String str = jy1Var.f9560o;
        this.T = str != null && ((iHashCode = str.hashCode()) == -2123537834 ? str.equals("audio/eac3-joc") : !(iHashCode == 187078297 ? !str.equals("audio/ac4") : !(iHashCode == 1504698186 && str.equals("audio/iamf"))));
        int i18 = jy1Var.H;
        this.N = i18;
        this.O = jy1Var.J;
        int i19 = jy1Var.j;
        this.P = i19;
        this.f7482f = (i19 == -1 || i19 <= kVar.f11695o) && (i18 == -1 || i18 <= kVar.f11694n) && fVar.zza(jy1Var);
        String str2 = zr0.f15760a;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i20 = 0; i20 < strArrSplit.length; i20++) {
            strArrSplit[i20] = zr0.q(strArrSplit[i20]);
        }
        int i21 = 0;
        while (true) {
            if (i21 >= strArrSplit.length) {
                iH2 = 0;
                i21 = Integer.MAX_VALUE;
                break;
            } else {
                iH2 = q.h(this.f11069d, strArrSplit[i21], false);
                if (iH2 > 0) {
                    break;
                } else {
                    i21++;
                }
            }
        }
        this.K = i21;
        this.L = iH2;
        for (int i22 = 0; i22 < v61Var.size(); i22++) {
            String str3 = this.f11069d.f9560o;
            if (str3 != null && str3.equals(v61Var.get(i22))) {
                i12 = i22;
                break;
            }
        }
        this.Q = i12;
        this.R = (i11 & 384) == 128;
        this.S = (i11 & 64) == 64;
        k kVar2 = this.D;
        if (yy1.H(i11, kVar2.B) && ((z8 = this.f7482f) || kVar2.f9583y)) {
            kVar2.f11697q.getClass();
            if (yy1.H(i11, false) && z8 && this.f11069d.j != -1 && ((kVar2.C || !z2) && (i14 & i11) != 0)) {
                i13 = 2;
            }
        } else {
            i13 = 0;
        }
        this.f7481e = i13;
    }

    @Override // com.google.android.gms.internal.ads.o
    public final /* bridge */ /* synthetic */ boolean a(o oVar) {
        String str;
        int i4;
        e eVar = (e) oVar;
        this.D.getClass();
        jy1 jy1Var = this.f11069d;
        int i10 = jy1Var.H;
        if (i10 == -1) {
            return false;
        }
        jy1 jy1Var2 = eVar.f11069d;
        return i10 == jy1Var2.H && (str = jy1Var.f9560o) != null && TextUtils.equals(str, jy1Var2.f9560o) && (i4 = jy1Var.J) != -1 && i4 == jy1Var2.J && this.R == eVar.R && this.S == eVar.S;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(e eVar) {
        boolean z2 = this.E;
        boolean z8 = this.f7482f;
        Comparator y71Var = (z8 && z2) ? q.f11804k : new y71();
        n61 n61VarD = n61.f10794a.d(z2, eVar.E);
        Integer numValueOf = Integer.valueOf(this.G);
        Integer numValueOf2 = Integer.valueOf(eVar.G);
        p71 p71Var = p71.f11548c;
        n61 n61VarA = n61VarD.a(numValueOf, numValueOf2, p71Var).b(this.F, eVar.F).b(this.H, eVar.H).a(Integer.valueOf(this.I), Integer.valueOf(eVar.I), p71Var).d(this.M, eVar.M).d(this.J, eVar.J).a(Integer.valueOf(this.K), Integer.valueOf(eVar.K), p71Var).b(this.L, eVar.L).d(z8, eVar.f7482f).a(Integer.valueOf(this.Q), Integer.valueOf(eVar.Q), p71Var);
        this.D.getClass();
        n61 n61VarA2 = n61VarA.d(this.R, eVar.R).d(this.S, eVar.S).d(this.T, eVar.T).a(Integer.valueOf(this.N), Integer.valueOf(eVar.N), y71Var).a(Integer.valueOf(this.O), Integer.valueOf(eVar.O), y71Var);
        if (Objects.equals(this.C, eVar.C)) {
            n61VarA2 = n61VarA2.a(Integer.valueOf(this.P), Integer.valueOf(eVar.P), y71Var);
        }
        return n61VarA2.e();
    }

    @Override // com.google.android.gms.internal.ads.o
    public final int zza() {
        return this.f7481e;
    }
}

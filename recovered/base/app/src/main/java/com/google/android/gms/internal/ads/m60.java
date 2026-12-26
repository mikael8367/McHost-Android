package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f10484b;

    public /* synthetic */ m60(mt1 mt1Var, int i4) {
        this.f10483a = i4;
        this.f10484b = mt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        int i4 = this.f10483a;
        mt1 mt1Var = this.f10484b;
        switch (i4) {
            case 0:
                ne0 ne0Var = (ne0) mt1Var.zzb();
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new s90(ne0Var, jyVar);
            case 1:
                return new s90((z50) mt1Var.zzb(), ky.f9970h);
            case 2:
                ne0 ne0Var2 = (ne0) mt1Var.zzb();
                jy jyVar2 = ky.f9963a;
                nn1.c(jyVar2);
                return new s90(ne0Var2, jyVar2);
            case 3:
                g60 g60Var = (g60) mt1Var.zzb();
                jy jyVar3 = ky.f9963a;
                nn1.c(jyVar3);
                s90 s90Var = new s90(g60Var, jyVar3);
                int i10 = b71.f6498c;
                return new c71(s90Var);
            case 4:
                ne0 ne0Var3 = (ne0) mt1Var.zzb();
                jy jyVar4 = ky.f9963a;
                nn1.c(jyVar4);
                return new s90(ne0Var3, jyVar4);
            case 5:
                ne0 ne0Var4 = (ne0) mt1Var.zzb();
                jy jyVar5 = ky.f9963a;
                nn1.c(jyVar5);
                return new s90(ne0Var4, jyVar5);
            case 6:
                ne0 ne0Var5 = (ne0) mt1Var.zzb();
                jy jyVar6 = ky.f9963a;
                nn1.c(jyVar6);
                return new s90(ne0Var5, jyVar6);
            case 7:
                return new s90((x60) mt1Var.zzb(), ky.f9970h);
            case 8:
                return new s90((x60) mt1Var.zzb(), ky.f9970h);
            case 9:
                return new s90((x60) mt1Var.zzb(), ky.f9970h);
            case 10:
                return new s90((o60) mt1Var.zzb(), ky.f9970h);
            case 11:
                return new s90((o60) mt1Var.zzb(), ky.f9970h);
            case 12:
                y30 y30Var = (y30) mt1Var.zzb();
                jy jyVar7 = ky.f9963a;
                nn1.c(jyVar7);
                return new s90(y30Var, jyVar7);
            case 13:
                String str = ((f60) mt1Var.zzb()).f7900b.f15820e;
                nn1.c(str);
                return str;
            case 14:
                Set setSingleton = Collections.singleton(new s90((s60) mt1Var.zzb(), ky.f9970h));
                nn1.c(setSingleton);
                return setSingleton;
            case 15:
                return new s90((hs0) mt1Var.zzb(), ky.f9970h);
            case 16:
                return new s90((hs0) mt1Var.zzb(), ky.f9970h);
            case 17:
                Set setSingleton2 = Collections.singleton(new s90((s60) mt1Var.zzb(), ky.f9970h));
                nn1.c(setSingleton2);
                return setSingleton2;
            case 18:
                return new s90((da0) mt1Var.zzb(), ky.f9968f);
            case 19:
                return new s90((da0) mt1Var.zzb(), ky.f9968f);
            case 20:
                return new s90((ka0) mt1Var.zzb(), ky.f9968f);
            case 21:
                return new s90((ka0) mt1Var.zzb(), ky.f9968f);
            case 22:
                return new s90((ka0) mt1Var.zzb(), ky.f9968f);
            case 23:
                return new s90((pd0) mt1Var.zzb(), ky.f9970h);
            case 24:
                Set setSingleton3 = Collections.singleton(new s90((s60) mt1Var.zzb(), ky.f9970h));
                nn1.c(setSingleton3);
                return setSingleton3;
            case 25:
                return new s90((z60) mt1Var.zzb(), ky.f9968f);
            case 26:
                ma0 ma0Var = (ma0) mt1Var.zzb();
                jy jyVar8 = ky.f9963a;
                nn1.c(jyVar8);
                return new s90(ma0Var, jyVar8);
            case 27:
                Set setSingleton4 = Collections.singleton(new s90((la0) mt1Var.zzb(), ky.f9970h));
                nn1.c(setSingleton4);
                return setSingleton4;
            case 28:
                return new s90((m90) mt1Var.zzb(), ky.f9970h);
            default:
                return new la0((w70) mt1Var.zzb());
        }
    }
}

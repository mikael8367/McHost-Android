package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.rb1;
import com.google.android.recaptcha.internal.a;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 implements t8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3 f16861b = new u3(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p8 f16862c = new p8(z7.class, z2.class, new p3(17));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3 f16863d = new u3(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p8 f16864e = new p8(z7.class, a3.class, new m5(5));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u3 f16865f = new u3(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p8 f16866g = new p8(z7.class, d3.class, new m5(23));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u3 f16867h = new u3(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p8 f16868i = new p8(z7.class, c3.class, new m5(24));
    public static final u3 j = new u3(4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final u3 f16869k = new u3(5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p8 f16870l = new p8(z7.class, k3.class, new u6(12));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16871a;

    public /* synthetic */ u3(int i4) {
        this.f16871a = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t8
    public final Object a(rb1 rb1Var, f fVar) throws GeneralSecurityException {
        d dVarC0;
        List list;
        d dVarC1;
        List list2;
        d dVarC2;
        List arrayList;
        switch (this.f16871a) {
            case 0:
                return g3.k(rb1Var, fVar);
            case 1:
                if (!y8.a(rb1Var)) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                HashMap map = new HashMap();
                for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
                    i3 i3VarE = rb1Var.e(i4);
                    if (i3VarE.f16497c.equals(e3.f16354c)) {
                        g3 g3VarA = i3VarE.a();
                        if (g3VarA instanceof r5) {
                            dVarC0 = ((r5) g3VarA).f16770a0;
                        } else {
                            if (!(g3VarA instanceof z7)) {
                                throw new GeneralSecurityException(a.l("Cannot get output prefix for key of class ", g3VarA.getClass().getName(), " with parameters ", String.valueOf(g3VarA.o())));
                            }
                            dVarC0 = ((z7) g3VarA).C0();
                        }
                        m5 m5Var = new m5(10);
                        byte[] bArr = dVarC0.f16300a;
                        if (bArr.length != 0 && bArr.length != 5) {
                            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                        }
                        if (map.containsKey(dVarC0)) {
                            list = (List) map.get(dVarC0);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            map.put(dVarC0, arrayList2);
                            list = arrayList2;
                        }
                        list.add(m5Var);
                    }
                }
                rb1Var.h();
                rb1Var.o();
                return new x5();
            case 2:
                return g3.s(rb1Var, fVar);
            case 3:
                return b8.r(rb1Var, fVar);
            case 4:
                if (!y8.a(rb1Var)) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                i3 i3VarO = rb1Var.o();
                HashMap map2 = new HashMap();
                for (int i10 = 0; i10 < rb1Var.f12371b.size(); i10++) {
                    i3 i3VarE2 = rb1Var.e(i10);
                    if (i3VarE2.f16497c.equals(e3.f16354c)) {
                        i9 i9Var = (i9) fVar.e(i3VarE2);
                        g3 g3VarA2 = i3VarE2.a();
                        if (g3VarA2 instanceof g9) {
                            dVarC1 = ((g9) g3VarA2).B0();
                        } else {
                            if (!(g3VarA2 instanceof z7)) {
                                throw new GeneralSecurityException(a.l("Cannot get output prefix for key of class ", g3VarA2.getClass().getName(), " with parameters ", String.valueOf(g3VarA2.o())));
                            }
                            dVarC1 = ((z7) g3VarA2).C0();
                        }
                        byte[] bArr2 = dVarC1.f16300a;
                        if (bArr2.length != 0 && bArr2.length != 5) {
                            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                        }
                        if (map2.containsKey(dVarC1)) {
                            list2 = (List) map2.get(dVarC1);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            map2.put(dVarC1, arrayList3);
                            list2 = arrayList3;
                        }
                        list2.add(i9Var);
                    }
                }
                return new i9();
            default:
                if (!y8.a(rb1Var)) {
                    throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
                }
                HashMap map3 = new HashMap();
                for (int i11 = 0; i11 < rb1Var.f12371b.size(); i11++) {
                    i3 i3VarE3 = rb1Var.e(i11);
                    if (i3VarE3.f16497c.equals(e3.f16354c)) {
                        k3 k3Var = (k3) fVar.e(i3VarE3);
                        g3 g3VarA3 = i3VarE3.a();
                        if (g3VarA3 instanceof g9) {
                            dVarC2 = ((g9) g3VarA3).B0();
                        } else {
                            if (!(g3VarA3 instanceof z7)) {
                                throw new GeneralSecurityException(a.l("Cannot get output prefix for key of class ", g3VarA3.getClass().getName(), " with parameters ", String.valueOf(g3VarA3.o())));
                            }
                            dVarC2 = ((z7) g3VarA3).C0();
                        }
                        u6 u6Var = new u6(k3Var, i3VarE3.f16498d);
                        byte[] bArr3 = dVarC2.f16300a;
                        if (bArr3.length != 0 && bArr3.length != 5) {
                            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                        }
                        if (map3.containsKey(dVarC2)) {
                            arrayList = (List) map3.get(dVarC2);
                        } else {
                            arrayList = new ArrayList();
                            map3.put(dVarC2, arrayList);
                        }
                        arrayList.add(u6Var);
                    }
                }
                rb1Var.h();
                new u6((k3) fVar.e(rb1Var.o()), rb1Var.o().f16498d);
                new n8(map3);
                return new k9();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t8
    public final Class zza() {
        switch (this.f16871a) {
            case 0:
                return z2.class;
            case 1:
                return a3.class;
            case 2:
                return d3.class;
            case 3:
                return c3.class;
            case 4:
                return i9.class;
            default:
                return k3.class;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t8
    public final Class zzb() {
        switch (this.f16871a) {
            case 0:
                return z2.class;
            case 1:
                return a3.class;
            case 2:
                return d3.class;
            case 3:
                return c3.class;
            case 4:
                return i9.class;
            default:
                return k3.class;
        }
    }
}

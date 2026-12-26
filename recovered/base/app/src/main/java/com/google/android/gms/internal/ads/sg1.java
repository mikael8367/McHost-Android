package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sg1 implements cg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg1 f12842a = new sg1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wf1 f12843b = new wf1(ff1.class, tb1.class, he1.K);

    @Override // com.google.android.gms.internal.ads.cg1
    public final Object a(rb1 rb1Var, u50 u50Var) throws GeneralSecurityException {
        pn1 pn1VarH;
        List list;
        if (!fg1.b(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            qb1 qb1VarQ = rb1Var.q(i4);
            if (qb1VarQ.f11980b.equals(ob1.f11271c)) {
                tt ttVar = qb1VarQ.f11979a;
                if (ttVar instanceof qg1) {
                    pn1VarH = ((qg1) ttVar).H();
                } else {
                    if (!(ttVar instanceof ff1)) {
                        String name = ttVar.getClass().getName();
                        String strValueOf = String.valueOf(ttVar.h());
                        throw new GeneralSecurityException(s.f0.q(new StringBuilder(name.length() + 59 + strValueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", strValueOf));
                    }
                    pn1VarH = ((ff1) ttVar).H();
                }
                he1 he1Var = new he1(22);
                byte[] bArr = pn1VarH.f11716a;
                if (bArr.length != 0 && bArr.length != 5) {
                    throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                }
                if (map.containsKey(pn1VarH)) {
                    list = (List) map.get(pn1VarH);
                } else {
                    ArrayList arrayList = new ArrayList();
                    map.put(pn1VarH, arrayList);
                    list = arrayList;
                }
                list.add(he1Var);
            }
        }
        if (rb1Var.f12372c.get(hf1.class) != null) {
            throw new ClassCastException();
        }
        rb1Var.n();
        return new xg1();
    }

    @Override // com.google.android.gms.internal.ads.cg1
    public final Class zza() {
        return tb1.class;
    }

    @Override // com.google.android.gms.internal.ads.cg1
    public final Class zzb() {
        return tb1.class;
    }
}

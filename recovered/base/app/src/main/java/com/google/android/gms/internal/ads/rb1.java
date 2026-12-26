package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f12371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f12372c;

    public /* synthetic */ rb1(List list, Map map, int i4) {
        this.f12370a = i4;
        this.f12371b = list;
        this.f12372c = map;
    }

    public static final rb1 a(nj1 nj1Var) throws GeneralSecurityException {
        tt ff1Var;
        boolean z2;
        cc1 cc1Var = s80.H;
        if (nj1Var.B() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        ArrayList arrayList = new ArrayList(nj1Var.B());
        Iterator it = nj1Var.A().iterator();
        while (true) {
            Object objCast = null;
            boolean z8 = false;
            if (!it.hasNext()) {
                List<qb1> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                if (bc1.class.equals(xb1.class)) {
                    objCast = bc1.class.cast(cc1Var);
                } else if (bc1.class.equals(bc1.class) && !((AtomicBoolean) me1.f10585a.f12909b).get()) {
                    objCast = bc1.class.cast(new bc1(0));
                }
                if (objCast == null) {
                    HashSet hashSet = new HashSet();
                    for (qb1 qb1Var : listUnmodifiableList) {
                        int i4 = qb1Var.f11981c;
                        if (hashSet.contains(Integer.valueOf(i4))) {
                            throw new GeneralSecurityException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 121), "KeyID ", i4, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                        }
                        hashSet.add(Integer.valueOf(i4));
                        z8 |= qb1Var.f11982d;
                    }
                    if (!z8) {
                        throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                    }
                }
                return new rb1(listUnmodifiableList, new HashMap(), 0);
            }
            mj1 mj1Var = (mj1) it.next();
            int iA = mj1Var.A();
            try {
                n8 n8VarT = t(mj1Var);
                xb1 xb1Var = (xb1) (xb1.class.equals(xb1.class) ? xb1.class.cast(cc1Var) : (!xb1.class.equals(bc1.class) || ((AtomicBoolean) me1.f10585a.f12909b).get()) ? null : xb1.class.cast(new bc1(0)));
                if (xb1Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                ff1Var = xb1Var.b(n8VarT);
                z2 = false;
            } catch (GeneralSecurityException e10) {
                if ((bc1.class.equals(xb1.class) ? bc1.class.cast(cc1Var) : (!bc1.class.equals(bc1.class) || ((AtomicBoolean) me1.f10585a.f12909b).get()) ? null : bc1.class.cast(new bc1(0))) == null) {
                    throw e10;
                }
                ff1Var = new ff1(t(mj1Var));
                z2 = true;
            }
            tt ttVar = ff1Var;
            if (bc1.class.equals(xb1.class)) {
                objCast = bc1.class.cast(cc1Var);
            } else if (bc1.class.equals(bc1.class) && !((AtomicBoolean) me1.f10585a.f12909b).get()) {
                objCast = bc1.class.cast(new bc1(0));
            }
            if (objCast == null && !u(mj1Var.E())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            arrayList.add(new qb1(ttVar, mj1Var.E(), iA, iA == nj1Var.z(), z2));
        }
    }

    public static final rb1 b(com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var) throws GeneralSecurityException {
        char c10;
        int i4;
        int i10;
        Object obj = com.google.android.gms.internal.p000firebaseauthapi.e3.f16354c;
        com.google.android.gms.internal.p000firebaseauthapi.l3 l3VarN = (com.google.android.gms.internal.p000firebaseauthapi.l3) i7Var.f16515b;
        if (l3VarN == null) {
            try {
                com.google.android.gms.internal.p000firebaseauthapi.v6 v6VarB = l3VarN instanceof com.google.android.gms.internal.p000firebaseauthapi.c8 ? ((com.google.android.gms.internal.p000firebaseauthapi.c8) l3VarN).f16285a : com.google.android.gms.internal.p000firebaseauthapi.g8.f16459b.b(l3VarN);
                com.google.android.gms.internal.p000firebaseauthapi.vd vdVarS = com.google.android.gms.internal.p000firebaseauthapi.wd.s();
                vdVarS.i((String) v6VarB.f16904c);
                vdVarS.h((com.google.android.gms.internal.p000firebaseauthapi.f1) v6VarB.f16903b);
                vdVarS.j(com.google.android.gms.internal.p000firebaseauthapi.b8.b((com.google.android.gms.internal.p000firebaseauthapi.m3) v6VarB.f16905d));
                l3VarN = com.google.android.gms.internal.p000firebaseauthapi.b8.n(((com.google.android.gms.internal.p000firebaseauthapi.wd) vdVarS.d()).c());
            } catch (GeneralSecurityException e10) {
                throw new bb.m(9, "Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(l3VarN)), e10);
            }
        }
        char c11 = '\b';
        b1.p pVar = new b1.p(8);
        ArrayList arrayList = (ArrayList) pVar.f1847b;
        com.google.android.gms.internal.p000firebaseauthapi.h3 h3Var = new com.google.android.gms.internal.p000firebaseauthapi.h3(l3VarN);
        com.google.android.gms.internal.p000firebaseauthapi.p3 p3Var = com.google.android.gms.internal.p000firebaseauthapi.p3.f16712c;
        h3Var.f16469c = p3Var;
        int i11 = 1;
        h3Var.f16467a = true;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            Object obj2 = arrayList.get(i13);
            i13++;
            ((com.google.android.gms.internal.p000firebaseauthapi.h3) obj2).f16467a = false;
        }
        arrayList.add(h3Var);
        if (pVar.f1846a) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        pVar.f1846a = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i14 = 0; i14 < arrayList.size() - 1; i14++) {
            if (((com.google.android.gms.internal.p000firebaseauthapi.h3) arrayList.get(i14)).f16469c == p3Var && ((com.google.android.gms.internal.p000firebaseauthapi.h3) arrayList.get(i14 + 1)).f16469c != p3Var) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        int i15 = 0;
        Integer numValueOf = null;
        while (i15 < size2) {
            Object obj3 = arrayList.get(i15);
            i15++;
            com.google.android.gms.internal.p000firebaseauthapi.h3 h3Var2 = (com.google.android.gms.internal.p000firebaseauthapi.h3) obj3;
            h3Var2.getClass();
            com.google.android.gms.internal.p000firebaseauthapi.l3 l3Var = h3Var2.f16468b;
            com.google.android.gms.internal.p000firebaseauthapi.p3 p3Var2 = h3Var2.f16469c;
            if (p3Var2 == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            if (p3Var2 == p3Var) {
                int i16 = i12;
                while (true) {
                    c10 = c11;
                    if (i16 != 0 && !hashSet.contains(Integer.valueOf(i16))) {
                        break;
                    }
                    Charset charset = com.google.android.gms.internal.p000firebaseauthapi.y8.f16988a;
                    i16 = i12;
                    while (i16 == 0) {
                        byte[] bArrA = com.google.android.gms.internal.p000firebaseauthapi.v8.a(4);
                        i16 = ((bArrA[1] & 255) << 16) | ((bArrA[i12] & 255) << 24) | ((bArrA[2] & 255) << 8) | (bArrA[3] & 255);
                        i12 = 0;
                    }
                    c11 = c10;
                }
                i4 = i16;
            } else {
                c10 = c11;
                i4 = 0;
            }
            if (hashSet.contains(Integer.valueOf(i4))) {
                throw new GeneralSecurityException(s.f0.n("Id ", i4, " is used twice in the keyset"));
            }
            hashSet.add(Integer.valueOf(i4));
            com.google.android.gms.internal.p000firebaseauthapi.g3 g3VarA = com.google.android.gms.internal.p000firebaseauthapi.d8.f16325b.a(l3Var, l3Var.a() ? Integer.valueOf(i4) : null);
            if (obj.equals(obj)) {
                i10 = 2;
            } else if (com.google.android.gms.internal.p000firebaseauthapi.e3.f16356d.equals(obj)) {
                i10 = 3;
            } else {
                if (!com.google.android.gms.internal.p000firebaseauthapi.e3.f16358e.equals(obj)) {
                    throw new IllegalStateException("Unknown key status");
                }
                i10 = 4;
            }
            com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var = new com.google.android.gms.internal.p000firebaseauthapi.i3(g3VarA, i10, i4, h3Var2.f16467a, false);
            int i17 = i4;
            if (h3Var2.f16467a) {
                if (numValueOf != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                numValueOf = Integer.valueOf(i17);
            }
            arrayList2.add(i3Var);
            c11 = c10;
            i12 = 0;
        }
        if (numValueOf == null) {
            throw new GeneralSecurityException("No primary was set");
        }
        rb1 rb1Var = new rb1(arrayList2, (HashMap) pVar.f1848c, i11);
        rb1Var.h();
        return rb1Var;
    }

    public static final rb1 c(com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var, com.google.android.gms.internal.p000firebaseauthapi.n7 n7Var, byte[] bArr) throws GeneralSecurityException, IOException {
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) i7Var.f16515b;
        try {
            com.google.android.gms.internal.p000firebaseauthapi.p1 p1Var = com.google.android.gms.internal.p000firebaseauthapi.p1.f16709a;
            com.google.android.gms.internal.p000firebaseauthapi.qc qcVarS = com.google.android.gms.internal.p000firebaseauthapi.qc.s(byteArrayInputStream, p1Var);
            byteArrayInputStream.close();
            if (qcVarS.w().b() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                com.google.android.gms.internal.p000firebaseauthapi.de deVarU = com.google.android.gms.internal.p000firebaseauthapi.de.u(n7Var.a(qcVarS.w().n(), bArr), p1Var);
                if (deVarU == null || deVarU.s() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                return d(deVarU);
            } catch (com.google.android.gms.internal.p000firebaseauthapi.z1 unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th2) {
            byteArrayInputStream.close();
            throw th2;
        }
    }

    public static final rb1 d(com.google.android.gms.internal.p000firebaseauthapi.de deVar) throws GeneralSecurityException {
        com.google.android.gms.internal.p000firebaseauthapi.g3 z7Var;
        boolean z2;
        com.google.android.gms.internal.p000firebaseauthapi.o3 o3Var = com.google.android.gms.internal.p000firebaseauthapi.b8.f16236b;
        if (deVar.s() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        com.google.android.gms.internal.p000firebaseauthapi.p3 p3Var = com.google.android.gms.internal.p000firebaseauthapi.p3.f16713d;
        ArrayList arrayList = new ArrayList(deVar.s());
        Iterator it = deVar.z().iterator();
        while (true) {
            Object objCast = null;
            boolean z8 = false;
            if (!it.hasNext()) {
                List<com.google.android.gms.internal.p000firebaseauthapi.i3> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                if (com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.n3.class)) {
                    objCast = com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(o3Var);
                } else if (com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.p3.class) && !((AtomicBoolean) com.google.android.gms.internal.p000firebaseauthapi.o5.f16686a.f16515b).get()) {
                    objCast = com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(new com.google.android.gms.internal.p000firebaseauthapi.p3(0));
                }
                if (objCast == null) {
                    HashSet hashSet = new HashSet();
                    for (com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var : listUnmodifiableList) {
                        int i4 = i3Var.f16498d;
                        if (hashSet.contains(Integer.valueOf(i4))) {
                            throw new GeneralSecurityException(s.f0.n("KeyID ", i4, " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                        }
                        hashSet.add(Integer.valueOf(i4));
                        if (i3Var.f16499e) {
                            z8 = true;
                        }
                    }
                    if (!z8) {
                        throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                    }
                }
                return new rb1(listUnmodifiableList, new HashMap(), 1);
            }
            com.google.android.gms.internal.p000firebaseauthapi.be beVar = (com.google.android.gms.internal.p000firebaseauthapi.be) it.next();
            int iT = beVar.t();
            try {
                we.d dVarG = g(beVar);
                com.google.android.gms.internal.p000firebaseauthapi.n3 n3Var = (com.google.android.gms.internal.p000firebaseauthapi.n3) (com.google.android.gms.internal.p000firebaseauthapi.n3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.n3.class) ? com.google.android.gms.internal.p000firebaseauthapi.n3.class.cast(o3Var) : (!com.google.android.gms.internal.p000firebaseauthapi.n3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.p3.class) || ((AtomicBoolean) com.google.android.gms.internal.p000firebaseauthapi.o5.f16686a.f16515b).get()) ? null : com.google.android.gms.internal.p000firebaseauthapi.n3.class.cast(new com.google.android.gms.internal.p000firebaseauthapi.p3(0)));
                if (n3Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                z7Var = n3Var.c(dVarG);
                z2 = false;
            } catch (GeneralSecurityException e10) {
                if ((com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.n3.class) ? com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(o3Var) : (!com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.p3.class) || ((AtomicBoolean) com.google.android.gms.internal.p000firebaseauthapi.o5.f16686a.f16515b).get()) ? null : com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(new com.google.android.gms.internal.p000firebaseauthapi.p3(0))) == null) {
                    throw e10;
                }
                z7Var = new com.google.android.gms.internal.p000firebaseauthapi.z7(g(beVar), p3Var);
                z2 = true;
            }
            com.google.android.gms.internal.p000firebaseauthapi.g3 g3Var = z7Var;
            if (com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.n3.class)) {
                objCast = com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(o3Var);
            } else if (com.google.android.gms.internal.p000firebaseauthapi.p3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.p3.class) && !((AtomicBoolean) com.google.android.gms.internal.p000firebaseauthapi.o5.f16686a.f16515b).get()) {
                objCast = com.google.android.gms.internal.p000firebaseauthapi.p3.class.cast(new com.google.android.gms.internal.p000firebaseauthapi.p3(0));
            }
            if (objCast == null && !k(beVar.z())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            arrayList.add(new com.google.android.gms.internal.p000firebaseauthapi.i3(g3Var, beVar.z(), iT, iT == deVar.x(), z2));
        }
    }

    public static we.d g(com.google.android.gms.internal.p000firebaseauthapi.be beVar) {
        return we.d.t(beVar.y().z(), beVar.y().y(), com.google.android.gms.internal.p000firebaseauthapi.b8.k(beVar.y().w()), com.google.android.gms.internal.p000firebaseauthapi.b8.o(beVar.B()), beVar.B() == 4 ? null : Integer.valueOf(beVar.t()));
    }

    public static boolean k(int i4) {
        int i10 = com.google.android.gms.internal.p000firebaseauthapi.f3.f16416a[t.f.d(i4)];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    public static final rb1 r(ps0 ps0Var) throws GeneralSecurityException {
        int i4;
        int i10;
        ap0 ap0Var = s80.I;
        ub1 ub1VarU = (ub1) ps0Var.f11737b;
        if (ub1VarU == null) {
            try {
                ju0 ju0VarC = ub1VarU instanceof gf1 ? ((gf1) ub1VarU).f8268a : ((eg1) nf1.f10886b.f10887a.get()).c(ub1VarU);
                hj1 hj1VarC = ij1.C();
                String str = (String) ju0VarC.f9494b;
                hj1VarC.c();
                ((ij1) hj1VarC.f6964b).E(str);
                qo1 qo1Var = (qo1) ju0VarC.f9495c;
                hj1VarC.c();
                ((ij1) hj1VarC.f6964b).F(qo1Var);
                int I = r41.I((wb1) ju0VarC.f9496d);
                hj1VarC.c();
                ((ij1) hj1VarC.f6964b).H(I);
                ub1VarU = s80.u(((ij1) hj1VarC.e()).b());
            } catch (GeneralSecurityException e10) {
                throw new bb.m(6, "Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(ub1VarU)), e10);
            }
        }
        com.google.android.gms.common.api.internal.z zVar = new com.google.android.gms.common.api.internal.z(5);
        ArrayList arrayList = (ArrayList) zVar.f6057b;
        zVar.f6058c = ap0Var;
        pb1 pb1Var = new pb1(ub1VarU);
        bc1 bc1Var = bc1.f6540e;
        pb1Var.f11593c = bc1Var;
        pb1Var.f11591a = true;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            ((pb1) obj).f11591a = false;
        }
        arrayList.add(pb1Var);
        if (zVar.f6056a) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        zVar.f6056a = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i13 = 0;
        while (i13 < arrayList.size() - 1) {
            int i14 = i13 + 1;
            if (((pb1) arrayList.get(i13)).f11593c == bc1Var && ((pb1) arrayList.get(i14)).f11593c != bc1Var) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
            i13 = i14;
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        int i15 = 0;
        Integer num = null;
        while (i15 < size2) {
            Object obj2 = arrayList.get(i15);
            i15++;
            pb1 pb1Var2 = (pb1) obj2;
            pb1Var2.getClass();
            ub1 ub1Var = pb1Var2.f11592b;
            bc1 bc1Var2 = pb1Var2.f11593c;
            if (bc1Var2 == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            if (bc1Var2 == bc1Var) {
                int i16 = 0;
                while (true) {
                    if (i16 != 0 && !hashSet.contains(Integer.valueOf(i16))) {
                        break;
                    }
                    int i17 = fg1.f8007a;
                    i16 = 0;
                    while (i16 == 0) {
                        byte[] bArrA = dg1.a(4);
                        i16 = ((bArrA[1] & 255) << 16) | ((bArrA[0] & 255) << 24) | ((bArrA[2] & 255) << 8) | (bArrA[3] & 255);
                    }
                }
                i4 = i16;
            } else {
                i4 = 0;
            }
            Integer numValueOf = Integer.valueOf(i4);
            if (hashSet.contains(numValueOf)) {
                int i18 = i4;
                throw new GeneralSecurityException(x8.b.a(new StringBuilder(String.valueOf(i18).length() + 31), "Id ", i18, " is used twice in the keyset"));
            }
            hashSet.add(numValueOf);
            if (((ap0) zVar.f6058c) == null) {
                throw new GeneralSecurityException("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
            }
            tt ttVarB = if1.f9037b.b(ub1Var, true != ub1Var.a() ? null : numValueOf);
            Object obj3 = ob1.f11271c;
            if (obj3.equals(obj3)) {
                i10 = 3;
            } else if (ob1.f11272d.equals(obj3)) {
                i10 = 4;
            } else {
                if (!ob1.f11273e.equals(obj3)) {
                    throw new IllegalStateException("Unknown key status");
                }
                i10 = 5;
            }
            boolean z2 = pb1Var2.f11591a;
            qb1 qb1Var = new qb1(ttVarB, i10, i4, z2, false);
            if (z2) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                num = numValueOf;
            }
            arrayList2.add(qb1Var);
        }
        if (num == null) {
            throw new GeneralSecurityException("No primary was set");
        }
        HashMap map = (HashMap) zVar.f6059d;
        rb1 rb1Var = new rb1(arrayList2, map, i11);
        if (map.get(hf1.class) == null) {
            return rb1Var;
        }
        throw new ClassCastException();
    }

    public static n8 t(mj1 mj1Var) {
        return n8.b(mj1Var.z().z(), mj1Var.z().A(), r41.A(mj1Var.z().F()), r41.G(mj1Var.F()), mj1Var.F() == 5 ? null : Integer.valueOf(mj1Var.A()));
    }

    public static boolean u(int i4) {
        int i10 = i4 - 2;
        return i10 == 1 || i10 == 2 || i10 == 3;
    }

    public com.google.android.gms.internal.p000firebaseauthapi.i3 e(int i4) {
        List list = this.f12371b;
        if (i4 < 0 || i4 >= list.size()) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.k("Invalid index ", i4, list.size(), " for keyset of size "));
        }
        com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var = (com.google.android.gms.internal.p000firebaseauthapi.i3) list.get(i4);
        if (!k(i3Var.f16496b)) {
            throw new IllegalStateException(s.f0.n("Keyset-Entry at position ", i4, " has wrong status"));
        }
        if (i3Var.f16500f) {
            throw new IllegalStateException(s.f0.n("Keyset-Entry at position ", i4, " didn't parse correctly"));
        }
        return (com.google.android.gms.internal.p000firebaseauthapi.i3) list.get(i4);
    }

    public Object f(com.google.android.gms.internal.p000firebaseauthapi.b3 b3Var, Class cls) throws GeneralSecurityException {
        List list;
        String str;
        com.google.android.gms.internal.p000firebaseauthapi.de deVarP = p();
        int i4 = com.google.android.gms.internal.p000firebaseauthapi.q3.f16745a;
        int iX = deVarP.x();
        int i10 = 0;
        int i11 = 0;
        boolean z2 = false;
        for (com.google.android.gms.internal.p000firebaseauthapi.be beVar : deVarP.z()) {
            if (beVar.z() == 2) {
                if (!beVar.s()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(beVar.t())));
                }
                if (beVar.B() == 1) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(beVar.t())));
                }
                if (beVar.z() == 1) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(beVar.t())));
                }
                if (beVar.t() == iX) {
                    if (z2) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z2 = true;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        while (true) {
            list = this.f12371b;
            if (i10 >= list.size()) {
                return b3Var.a(this, cls);
            }
            if (((com.google.android.gms.internal.p000firebaseauthapi.i3) list.get(i10)).f16500f || !k(((com.google.android.gms.internal.p000firebaseauthapi.i3) list.get(i10)).f16496b)) {
                break;
            }
            i10++;
        }
        com.google.android.gms.internal.p000firebaseauthapi.g3 g3Var = ((com.google.android.gms.internal.p000firebaseauthapi.i3) list.get(i10)).f16495a;
        if (g3Var instanceof com.google.android.gms.internal.p000firebaseauthapi.z7) {
            com.google.android.gms.internal.p000firebaseauthapi.p3 p3Var = com.google.android.gms.internal.p000firebaseauthapi.p3.f16713d;
            we.d dVar = ((com.google.android.gms.internal.p000firebaseauthapi.z7) g3Var).Y;
            com.google.android.gms.internal.p000firebaseauthapi.z7.B0(dVar, p3Var);
            str = (String) dVar.f34990b;
        } else {
            str = "(unknown)";
        }
        throw new GeneralSecurityException("Key parsing of key with index " + i10 + " and type_url " + str + " failed, unable to get primitive");
    }

    public void h() {
        if (this.f12372c.get(com.google.android.gms.internal.p000firebaseauthapi.b8.class) != null) {
            throw new ClassCastException();
        }
    }

    public void i(com.google.android.gms.internal.p000firebaseauthapi.f fVar, com.google.android.gms.internal.p000firebaseauthapi.n7 n7Var, byte[] bArr) throws IOException {
        com.google.android.gms.internal.p000firebaseauthapi.de deVarP = p();
        byte[] bArrB = n7Var.b(deVarP.c(), bArr);
        com.google.android.gms.internal.p000firebaseauthapi.pc pcVarV = com.google.android.gms.internal.p000firebaseauthapi.qc.v();
        com.google.android.gms.internal.p000firebaseauthapi.i1 i1VarF = com.google.android.gms.internal.p000firebaseauthapi.f1.f(bArrB, 0, bArrB.length);
        pcVarV.f();
        com.google.android.gms.internal.p000firebaseauthapi.qc.t((com.google.android.gms.internal.p000firebaseauthapi.qc) pcVarV.f16798b, i1VarF);
        com.google.android.gms.internal.p000firebaseauthapi.ie ieVarA = com.google.android.gms.internal.p000firebaseauthapi.q3.a(deVarP);
        pcVarV.f();
        com.google.android.gms.internal.p000firebaseauthapi.qc.u((com.google.android.gms.internal.p000firebaseauthapi.qc) pcVarV.f16798b, ieVarA);
        if (!((SharedPreferences.Editor) fVar.f16407c).putString((String) fVar.f16406b, com.google.android.gms.internal.p000firebaseauthapi.b8.w(((com.google.android.gms.internal.p000firebaseauthapi.qc) pcVarV.d()).c())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    public void j(com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var) throws GeneralSecurityException, IOException {
        String str;
        com.google.android.gms.internal.p000firebaseauthapi.de deVarP = p();
        for (com.google.android.gms.internal.p000firebaseauthapi.be beVar : deVarP.z()) {
            if (beVar.y().w() == 1 || beVar.y().w() == 2 || beVar.y().w() == 3) {
                switch (beVar.y().w()) {
                    case 1:
                        str = "UNKNOWN_KEYMATERIAL";
                        break;
                    case 2:
                        str = "SYMMETRIC";
                        break;
                    case 3:
                        str = "ASYMMETRIC_PRIVATE";
                        break;
                    case 4:
                        str = "ASYMMETRIC_PUBLIC";
                        break;
                    case 5:
                        str = "REMOTE";
                        break;
                    case 6:
                        str = "UNRECOGNIZED";
                        break;
                    default:
                        throw null;
                }
                throw new GeneralSecurityException(com.google.android.recaptcha.internal.a.l("keyset contains key material of type ", str, " for type url ", beVar.y().z()));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) i7Var.f16515b;
        try {
            deVarP.getClass();
            com.google.android.gms.internal.p000firebaseauthapi.de deVar = deVarP;
            int iB = deVar.b(null);
            if (iB > 4096) {
                iB = 4096;
            }
            com.google.android.gms.internal.p000firebaseauthapi.o1 o1Var = new com.google.android.gms.internal.p000firebaseauthapi.o1(byteArrayOutputStream, iB);
            deVar.k(o1Var);
            if (o1Var.f16681d > 0) {
                o1Var.w();
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public rb1 l() throws GeneralSecurityException {
        com.google.android.gms.internal.p000firebaseauthapi.g3 z7Var;
        List<com.google.android.gms.internal.p000firebaseauthapi.i3> list = this.f12371b;
        ArrayList arrayList = new ArrayList(list.size());
        for (com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var : list) {
            if (i3Var.a() instanceof com.google.android.gms.internal.p000firebaseauthapi.p6) {
                z7Var = ((com.google.android.gms.internal.p000firebaseauthapi.p6) i3Var.a()).B0();
            } else {
                if (!(i3Var.a() instanceof com.google.android.gms.internal.p000firebaseauthapi.z7)) {
                    throw new GeneralSecurityException("Cannot get Public Key for key of type ".concat(String.valueOf(i3Var.a().getClass())));
                }
                we.d dVar = ((com.google.android.gms.internal.p000firebaseauthapi.z7) i3Var.a()).Y;
                String str = (String) dVar.f34990b;
                com.google.android.gms.internal.p000firebaseauthapi.x7 x7VarE = com.google.android.gms.internal.p000firebaseauthapi.s7.f16812d.e(str);
                if (!(x7VarE instanceof com.google.android.gms.internal.p000firebaseauthapi.a8)) {
                    throw new GeneralSecurityException(s.f0.o("manager for key type ", str, " is not a PrivateKeyManager"));
                }
                com.google.android.gms.internal.p000firebaseauthapi.a8 a8Var = (com.google.android.gms.internal.p000firebaseauthapi.a8) x7VarE;
                we.d dVarT = we.d.t(a8Var.f16951a, (com.google.android.gms.internal.p000firebaseauthapi.f1) dVar.f34991c, com.google.android.gms.internal.p000firebaseauthapi.b8.k(a8Var.f16953c), com.google.android.gms.internal.p000firebaseauthapi.b8.o(4), null);
                com.google.android.gms.internal.p000firebaseauthapi.g8 g8Var = com.google.android.gms.internal.p000firebaseauthapi.g8.f16459b;
                com.google.android.gms.internal.p000firebaseauthapi.g3 g3VarC = ((com.google.android.gms.internal.p000firebaseauthapi.w8) g8Var.f16460a.get()).c(dVarT);
                if (!(g3VarC instanceof com.google.android.gms.internal.p000firebaseauthapi.p6)) {
                    throw new GeneralSecurityException("Key not private key");
                }
                we.d dVarB = ((com.google.android.gms.internal.p000firebaseauthapi.w8) g8Var.f16460a.get()).b(((com.google.android.gms.internal.p000firebaseauthapi.p6) g3VarC).B0());
                com.google.android.gms.internal.p000firebaseauthapi.sd sdVarS = com.google.android.gms.internal.p000firebaseauthapi.td.s();
                String str2 = (String) dVarB.f34990b;
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.v((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, str2);
                com.google.android.gms.internal.p000firebaseauthapi.f1 f1Var = (com.google.android.gms.internal.p000firebaseauthapi.f1) dVarB.f34991c;
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.u((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, f1Var);
                int iA = com.google.android.gms.internal.p000firebaseauthapi.b8.a((com.google.android.gms.internal.p000firebaseauthapi.e3) dVarB.f34992d);
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.t((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, iA);
                com.google.android.gms.internal.p000firebaseauthapi.td tdVar = (com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.d();
                z7Var = new com.google.android.gms.internal.p000firebaseauthapi.z7(we.d.t(tdVar.z(), tdVar.y(), com.google.android.gms.internal.p000firebaseauthapi.b8.k(tdVar.w()), (com.google.android.gms.internal.p000firebaseauthapi.m3) dVar.f34993e, (Integer) dVar.f34994f), null);
            }
            com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var2 = new com.google.android.gms.internal.p000firebaseauthapi.i3(z7Var, i3Var.f16496b, i3Var.f16498d, i3Var.f16499e, false);
            int i4 = i3Var.f16498d;
            Integer numY = z7Var.Y();
            if (numY != null && numY.intValue() != i4) {
                throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
            }
            arrayList.add(i3Var2);
        }
        rb1 rb1Var = new rb1(arrayList, this.f12372c, 1);
        rb1Var.h();
        return rb1Var;
    }

    public nj1 m() throws GeneralSecurityException {
        kj1 kj1VarE = nj1.E();
        for (qb1 qb1Var : this.f12371b) {
            tt ttVar = qb1Var.f11979a;
            int i4 = qb1Var.f11981c;
            int i10 = qb1Var.f11984f;
            xb1 xb1Var = (xb1) (xb1.class.equals(xb1.class) ? xb1.class.cast(s80.H) : (!xb1.class.equals(bc1.class) || ((AtomicBoolean) me1.f10585a.f12909b).get()) ? null : xb1.class.cast(new bc1(0)));
            if (xb1Var == null) {
                throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
            }
            n8 n8VarD = xb1Var.d(ttVar);
            Integer numR = ttVar.r();
            if (numR != null && numR.intValue() != i4) {
                throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
            }
            lj1 lj1VarB = mj1.B();
            fj1 fj1VarB = gj1.B();
            String str = (String) n8VarD.f10801b;
            fj1VarB.c();
            ((gj1) fj1VarB.f6964b).D(str);
            qo1 qo1Var = (qo1) n8VarD.f10802c;
            fj1VarB.c();
            ((gj1) fj1VarB.f6964b).E(qo1Var);
            int iR = r41.r((vb1) n8VarD.f10803d);
            fj1VarB.c();
            ((gj1) fj1VarB.f6964b).G(iR);
            lj1VarB.c();
            ((mj1) lj1VarB.f6964b).C((gj1) fj1VarB.e());
            lj1VarB.c();
            ((mj1) lj1VarB.f6964b).G(i10);
            lj1VarB.c();
            ((mj1) lj1VarB.f6964b).D(i4);
            int I = r41.I((wb1) n8VarD.f10804e);
            lj1VarB.c();
            ((mj1) lj1VarB.f6964b).H(I);
            mj1 mj1Var = (mj1) lj1VarB.e();
            kj1VarE.c();
            ((nj1) kj1VarE.f6964b).G(mj1Var);
            if (qb1Var.f11982d) {
                kj1VarE.c();
                ((nj1) kj1VarE.f6964b).F(i4);
            }
        }
        return (nj1) kj1VarE.e();
    }

    public qb1 n() {
        for (qb1 qb1Var : this.f12371b) {
            if (qb1Var != null && qb1Var.f11982d) {
                if (qb1Var.f11980b == ob1.f11271c) {
                    return qb1Var;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    public com.google.android.gms.internal.p000firebaseauthapi.i3 o() {
        for (com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var : this.f12371b) {
            if (i3Var != null && i3Var.f16499e) {
                if (i3Var.f16497c == com.google.android.gms.internal.p000firebaseauthapi.e3.f16354c) {
                    return i3Var;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    public com.google.android.gms.internal.p000firebaseauthapi.de p() {
        try {
            com.google.android.gms.internal.p000firebaseauthapi.ce ceVarY = com.google.android.gms.internal.p000firebaseauthapi.de.y();
            for (com.google.android.gms.internal.p000firebaseauthapi.i3 i3Var : this.f12371b) {
                com.google.android.gms.internal.p000firebaseauthapi.g3 g3VarA = i3Var.a();
                int i4 = i3Var.f16498d;
                int i10 = i3Var.f16496b;
                com.google.android.gms.internal.p000firebaseauthapi.n3 n3Var = (com.google.android.gms.internal.p000firebaseauthapi.n3) (com.google.android.gms.internal.p000firebaseauthapi.n3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.n3.class) ? com.google.android.gms.internal.p000firebaseauthapi.n3.class.cast(com.google.android.gms.internal.p000firebaseauthapi.b8.f16236b) : (!com.google.android.gms.internal.p000firebaseauthapi.n3.class.equals(com.google.android.gms.internal.p000firebaseauthapi.p3.class) || ((AtomicBoolean) com.google.android.gms.internal.p000firebaseauthapi.o5.f16686a.f16515b).get()) ? null : com.google.android.gms.internal.p000firebaseauthapi.n3.class.cast(new com.google.android.gms.internal.p000firebaseauthapi.p3(0)));
                if (n3Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
                }
                we.d dVarB = n3Var.b(g3VarA);
                Integer numY = g3VarA.Y();
                if (numY != null && numY.intValue() != i4) {
                    throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                }
                com.google.android.gms.internal.p000firebaseauthapi.ae aeVarA = com.google.android.gms.internal.p000firebaseauthapi.be.A();
                com.google.android.gms.internal.p000firebaseauthapi.sd sdVarS = com.google.android.gms.internal.p000firebaseauthapi.td.s();
                String str = (String) dVarB.f34990b;
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.v((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, str);
                com.google.android.gms.internal.p000firebaseauthapi.f1 f1Var = (com.google.android.gms.internal.p000firebaseauthapi.f1) dVarB.f34991c;
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.u((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, f1Var);
                int iA = com.google.android.gms.internal.p000firebaseauthapi.b8.a((com.google.android.gms.internal.p000firebaseauthapi.e3) dVarB.f34992d);
                sdVarS.f();
                com.google.android.gms.internal.p000firebaseauthapi.td.t((com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.f16798b, iA);
                aeVarA.f();
                com.google.android.gms.internal.p000firebaseauthapi.be.v((com.google.android.gms.internal.p000firebaseauthapi.be) aeVarA.f16798b, (com.google.android.gms.internal.p000firebaseauthapi.td) sdVarS.d());
                aeVarA.f();
                ((com.google.android.gms.internal.p000firebaseauthapi.be) aeVarA.f16798b).zzg = hc.e(i10);
                aeVarA.f();
                ((com.google.android.gms.internal.p000firebaseauthapi.be) aeVarA.f16798b).zzh = i4;
                int iB = com.google.android.gms.internal.p000firebaseauthapi.b8.b((com.google.android.gms.internal.p000firebaseauthapi.m3) dVarB.f34993e);
                aeVarA.f();
                ((com.google.android.gms.internal.p000firebaseauthapi.be) aeVarA.f16798b).zzi = hc.d(iB);
                com.google.android.gms.internal.p000firebaseauthapi.be beVar = (com.google.android.gms.internal.p000firebaseauthapi.be) aeVarA.d();
                ceVarY.f();
                com.google.android.gms.internal.p000firebaseauthapi.de.w((com.google.android.gms.internal.p000firebaseauthapi.de) ceVarY.f16798b, beVar);
                if (i3Var.f16499e) {
                    ceVarY.f();
                    ((com.google.android.gms.internal.p000firebaseauthapi.de) ceVarY.f16798b).zze = i4;
                }
            }
            return (com.google.android.gms.internal.p000firebaseauthapi.de) ceVarY.d();
        } catch (GeneralSecurityException e10) {
            throw new bb.m(9, e10);
        }
    }

    public qb1 q(int i4) {
        List list = this.f12371b;
        if (i4 < 0 || i4 >= list.size()) {
            int size = list.size();
            throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 34 + String.valueOf(size).length()), "Invalid index ", i4, " for keyset of size ", size));
        }
        qb1 qb1Var = (qb1) list.get(i4);
        if (!u(qb1Var.f11984f)) {
            throw new IllegalStateException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 42), "Keyset-Entry at position ", i4, " has wrong status"));
        }
        if (qb1Var.f11983e) {
            throw new IllegalStateException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 48), "Keyset-Entry at position ", i4, " didn't parse correctly"));
        }
        return (qb1) list.get(i4);
    }

    public Object s(mb1 mb1Var, Class cls) throws GeneralSecurityException {
        String str;
        int i4 = 0;
        while (true) {
            List list = this.f12371b;
            if (i4 >= list.size()) {
                throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
            }
            ob1 ob1Var = ((qb1) list.get(i4)).f11980b;
            ob1 ob1Var2 = ob1.f11271c;
            if (ob1Var == ob1Var2) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (((qb1) list.get(i10)).f11983e || !u(((qb1) list.get(i10)).f11984f)) {
                        tt ttVar = ((qb1) list.get(i10)).f11979a;
                        if (ttVar instanceof ff1) {
                            n8 n8Var = ((ff1) ttVar).N;
                            Object obj = n8Var.f10803d;
                            str = (String) n8Var.f10801b;
                        } else {
                            str = "(unknown)";
                        }
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + String.valueOf(i10).length() + 44 + 32);
                        sb2.append("Key parsing of key with index ");
                        sb2.append(i10);
                        sb2.append(" and type_url ");
                        sb2.append(str);
                        sb2.append(" failed, unable to get primitive");
                        throw new GeneralSecurityException(sb2.toString());
                    }
                }
                int i11 = dc1.f7250a;
                boolean z2 = false;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    qb1 qb1VarQ = q(i12);
                    if (qb1VarQ.f11980b == ob1Var2 && qb1VarQ.f11982d) {
                        if (z2) {
                            throw new GeneralSecurityException("keyset contains multiple primary keys");
                        }
                        z2 = true;
                    }
                }
                return mb1Var.c(this, cls);
            }
            i4++;
        }
    }

    public final String toString() {
        switch (this.f12370a) {
            case 0:
                try {
                    nj1 nj1VarM = m();
                    int i4 = dc1.f7250a;
                    oj1 oj1VarZ = rj1.z();
                    int iZ = nj1VarM.z();
                    oj1VarZ.c();
                    ((rj1) oj1VarZ.f6964b).A(iZ);
                    for (mj1 mj1Var : nj1VarM.A()) {
                        pj1 pj1VarZ = qj1.z();
                        String strZ = mj1Var.z().z();
                        pj1VarZ.c();
                        ((qj1) pj1VarZ.f6964b).A(strZ);
                        int iE = mj1Var.E();
                        pj1VarZ.c();
                        ((qj1) pj1VarZ.f6964b).C(iE);
                        int iF = mj1Var.F();
                        pj1VarZ.c();
                        ((qj1) pj1VarZ.f6964b).D(iF);
                        int iA = mj1Var.A();
                        pj1VarZ.c();
                        ((qj1) pj1VarZ.f6964b).B(iA);
                        qj1 qj1Var = (qj1) pj1VarZ.e();
                        oj1VarZ.c();
                        ((rj1) oj1VarZ.f6964b).B(qj1Var);
                    }
                    return ((rj1) oj1VarZ.e()).toString();
                } catch (GeneralSecurityException e10) {
                    throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e10);
                }
            default:
                return com.google.android.gms.internal.p000firebaseauthapi.q3.a(p()).toString();
        }
    }
}

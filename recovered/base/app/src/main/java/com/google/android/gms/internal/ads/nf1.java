package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final nf1 f10886b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f10887a = new AtomicReference(new eg1(new qc1(2)));

    static {
        try {
            nf1 nf1Var = new nf1();
            nf1Var.a(new af1(ff1.class, he1.E));
            nf1Var.c(new rf1(gf1.class, he1.F));
            f10886b = nf1Var;
        } catch (Exception e10) {
            throw new bb.m(6, e10);
        }
    }

    public final synchronized void a(af1 af1Var) {
        AtomicReference atomicReference = this.f10887a;
        qc1 qc1Var = new qc1((eg1) atomicReference.get());
        HashMap map = (HashMap) qc1Var.f11989b;
        Class cls = af1Var.f6210a;
        if (map.containsKey(cls)) {
            af1 af1Var2 = (af1) map.get(cls);
            if (!af1Var2.equals(af1Var) || !af1Var.equals(af1Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(cls.toString()));
            }
        } else {
            map.put(cls, af1Var);
        }
        atomicReference.set(new eg1(qc1Var));
    }

    public final synchronized void b(ye1 ye1Var) {
        AtomicReference atomicReference = this.f10887a;
        qc1 qc1Var = new qc1((eg1) atomicReference.get());
        HashMap map = (HashMap) qc1Var.f11990c;
        String str = ye1Var.f14855a;
        if (map.containsKey(str)) {
            ye1 ye1Var2 = (ye1) map.get(str);
            if (!ye1Var2.equals(ye1Var) || !ye1Var.equals(ye1Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, ye1Var);
        }
        atomicReference.set(new eg1(qc1Var));
    }

    public final synchronized void c(rf1 rf1Var) {
        AtomicReference atomicReference = this.f10887a;
        qc1 qc1Var = new qc1((eg1) atomicReference.get());
        HashMap map = (HashMap) qc1Var.f11991d;
        Class cls = rf1Var.f12418a;
        if (map.containsKey(cls)) {
            rf1 rf1Var2 = (rf1) map.get(cls);
            if (!rf1Var2.equals(rf1Var) || !rf1Var.equals(rf1Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(cls.toString()));
            }
        } else {
            map.put(cls, rf1Var);
        }
        atomicReference.set(new eg1(qc1Var));
    }

    public final synchronized void d(pf1 pf1Var) {
        AtomicReference atomicReference = this.f10887a;
        qc1 qc1Var = new qc1((eg1) atomicReference.get());
        HashMap map = (HashMap) qc1Var.f11992e;
        String str = pf1Var.f11645a;
        if (map.containsKey(str)) {
            pf1 pf1Var2 = (pf1) map.get(str);
            if (!pf1Var2.equals(pf1Var) || !pf1Var.equals(pf1Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, pf1Var);
        }
        atomicReference.set(new eg1(qc1Var));
    }
}

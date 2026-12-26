package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final mf1 f10594b = new mf1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f10595a = new AtomicReference(new ag1(new yf1(0)));

    public final synchronized void a(wf1 wf1Var) {
        AtomicReference atomicReference = this.f10595a;
        yf1 yf1Var = new yf1((ag1) atomicReference.get());
        yf1Var.a(wf1Var);
        atomicReference.set(new ag1(yf1Var));
    }

    public final synchronized void b(cg1 cg1Var) {
        AtomicReference atomicReference = this.f10595a;
        yf1 yf1Var = new yf1((ag1) atomicReference.get());
        HashMap map = yf1Var.f14866b;
        Class clsZza = cg1Var.zza();
        if (map.containsKey(clsZza)) {
            cg1 cg1Var2 = (cg1) map.get(clsZza);
            if (!cg1Var2.equals(cg1Var) || !cg1Var.equals(cg1Var2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsZza.toString()));
            }
        } else {
            map.put(clsZza, cg1Var);
        }
        atomicReference.set(new ag1(yf1Var));
    }
}

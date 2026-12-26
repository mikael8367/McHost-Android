package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d8 f16325b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16326a = new HashMap();

    static {
        y3 y3Var = new y3(12);
        d8 d8Var = new d8();
        try {
            d8Var.b(y3Var, c8.class);
            f16325b = d8Var;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public final g3 a(l3 l3Var, Integer num) {
        g3 g3VarA;
        synchronized (this) {
            y3 y3Var = (y3) this.f16326a.get(l3Var.getClass());
            if (y3Var == null) {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + String.valueOf(l3Var) + ": no key creator for this class was registered.");
            }
            g3VarA = y3Var.a(l3Var, num);
        }
        return g3VarA;
    }

    public final synchronized void b(y3 y3Var, Class cls) {
        try {
            y3 y3Var2 = (y3) this.f16326a.get(cls);
            if (y3Var2 != null && !y3Var2.equals(y3Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + String.valueOf(cls) + " already inserted");
            }
            this.f16326a.put(cls, y3Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class if1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final if1 f9037b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9038a = new HashMap();

    static {
        jc1 jc1Var = jc1.f9362k;
        if1 if1Var = new if1();
        try {
            if1Var.a(jc1Var, gf1.class);
            f9037b = if1Var;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public final synchronized void a(we1 we1Var, Class cls) {
        try {
            HashMap map = this.f9038a;
            we1 we1Var2 = (we1) map.get(cls);
            if (we1Var2 != null && !we1Var2.equals(we1Var)) {
                String string = cls.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 60);
                sb2.append("Different key creator for parameters class ");
                sb2.append(string);
                sb2.append(" already inserted");
                throw new GeneralSecurityException(sb2.toString());
            }
            map.put(cls, we1Var);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final tt b(ub1 ub1Var, Integer num) {
        tt ttVarA;
        synchronized (this) {
            we1 we1Var = (we1) this.f9038a.get(ub1Var.getClass());
            if (we1Var == null) {
                String string = ub1Var.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 86);
                sb2.append("Cannot create a new key for parameters ");
                sb2.append(string);
                sb2.append(": no key creator for this class was registered.");
                throw new GeneralSecurityException(sb2.toString());
            }
            ttVarA = we1Var.a(ub1Var, num);
        }
        return ttVarA;
    }
}

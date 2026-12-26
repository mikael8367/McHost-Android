package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import com.google.android.gms.internal.ads.hc;
import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f16811c = Logger.getLogger(s7.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s7 f16812d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f16813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f16814b;

    static {
        s7 s7Var = new s7();
        s7Var.f16813a = new ConcurrentHashMap();
        s7Var.f16814b = new ConcurrentHashMap();
        f16812d = s7Var;
    }

    public final x7 a(Class cls, String str) throws GeneralSecurityException {
        x7 x7VarE = e(str);
        if (x7VarE.f16952b.equals(cls)) {
            return x7VarE;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(x7VarE.getClass());
        String strValueOf2 = String.valueOf(x7VarE.f16952b);
        StringBuilder sbL = a.l("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", which only supports: ");
        sbL.append(strValueOf2);
        throw new GeneralSecurityException(sbL.toString());
    }

    public final synchronized void b(x7 x7Var, int i4, boolean z2) {
        try {
            if (!(i4 != 1 ? hc.b(i4) : hc.c(i4))) {
                throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
            }
            d(x7Var, z2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void c(x7 x7Var, boolean z2) {
        b(x7Var, 1, z2);
    }

    public final synchronized void d(x7 x7Var, boolean z2) {
        try {
            String str = x7Var.f16951a;
            if (z2 && this.f16814b.containsKey(str) && !((Boolean) this.f16814b.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
            }
            x7 x7Var2 = (x7) this.f16813a.get(str);
            if (x7Var2 != null && !x7Var2.getClass().equals(x7Var.getClass())) {
                f16811c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + x7Var2.getClass().getName() + ", cannot be re-registered with " + x7Var.getClass().getName());
            }
            this.f16813a.putIfAbsent(str, x7Var);
            this.f16814b.put(str, Boolean.valueOf(z2));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized x7 e(String str) {
        if (!this.f16813a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (x7) this.f16813a.get(str);
    }
}

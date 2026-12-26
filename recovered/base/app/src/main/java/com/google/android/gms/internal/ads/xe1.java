package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xe1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f14557c = Logger.getLogger(xe1.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final xe1 f14558d = new xe1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f14559a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f14560b = new ConcurrentHashMap();

    public final synchronized void a(df1 df1Var, boolean z2) {
        c(df1Var, 1, z2);
    }

    public final df1 b(Class cls, String str) throws GeneralSecurityException {
        df1 df1VarD = d(str);
        if (df1VarD.f7264b.equals(cls)) {
            return df1VarD;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(df1VarD.getClass());
        String string = df1VarD.f7264b.toString();
        StringBuilder sb2 = new StringBuilder(a4.a.c(name.length() + 53, 23, strValueOf) + string.length());
        a4.a.u(sb2, "Primitive type ", name, " not supported by key manager of type ", strValueOf);
        throw new GeneralSecurityException(l.c.n(sb2, ", which only supports: ", string));
    }

    public final synchronized void c(df1 df1Var, int i4, boolean z2) {
        if (!bp1.t(i4)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        e(df1Var, z2);
    }

    public final synchronized df1 d(String str) {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = this.f14559a;
        if (!concurrentHashMap.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 98);
            sb2.append("No key manager found for key type ");
            sb2.append(str);
            sb2.append(", see https://developers.google.com/tink/faq/registration_errors");
            throw new GeneralSecurityException(sb2.toString());
        }
        return (df1) concurrentHashMap.get(str);
    }

    public final synchronized void e(df1 df1Var, boolean z2) {
        try {
            String str = df1Var.f7263a;
            if (z2) {
                ConcurrentHashMap concurrentHashMap = this.f14560b;
                if (concurrentHashMap.containsKey(str) && !((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
            }
            ConcurrentHashMap concurrentHashMap2 = this.f14559a;
            df1 df1Var2 = (df1) concurrentHashMap2.get(str);
            if (df1Var2 != null && !df1Var2.getClass().equals(df1Var.getClass())) {
                f14557c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + df1Var2.getClass().getName() + ", cannot be re-registered with " + df1Var.getClass().getName());
            }
            concurrentHashMap2.putIfAbsent(str, df1Var);
            this.f14560b.put(str, Boolean.valueOf(z2));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

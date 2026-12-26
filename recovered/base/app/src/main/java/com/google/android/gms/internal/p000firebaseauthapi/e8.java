package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e8 f16396b = new e8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f16397a = new ConcurrentHashMap();

    public final void a(z3 z3Var, Class cls) throws GeneralSecurityException {
        z3 z3Var2 = (z3) this.f16397a.putIfAbsent(cls, z3Var);
        if (z3Var2 != null && !z3Var2.equals(z3Var)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
    }
}

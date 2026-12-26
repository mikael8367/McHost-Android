package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kf1 f9816b = new kf1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f9817a = new ConcurrentHashMap();

    public final void a(jf1 jf1Var, Class cls) throws GeneralSecurityException {
        jf1 jf1Var2 = (jf1) this.f9817a.putIfAbsent(cls, jf1Var);
        if (jf1Var2 != null && !jf1Var2.equals(jf1Var)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
    }
}

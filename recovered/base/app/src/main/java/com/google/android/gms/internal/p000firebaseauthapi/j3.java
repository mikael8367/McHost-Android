package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList f16534a = new CopyOnWriteArrayList();

    public static o7 a(String str) throws GeneralSecurityException {
        for (o7 o7Var : f16534a) {
            o7Var.getClass();
            if (str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                return o7Var;
            }
        }
        throw new GeneralSecurityException(c.h("No KMS client does support: ", str));
    }
}

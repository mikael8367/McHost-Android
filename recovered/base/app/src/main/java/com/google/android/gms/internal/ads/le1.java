package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class le1 implements lb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f10115a = new com.google.android.gms.common.api.internal.f0(3);

    public static vd1 b(vc1 vc1Var) throws GeneralSecurityException {
        byte[] bArr = vd1.f13871d;
        try {
            Cipher cipher = (Cipher) f10115a.get();
            if (cipher == null) {
                throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
            }
            if (vd1.b(cipher)) {
                return new vd1(((pn1) vc1Var.O.f11737b).b(), vc1Var.P.b());
            }
            throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e10);
        }
    }
}

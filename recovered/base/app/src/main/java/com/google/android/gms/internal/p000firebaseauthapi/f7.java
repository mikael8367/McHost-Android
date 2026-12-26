package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f7 implements d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n8 f16431a;

    public f7(n8 n8Var) {
        this.f16431a = n8Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d3
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f16431a.a(bArr).iterator();
        while (it.hasNext()) {
            try {
                return ((g7) it.next()).f16458a.a(bArr, null);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}

package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fe1 implements lb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf1 f7996a;

    @Override // com.google.android.gms.internal.ads.lb1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f7996a.a(bArr).iterator();
        while (it.hasNext()) {
            try {
                return ((ee1) it.next()).f7634a.a(bArr, bArr2);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}

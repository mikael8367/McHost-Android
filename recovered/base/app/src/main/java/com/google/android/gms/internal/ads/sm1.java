package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 implements ac1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf1 f12868a;

    public sm1(vf1 vf1Var) {
        this.f12868a = vf1Var;
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator it = this.f12868a.a(bArr).iterator();
        while (it.hasNext()) {
            try {
                ((tm1) it.next()).f13281a.a(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid signature");
    }
}

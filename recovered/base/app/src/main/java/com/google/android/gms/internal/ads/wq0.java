package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.unity3d.services.UnityAdsConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wq0 {
    public static final String a(byte[] bArr, byte[] bArr2, String str, qe0 qe0Var) {
        rb1 rb1VarA;
        if (str != null) {
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 11));
                    try {
                        yo1 yo1Var = yo1.f15347a;
                        int i4 = jo1.f9456a;
                        nj1 nj1VarD = nj1.D(byteArrayInputStream, yo1.f15348b);
                        byteArrayInputStream.close();
                        rb1VarA = rb1.a(nj1VarD);
                    } catch (Throwable th2) {
                        byteArrayInputStream.close();
                        throw th2;
                    }
                } catch (IOException unused) {
                    throw new GeneralSecurityException("Parse keyset failed");
                }
            } catch (GeneralSecurityException e10) {
                z7.z.k("Failed to get keysethandle".concat(e10.toString()));
                u7.k.C.f33314h.d("CryptoUtils.getHandle", e10);
                rb1VarA = null;
            }
            if (rb1VarA != null) {
                try {
                    tt.j();
                    byte[] bArrA = ((lb1) rb1VarA.s(yv0.f15407l0, lb1.class)).a(bArr, bArr2);
                    qe0Var.f12031a.put("ds", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                    return new String(bArrA, StandardCharsets.UTF_8);
                } catch (UnsupportedOperationException | GeneralSecurityException e11) {
                    z7.z.k("Failed to decrypt ".concat(e11.toString()));
                    u7.k.C.f33314h.d("CryptoUtils.decrypt", e11);
                    qe0Var.f12031a.put("dsf", e11.toString());
                }
            }
        }
        return null;
    }
}

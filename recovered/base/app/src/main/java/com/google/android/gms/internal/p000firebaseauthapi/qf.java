package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qf implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f16757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f16758b;

    static {
        f fVarB = n.b();
        fVarB.v(tf.f16847a, a6.f16201b);
        fVarB.v(tf.f16848b, a6.f16202c);
        fVarB.v(tf.f16849c, a6.f16203d);
        f16757a = fVarB.o();
        f fVarB2 = n.b();
        fVarB2.v(sf.f16817a, b6.f16227c);
        fVarB2.v(sf.f16818b, b6.f16226b);
        fVarB2.v(sf.f16819c, b6.f16228d);
        f16758b = fVarB2.o();
    }

    public static qf a(j6 j6Var) throws GeneralSecurityException {
        c6 c6Var = j6Var.Y;
        tf tfVar = (tf) f16757a.c(c6Var.f16277a);
        ECPoint eCPoint = j6Var.Z;
        byte[] byteArray = eCPoint.getAffineX().toByteArray();
        byte[] byteArray2 = eCPoint.getAffineY().toByteArray();
        ECParameterSpec eCParameterSpecB = b8.B(tfVar);
        ECPoint eCPoint2 = new ECPoint(new BigInteger(1, byteArray), new BigInteger(1, byteArray2));
        p7.g(eCPoint2, eCParameterSpecB.getCurve());
        ECPublicKey eCPublicKey = (ECPublicKey) ((KeyFactory) uf.f16884f.f16885a.a("EC")).generatePublic(new ECPublicKeySpec(eCPoint2, eCParameterSpecB));
        d dVar = c6Var.f16282f;
        if (dVar != null) {
            dVar.b();
        }
        b(c6Var.f16278b);
        g3.r(c6Var);
        j6Var.f16539b0.b();
        qf qfVar = new qf();
        p7.g(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        return qfVar;
    }

    public static final String b(z5 z5Var) throws GeneralSecurityException {
        if (z5Var.equals(z5.f17014b)) {
            return "HmacSha1";
        }
        if (z5Var.equals(z5.f17015c)) {
            return "HmacSha224";
        }
        if (z5Var.equals(z5.f17016d)) {
            return "HmacSha256";
        }
        if (z5Var.equals(z5.f17017e)) {
            return "HmacSha384";
        }
        if (z5Var.equals(z5.f17018f)) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: ".concat(String.valueOf(z5Var)));
    }
}

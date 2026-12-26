package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wd f16687a;

    static {
        byte[] bArr = new byte[0];
        wd wdVar = s3.f16800a;
        wb wbVar = wb.UNCOMPRESSED;
        f16687a = a(wbVar, wdVar, 2, bArr);
        a(wb.COMPRESSED, wdVar, 4, bArr);
        a(wbVar, s3.f16802c, 2, bArr);
    }

    public static wd a(wb wbVar, wd wdVar, int i4, byte[] bArr) {
        yb ybVarS = zb.s();
        kc kcVarS = lc.s();
        kcVarS.f();
        ((lc) kcVarS.f16798b).zze = nc.NIST_P256.zza();
        kcVarS.f();
        ((lc) kcVarS.f16798b).zzf = tc.SHA256.zza();
        i1 i1VarF = f1.f(bArr, 0, bArr.length);
        kcVarS.f();
        lc.t((lc) kcVarS.f16798b, i1VarF);
        lc lcVar = (lc) kcVarS.d();
        ub ubVarS = vb.s();
        ubVarS.f();
        vb.t((vb) ubVarS.f16798b, wdVar);
        vb vbVar = (vb) ubVarS.d();
        bc bcVarX = cc.x();
        bcVarX.f();
        cc.v((cc) bcVarX.f16798b, lcVar);
        bcVarX.f();
        cc.t((cc) bcVarX.f16798b, vbVar);
        bcVarX.f();
        ((cc) bcVarX.f16798b).zzh = wbVar.zza();
        cc ccVar = (cc) bcVarX.d();
        ybVarS.f();
        zb.u((zb) ybVarS.f16798b, ccVar);
        zb zbVar = (zb) ybVarS.d();
        vd vdVarS = wd.s();
        p8 p8Var = y5.f16974a;
        vdVarS.i("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        vdVarS.j(i4);
        vdVarS.h(zbVar.a());
        return (wd) vdVarS.d();
    }
}

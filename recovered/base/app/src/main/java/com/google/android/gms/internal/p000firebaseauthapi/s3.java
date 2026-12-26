package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wd f16800a = a(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wd f16801b = a(32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wd f16802c;

    static {
        c(16);
        c(32);
        f16802c = b(16, 16);
        b(32, 32);
        vd vdVarS = wd.s();
        p8 p8Var = l4.f16590a;
        vdVarS.i("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        vdVarS.j(2);
        vd vdVarS2 = wd.s();
        p8 p8Var2 = z4.f17010a;
        vdVarS2.i("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        vdVarS2.j(2);
    }

    public static wd a(int i4) {
        ab abVarW = bb.w();
        abVarW.f();
        ((bb) abVarW.f16798b).zze = i4;
        bb bbVar = (bb) abVarW.d();
        vd vdVarS = wd.s();
        vdVarS.h(bbVar.a());
        p8 p8Var = f4.f16417a;
        vdVarS.i("type.googleapis.com/google.crypto.tink.AesGcmKey");
        vdVarS.j(2);
        return (wd) vdVarS.d();
    }

    public static wd b(int i4, int i10) {
        ia iaVarV = ja.v();
        la laVarU = ma.u();
        laVarU.f();
        ((ma) laVarU.f16798b).zze = 16;
        ma maVar = (ma) laVarU.d();
        iaVarV.f();
        ja.u((ja) iaVarV.f16798b, maVar);
        iaVarV.f();
        ((ja) iaVarV.f16798b).zzg = i4;
        ja jaVar = (ja) iaVarV.d();
        vc vcVarX = wc.x();
        yc ycVarW = zc.w();
        ycVarW.f();
        ((zc) ycVarW.f16798b).zze = tc.SHA256.zza();
        ycVarW.f();
        ((zc) ycVarW.f16798b).zzf = i10;
        zc zcVar = (zc) ycVarW.d();
        vcVarX.f();
        wc.v((wc) vcVarX.f16798b, zcVar);
        vcVarX.f();
        ((wc) vcVarX.f16798b).zzg = 32;
        wc wcVar = (wc) vcVarX.d();
        ca caVarS = da.s();
        caVarS.f();
        da.u((da) caVarS.f16798b, jaVar);
        caVarS.f();
        da.v((da) caVarS.f16798b, wcVar);
        da daVar = (da) caVarS.d();
        vd vdVarS = wd.s();
        vdVarS.h(daVar.a());
        p8 p8Var = x3.f16944a;
        vdVarS.i("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        vdVarS.j(2);
        return (wd) vdVarS.d();
    }

    public static void c(int i4) {
        ra raVarW = sa.w();
        raVarW.f();
        ((sa) raVarW.f16798b).zzg = i4;
        ua uaVarU = va.u();
        uaVarU.f();
        ((va) uaVarU.f16798b).zze = 16;
        va vaVar = (va) uaVarU.d();
        raVarW.f();
        sa.v((sa) raVarW.f16798b, vaVar);
        sa saVar = (sa) raVarW.d();
        vd vdVarS = wd.s();
        vdVarS.h(saVar.a());
        p8 p8Var = c4.f16273a;
        vdVarS.i("type.googleapis.com/google.crypto.tink.AesEaxKey");
        vdVarS.j(2);
    }
}

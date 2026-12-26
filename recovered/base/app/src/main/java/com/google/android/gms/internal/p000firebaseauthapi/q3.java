package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16745a = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static ie a(de deVar) {
        he heVarU = ie.u();
        int iX = deVar.x();
        heVarU.f();
        ((ie) heVarU.f16798b).zze = iX;
        for (be beVar : deVar.z()) {
            fe feVarW = ge.w();
            String strZ = beVar.y().z();
            feVarW.f();
            ge.t((ge) feVarW.f16798b, strZ);
            int iZ = beVar.z();
            feVarW.f();
            ((ge) feVarW.f16798b).zzf = hc.e(iZ);
            int iB = beVar.B();
            feVarW.f();
            ((ge) feVarW.f16798b).zzh = hc.d(iB);
            int iT = beVar.t();
            feVarW.f();
            ((ge) feVarW.f16798b).zzg = iT;
            ge geVar = (ge) feVarW.d();
            heVarU.f();
            ie.t((ie) heVarU.f16798b, geVar);
        }
        return (ie) heVarU.d();
    }
}

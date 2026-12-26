package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kz f8845b;

    public /* synthetic */ hz(kz kzVar, int i4) {
        this.f8844a = i4;
        this.f8845b = kzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f8844a;
        kz kzVar = this.f8845b;
        switch (i4) {
            case 0:
                yy yyVar = kzVar.C;
                if (yyVar != null) {
                    yyVar.e();
                }
                break;
            case 1:
                yy yyVar2 = kzVar.C;
                if (yyVar2 != null) {
                    yyVar2.k();
                }
                break;
            case 2:
                yy yyVar3 = kzVar.C;
                if (yyVar3 != null) {
                    yyVar3.h();
                }
                break;
            case 3:
                yy yyVar4 = kzVar.C;
                if (yyVar4 != null) {
                    yyVar4.f();
                }
                break;
            case 4:
                yy yyVar5 = kzVar.C;
                if (yyVar5 != null) {
                    yyVar5.g();
                }
                break;
            case 5:
                yy yyVar6 = kzVar.C;
                if (yyVar6 != null) {
                    xy xyVar = yyVar6.f15437e;
                    xyVar.f14664c = false;
                    z7.a0 a0Var = z7.d0.f36977l;
                    a0Var.removeCallbacks(xyVar);
                    a0Var.postDelayed(xyVar, 250L);
                    a0Var.post(new wy(yyVar6, 0));
                }
                break;
            case 6:
                yy yyVar7 = kzVar.C;
                if (yyVar7 != null) {
                    yyVar7.i();
                }
                break;
            default:
                gz gzVar = kzVar.f14007b;
                boolean z2 = gzVar.f8459e;
                float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                float f11 = z2 ? 0.0f : gzVar.f8460f;
                if (gzVar.f8457c) {
                    f10 = f11;
                }
                k00 k00Var = kzVar.E;
                if (k00Var == null) {
                    int i10 = z7.z.f37050b;
                    a8.m.f("Trying to set volume before player is initialized.");
                } else {
                    try {
                        dw1 dw1Var = k00Var.C;
                        if (dw1Var != null) {
                            dw1Var.f7445c.b();
                            dw1Var.f7444b.A1(f10);
                        }
                    } catch (IOException e10) {
                        int i11 = z7.z.f37050b;
                        a8.m.g("", e10);
                        return;
                    }
                }
                break;
        }
    }
}

package com.google.android.gms.internal.ads;

import java.io.File;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e31 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f31 f7535b;

    public /* synthetic */ e31(f31 f31Var, int i4) {
        this.f7534a = i4;
        this.f7535b = f31Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f7534a) {
            case 0:
                l21 l21Var = this.f7535b.f7849a;
                h01 h01VarB = l21Var.b(1);
                if (h01VarB == null) {
                    l21Var.f10020e.b(15315);
                    return null;
                }
                String strZ = h01VarB.z().z();
                File fileK = bp1.k(l21Var.c(), strZ, "pcam.jar");
                fileK.getClass();
                if (!fileK.exists()) {
                    fileK = bp1.k(l21Var.c(), strZ, "pcam");
                    fileK.getClass();
                }
                File fileK2 = bp1.k(l21Var.c(), strZ, "pcopt");
                fileK2.getClass();
                File fileK3 = bp1.k(l21Var.c(), strZ, "pcbc");
                fileK3.getClass();
                return new ex0(h01VarB.z(), fileK, fileK3, fileK2);
            default:
                h01 h01VarB2 = this.f7535b.f7849a.b(1);
                return h01VarB2 == null ? h01.G() : h01VarB2;
        }
    }
}

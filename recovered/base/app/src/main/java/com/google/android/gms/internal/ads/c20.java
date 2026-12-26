package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c20 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a20 f6763b;

    public /* synthetic */ c20(a20 a20Var, int i4) {
        this.f6762a = i4;
        this.f6763b = a20Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f6762a) {
            case 0:
                a20 a20Var = this.f6763b;
                return new z10(a20Var.f6100b, a20Var.f6099a);
            case 1:
                Context context = this.f6763b.f6100b;
                nn1.c(context);
                return context;
            case 2:
                WeakReference weakReference = this.f6763b.f6102d;
                nn1.c(weakReference);
                return weakReference;
            case 3:
                return new pv0(this.f6763b.f6100b);
            case 4:
                a20 a20Var2 = this.f6763b;
                return new u7.e(a20Var2.f6100b, a20Var2.f6099a);
            case 5:
                z7.d0 d0Var = u7.k.C.f33309c;
                a20 a20Var3 = this.f6763b;
                String strE = d0Var.E(a20Var3.f6100b, a20Var3.f6099a.f274a);
                nn1.c(strE);
                return strE;
            default:
                return Long.valueOf(this.f6763b.f6101c);
        }
    }
}

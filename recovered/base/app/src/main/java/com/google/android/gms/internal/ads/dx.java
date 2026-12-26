package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dx implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f7447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ot1 f7448c;

    public /* synthetic */ dx(ot1 ot1Var, ot1 ot1Var2, int i4) {
        this.f7446a = i4;
        this.f7447b = ot1Var;
        this.f7448c = ot1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7446a) {
            case 0:
                return new cx((Context) this.f7447b.f11405a, (z7.b0) this.f7448c.f11405a);
            case 1:
                ExecutorService executorService = (ExecutorService) this.f7447b.f11405a;
                bz0 bz0Var = (bz0) this.f7448c.f11405a;
                String str = Build.VERSION.RELEASE;
                String str2 = Build.MODEL;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 30 + String.valueOf(str2).length() + 1);
                a4.a.u(sb2, "Mozilla/5.0 (Linux; Android ", str, "; ", str2);
                sb2.append(")");
                return new nz0(executorService, sb2.toString(), bz0Var.d0());
            case 2:
                return new u31((Context) this.f7447b.f11405a, (ExecutorService) this.f7448c.f11405a);
            default:
                return new x31((Context) this.f7447b.f11405a, (ExecutorService) this.f7448c.f11405a);
        }
    }
}

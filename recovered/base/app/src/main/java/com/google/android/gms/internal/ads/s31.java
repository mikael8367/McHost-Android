package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s31 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t31 f12604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ za1 f12605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f12607e;

    public /* synthetic */ s31(t31 t31Var, za1 za1Var, int i4, long j, int i10) {
        this.f12603a = i10;
        this.f12604b = t31Var;
        this.f12605c = za1Var;
        this.f12606d = i4;
        this.f12607e = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.f12603a) {
            case 0:
                t31 t31Var = this.f12604b;
                t31Var.f13089c.execute(new s31(t31Var, this.f12605c, this.f12606d, this.f12607e, 1));
                break;
            default:
                t31 t31Var2 = this.f12604b;
                za1 za1Var = this.f12605c;
                try {
                    Context context = t31Var2.f13087a;
                    ne neVarC = r41.c(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                    if (!neVarC.Z() || neVarC.y0() != 32768) {
                        za1Var.d(neVarC);
                    }
                    break;
                } catch (Throwable unused) {
                }
                int i4 = this.f12606d;
                if (i4 >= 3) {
                    za1Var.d(null);
                } else {
                    if (i4 == 1) {
                        j = 100;
                    } else {
                        long j10 = this.f12607e;
                        j = j10 + j10;
                    }
                    long j11 = j;
                    s31 s31Var = new s31(t31Var2, za1Var, i4 + 1, j11, 0);
                    if (j11 <= 0) {
                        s31Var.run();
                    } else {
                        t31Var2.f13092f.a(s31Var, j11);
                    }
                }
                break;
        }
    }
}

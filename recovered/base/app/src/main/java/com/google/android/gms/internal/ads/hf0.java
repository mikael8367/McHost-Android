package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.DisplayMetrics;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hf0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f8629b;

    public /* synthetic */ hf0(ot1 ot1Var, int i4) {
        this.f8628a = i4;
        this.f8629b = ot1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f8628a) {
            case 0:
                return new wy0((hq) this.f8629b.f11405a, 24);
            case 1:
                return new tk0((y20) this.f8629b.f11405a, 1);
            case 2:
                return new am0((jp0) this.f8629b.f11405a, 3);
            case 3:
                return new fo0((tp0) this.f8629b.f11405a);
            case 4:
                File dir = ((Context) this.f8629b.f11405a).getDir("yqzdkcache", 0);
                nn1.c(dir);
                return dir;
            case 5:
                ExecutorService executorService = (ExecutorService) this.f8629b.f11405a;
                if (executorService instanceof ra1) {
                    return (ra1) executorService;
                }
                return executorService instanceof ScheduledExecutorService ? new wa1((ScheduledExecutorService) executorService) : new jy(executorService);
            case 6:
                return new wz0((ExecutorService) this.f8629b.f11405a);
            default:
                DisplayMetrics displayMetrics = ((Context) this.f8629b.f11405a).getResources().getDisplayMetrics();
                nn1.c(displayMetrics);
                return displayMetrics;
        }
    }
}

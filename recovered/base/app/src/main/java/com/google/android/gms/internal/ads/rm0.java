package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12451c;

    public /* synthetic */ rm0(int i4, Object obj, Object obj2) {
        this.f12449a = i4;
        this.f12450b = obj;
        this.f12451c = obj2;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f12449a) {
            case 0:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14893a4)).booleanValue()) {
                    return r41.f(new mm0(1, null));
                }
                ey eyVar = (ey) this.f12451c;
                return r41.V(eyVar.h(), k6.f9707n, (Executor) this.f12450b);
            case 1:
                return ((jy) ((ra1) this.f12450b)).I(new sf(this, 12));
            case 2:
                z7.z.k("HsdpMigrationSignal.produce");
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.He)).booleanValue()) {
                    return r41.f(new pn0(null, 1));
                }
                boolean z2 = false;
                try {
                    if (((Intent) this.f12451c).resolveActivity(((Context) this.f12450b).getPackageManager()) != null) {
                        z7.z.k("HSDP intent is supported");
                        z2 = true;
                    }
                } catch (Exception e10) {
                    u7.k.C.f33314h.d("HsdpMigrationSignal.isHsdpMigrationSupported", e10);
                }
                return r41.f(new pn0(Boolean.valueOf(z2), 1));
            case 3:
                return ((jy) ((ra1) this.f12450b)).I(new sf(this, 20));
            case 4:
                return ((jy) ((ra1) this.f12450b)).I(new sf(this, 22));
            case 5:
                na1 na1VarF = r41.f((String) this.f12451c);
                k6 k6Var = k6.f9709p;
                Executor executor = (Executor) this.f12450b;
                return r41.Q(r41.V(na1VarF, k6Var, executor), Throwable.class, new mq(this, 10), executor);
            default:
                return ((jy) ((ra1) this.f12450b)).I(new to0(this, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f12449a) {
            case 0:
                return 10;
            case 1:
                return 54;
            case 2:
                return 60;
            case 3:
                return 23;
            case 4:
                return 62;
            case 5:
                return 41;
            default:
                return 48;
        }
    }

    public rm0(a8.a aVar, ra1 ra1Var) {
        this.f12449a = 1;
        this.f12451c = aVar;
        this.f12450b = ra1Var;
    }
}

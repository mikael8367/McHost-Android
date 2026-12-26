package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qv f14202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f14203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14204d;

    public /* synthetic */ wg0(Object obj, qv qvVar, int i4, int i10) {
        this.f14201a = i10;
        this.f14204d = obj;
        this.f14202b = qvVar;
        this.f14203c = i4;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final /* synthetic */ ListenableFuture zza(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        switch (this.f14201a) {
            case 0:
                hx hxVar = (hx) this.f14204d;
                qv qvVar = this.f14202b;
                if (qvVar != null && (bundle = qvVar.I) != null) {
                    bundle.putBoolean("ls", true);
                }
                return r41.T(((wh0) ((jt1) hxVar.f8824e).zzb()).i4(qvVar, this.f14203c), new xg0(qvVar, 0), (ra1) hxVar.f8822c);
            default:
                n8 n8Var = (n8) this.f14204d;
                qv qvVar2 = this.f14202b;
                if (qvVar2 != null && (bundle2 = qvVar2.I) != null) {
                    bundle2.putBoolean("ls", true);
                }
                return r41.T(((wh0) ((jt1) n8Var.f10805f).zzb()).l4(qvVar2, this.f14203c), new xg0(qvVar2, 1), (ra1) n8Var.f10802c);
        }
    }
}

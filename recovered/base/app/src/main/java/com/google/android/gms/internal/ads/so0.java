package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class so0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f12871a;

    public so0(Context context) {
        this.f12871a = y7.f(context, a8.a.e());
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        return ((Boolean) v7.r.f34166e.f34169c.a(yl.Od)).booleanValue() ? r41.f(ro0.f12471a) : r41.f(new tn0(this, 2));
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 46;
    }
}

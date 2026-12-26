package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bl extends bi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f18269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ia.y f18270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(bnVar, taskCompletionSource);
        this.f18269c = bnVar;
        this.f18270d = new ia.y("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bi, ia.q
    public final void e(Bundle bundle) {
        super.e(bundle);
        this.f18270d.b("onWarmUpExpressIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.e eVarA = this.f18269c.f18277f.a(bundle);
        if (eVarA != null) {
            this.f18263a.trySetException(eVarA);
        } else {
            this.f18263a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}

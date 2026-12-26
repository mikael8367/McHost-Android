package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bk extends bi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f18266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ia.y f18267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18268e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bn bnVar, TaskCompletionSource taskCompletionSource, long j) {
        super(bnVar, taskCompletionSource);
        this.f18266c = bnVar;
        this.f18267d = new ia.y("OnRequestIntegrityTokenCallback");
        this.f18268e = j;
    }

    @Override // com.google.android.play.core.integrity.bi, ia.q
    public final void c(Bundle bundle) {
        super.c(bundle);
        this.f18267d.b("onRequestExpressIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.e eVarA = this.f18266c.f18277f.a(bundle);
        if (eVarA != null) {
            this.f18263a.trySetException(eVarA);
            return;
        }
        bj bjVar = new bj(this, this.f18266c.f18274c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f18263a;
        b bVar = new b();
        bVar.b(bundle.getString("token"));
        bVar.a(bjVar);
        taskCompletionSource.trySetResult(bVar.c());
    }
}

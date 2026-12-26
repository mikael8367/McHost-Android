package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ai extends ia.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aj f18206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.y f18207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f18208c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(aj ajVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f18206a = ajVar;
        this.f18207b = new ia.y("OnRequestIntegrityTokenCallback");
        this.f18208c = taskCompletionSource;
    }

    @Override // ia.v
    public final void b(Bundle bundle) {
        this.f18206a.f18209a.d(this.f18208c);
        this.f18207b.b("onRequestIntegrityToken", new Object[0]);
        com.google.android.gms.common.api.e eVarA = this.f18206a.f18213e.a(bundle);
        if (eVarA != null) {
            this.f18208c.trySetException(eVarA);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f18208c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        ah ahVar = new ah(this, this.f18206a.f18211c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f18208c;
        a aVar = new a();
        aVar.b(string);
        aVar.a(ahVar);
        taskCompletionSource.trySetResult(aVar.c());
    }
}

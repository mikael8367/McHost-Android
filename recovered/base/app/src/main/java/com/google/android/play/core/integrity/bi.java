package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
class bi extends ia.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f18263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bn f18264b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f18264b = bnVar;
        this.f18263a = taskCompletionSource;
    }

    @Override // ia.q
    public final void b(Bundle bundle) {
        this.f18264b.f18272a.d(this.f18263a);
    }

    @Override // ia.q
    public void c(Bundle bundle) {
        this.f18264b.f18272a.d(this.f18263a);
    }

    @Override // ia.q
    public final void d(Bundle bundle) {
        this.f18264b.f18272a.d(this.f18263a);
    }

    @Override // ia.q
    public void e(Bundle bundle) {
        this.f18264b.f18272a.d(this.f18263a);
    }
}

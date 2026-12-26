package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
abstract class bm extends ia.z {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ bn f18271f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f18271f = bnVar;
    }

    @Override // ia.z
    public final void a(Exception exc) {
        if (!(exc instanceof ia.d)) {
            super.a(exc);
        } else if (bn.k(this.f18271f)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}

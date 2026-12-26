package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bn f18288a;

    public bt(bn bnVar) {
        this.f18288a = bnVar;
    }

    public final /* synthetic */ Task a(long j, long j10, int i4, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest) {
        return this.f18288a.d(standardIntegrityTokenRequest.a(), j, j10, 0);
    }
}

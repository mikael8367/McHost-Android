package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends BasePendingResult {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Status f6062p;

    public p(Status status) {
        super(null);
        this.f6062p = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final n p(Status status) {
        return this.f6062p;
    }
}

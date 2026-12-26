package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k7 extends r7 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v7 f17382e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(v7 v7Var) {
        super(v7Var, true);
        Objects.requireNonNull(v7Var);
        this.f17382e = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        v7 v7Var = this.f17382e;
        if (v7Var.f17719g >= 170) {
            t6 t6Var = v7Var.f17718f;
            w8.z.h(t6Var);
            t6Var.resetAnalyticsDataWithElapsedTime(this.f17601a, this.f17602b);
        } else {
            t6 t6Var2 = v7Var.f17718f;
            w8.z.h(t6Var2);
            t6Var2.resetAnalyticsData(this.f17601a);
        }
    }
}

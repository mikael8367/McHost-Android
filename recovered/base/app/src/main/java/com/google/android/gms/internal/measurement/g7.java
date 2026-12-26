package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g7 extends r7 {
    public final /* synthetic */ String C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ v7 E;
    public final /* synthetic */ Object F;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17248e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17249f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(v7 v7Var, String str, String str2, Bundle bundle, boolean z2) {
        super(v7Var, true);
        this.f17249f = str;
        this.C = str2;
        this.F = bundle;
        this.D = z2;
        this.E = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17248e) {
            case 0:
                t6 t6Var = this.E.f17718f;
                w8.z.h(t6Var);
                t6Var.setUserProperty(this.f17249f, this.C, new e9.b(this.F), this.D, this.f17601a);
                break;
            case 1:
                t6 t6Var2 = this.E.f17718f;
                w8.z.h(t6Var2);
                t6Var2.getUserProperties(this.f17249f, this.C, this.D, (q6) this.F);
                break;
            default:
                long j = this.f17601a;
                long j10 = this.f17602b;
                t6 t6Var3 = this.E.f17718f;
                w8.z.h(t6Var3);
                t6Var3.logEventWithElapsedTime(this.f17249f, this.C, (Bundle) this.F, this.D, true, j, j10);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public void b() {
        switch (this.f17248e) {
            case 1:
                ((q6) this.F).N2(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(v7 v7Var, String str, String str2, Object obj, boolean z2) {
        super(v7Var, true);
        this.f17249f = str;
        this.C = str2;
        this.F = obj;
        this.D = z2;
        Objects.requireNonNull(v7Var);
        this.E = v7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(v7 v7Var, String str, String str2, boolean z2, q6 q6Var) {
        super(v7Var, true);
        this.f17249f = str;
        this.C = str2;
        this.D = z2;
        this.F = q6Var;
        Objects.requireNonNull(v7Var);
        this.E = v7Var;
    }
}

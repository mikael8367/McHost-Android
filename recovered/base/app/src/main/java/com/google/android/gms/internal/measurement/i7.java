package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i7 extends r7 {
    public final /* synthetic */ String C;
    public final /* synthetic */ v7 D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17319e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(v7 v7Var, f7 f7Var, String str, String str2) {
        super(v7Var, true);
        this.E = f7Var;
        this.f17320f = str;
        this.C = str2;
        Objects.requireNonNull(v7Var);
        this.D = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17319e) {
            case 0:
                t6 t6Var = this.D.f17718f;
                w8.z.h(t6Var);
                t6Var.clearConditionalUserProperty(this.f17320f, this.C, (Bundle) this.E);
                break;
            case 1:
                t6 t6Var2 = this.D.f17718f;
                w8.z.h(t6Var2);
                t6Var2.getConditionalUserProperties(this.f17320f, this.C, (q6) this.E);
                break;
            default:
                t6 t6Var3 = this.D.f17718f;
                w8.z.h(t6Var3);
                t6Var3.setCurrentScreenByScionActivityInfo((f7) this.E, this.f17320f, this.C, this.f17601a);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public void b() {
        switch (this.f17319e) {
            case 1:
                ((q6) this.E).N2(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(v7 v7Var, String str, String str2, Bundle bundle) {
        super(v7Var, true);
        this.f17320f = str;
        this.C = str2;
        this.E = bundle;
        Objects.requireNonNull(v7Var);
        this.D = v7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(v7 v7Var, String str, String str2, q6 q6Var) {
        super(v7Var, true);
        this.f17320f = str;
        this.C = str2;
        this.E = q6Var;
        Objects.requireNonNull(v7Var);
        this.D = v7Var;
    }
}

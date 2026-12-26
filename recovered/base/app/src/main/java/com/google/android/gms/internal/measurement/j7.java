package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j7 extends r7 {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v7 f17361f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(v7 v7Var, Object obj, int i4) {
        super(v7Var, true);
        this.f17360e = i4;
        this.C = obj;
        this.f17361f = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17360e) {
            case 0:
                t6 t6Var = this.f17361f.f17718f;
                w8.z.h(t6Var);
                t6Var.setMeasurementEnabled(((Boolean) this.C).booleanValue(), this.f17601a);
                break;
            case 1:
                t6 t6Var2 = this.f17361f.f17718f;
                w8.z.h(t6Var2);
                t6Var2.retrieveAndUploadBatches(new n7(this, (x9.f2) this.C));
                break;
            case 2:
                t6 t6Var3 = this.f17361f.f17718f;
                w8.z.h(t6Var3);
                t6Var3.logHealthData(5, "Error with data collection. Data lost.", new e9.b((Exception) this.C), new e9.b(null), new e9.b(null));
                break;
            default:
                t6 t6Var4 = this.f17361f.f17718f;
                w8.z.h(t6Var4);
                t6Var4.registerOnMeasurementEventListener((s7) this.C);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(v7 v7Var, Boolean bool) {
        super(v7Var, true);
        this.f17360e = 0;
        this.C = bool;
        Objects.requireNonNull(v7Var);
        this.f17361f = v7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(v7 v7Var, Exception exc) {
        super(v7Var, false);
        this.f17360e = 2;
        this.C = exc;
        this.f17361f = v7Var;
    }
}

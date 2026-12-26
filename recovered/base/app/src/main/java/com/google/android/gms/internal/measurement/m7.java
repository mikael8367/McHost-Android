package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m7 extends r7 {
    public final /* synthetic */ v7 C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17460f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(v7 v7Var, String str, int i4) {
        super(v7Var, true);
        this.f17459e = i4;
        switch (i4) {
            case 1:
                this.f17460f = str;
                Objects.requireNonNull(v7Var);
                this.C = v7Var;
                super(v7Var, true);
                break;
            default:
                this.f17460f = str;
                Objects.requireNonNull(v7Var);
                this.C = v7Var;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17459e) {
            case 0:
                t6 t6Var = this.C.f17718f;
                w8.z.h(t6Var);
                t6Var.beginAdUnitExposure(this.f17460f, this.f17602b);
                break;
            default:
                t6 t6Var2 = this.C.f17718f;
                w8.z.h(t6Var2);
                t6Var2.endAdUnitExposure(this.f17460f, this.f17602b);
                break;
        }
    }
}

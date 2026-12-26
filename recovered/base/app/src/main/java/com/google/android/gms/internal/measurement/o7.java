package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o7 extends r7 {
    public final /* synthetic */ v7 C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q6 f17511f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o7(v7 v7Var, q6 q6Var, int i4, boolean z2) {
        super(v7Var, true);
        this.f17510e = i4;
        this.f17511f = q6Var;
        this.C = v7Var;
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17510e) {
            case 0:
                t6 t6Var = this.C.f17718f;
                w8.z.h(t6Var);
                t6Var.getGmpAppId(this.f17511f);
                break;
            case 1:
                t6 t6Var2 = this.C.f17718f;
                w8.z.h(t6Var2);
                t6Var2.getCachedAppInstanceId(this.f17511f);
                break;
            case 2:
                t6 t6Var3 = this.C.f17718f;
                w8.z.h(t6Var3);
                t6Var3.generateEventId(this.f17511f);
                break;
            case 3:
                t6 t6Var4 = this.C.f17718f;
                w8.z.h(t6Var4);
                t6Var4.getCurrentScreenName(this.f17511f);
                break;
            default:
                t6 t6Var5 = this.C.f17718f;
                w8.z.h(t6Var5);
                t6Var5.getCurrentScreenClass(this.f17511f);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void b() {
        switch (this.f17510e) {
            case 0:
                this.f17511f.N2(null);
                break;
            case 1:
                this.f17511f.N2(null);
                break;
            case 2:
                this.f17511f.N2(null);
                break;
            case 3:
                this.f17511f.N2(null);
                break;
            default:
                this.f17511f.N2(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(v7 v7Var, q6 q6Var, int i4) {
        super(v7Var, true);
        this.f17510e = i4;
        switch (i4) {
            case 1:
                this.f17511f = q6Var;
                Objects.requireNonNull(v7Var);
                this.C = v7Var;
                super(v7Var, true);
                break;
            case 2:
                this.f17511f = q6Var;
                Objects.requireNonNull(v7Var);
                this.C = v7Var;
                super(v7Var, true);
                break;
            default:
                this.f17511f = q6Var;
                Objects.requireNonNull(v7Var);
                this.C = v7Var;
                break;
        }
    }
}

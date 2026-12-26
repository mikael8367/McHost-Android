package com.google.android.gms.internal.measurement;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t7 extends r7 {
    public final /* synthetic */ u7 C;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f17656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f17657f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(u7 u7Var, Activity activity, int i4) {
        super(u7Var.f17684a, true);
        this.f17656e = i4;
        switch (i4) {
            case 1:
                this.f17657f = activity;
                this.C = u7Var;
                super(u7Var.f17684a, true);
                break;
            case 2:
                this.f17657f = activity;
                this.C = u7Var;
                super(u7Var.f17684a, true);
                break;
            case 3:
                this.f17657f = activity;
                this.C = u7Var;
                super(u7Var.f17684a, true);
                break;
            case 4:
                this.f17657f = activity;
                this.C = u7Var;
                super(u7Var.f17684a, true);
                break;
            default:
                this.f17657f = activity;
                this.C = u7Var;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r7
    public final void a() {
        switch (this.f17656e) {
            case 0:
                t6 t6Var = this.C.f17684a.f17718f;
                w8.z.h(t6Var);
                t6Var.onActivityStartedByScionActivityInfo(f7.e(this.f17657f), this.f17602b);
                break;
            case 1:
                t6 t6Var2 = this.C.f17684a.f17718f;
                w8.z.h(t6Var2);
                t6Var2.onActivityResumedByScionActivityInfo(f7.e(this.f17657f), this.f17602b);
                break;
            case 2:
                t6 t6Var3 = this.C.f17684a.f17718f;
                w8.z.h(t6Var3);
                t6Var3.onActivityPausedByScionActivityInfo(f7.e(this.f17657f), this.f17602b);
                break;
            case 3:
                t6 t6Var4 = this.C.f17684a.f17718f;
                w8.z.h(t6Var4);
                t6Var4.onActivityStoppedByScionActivityInfo(f7.e(this.f17657f), this.f17602b);
                break;
            default:
                t6 t6Var5 = this.C.f17684a.f17718f;
                w8.z.h(t6Var5);
                t6Var5.onActivityDestroyedByScionActivityInfo(f7.e(this.f17657f), this.f17602b);
                break;
        }
    }
}

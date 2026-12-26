package ua;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.g7;
import com.google.android.gms.internal.measurement.h7;
import com.google.android.gms.internal.measurement.i7;
import com.google.android.gms.internal.measurement.m7;
import com.google.android.gms.internal.measurement.o7;
import com.google.android.gms.internal.measurement.q6;
import com.google.android.gms.internal.measurement.v7;
import java.util.List;
import java.util.Map;
import x9.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v7 f33387a;

    public c(v7 v7Var) {
        this.f33387a = v7Var;
    }

    @Override // x9.l2
    public final void A(String str) {
        v7 v7Var = this.f33387a;
        v7Var.c(new m7(v7Var, str, 1));
    }

    @Override // x9.l2
    public final int O(String str) {
        return this.f33387a.b(str);
    }

    @Override // x9.l2
    public final void a(Bundle bundle) {
        v7 v7Var = this.f33387a;
        v7Var.c(new h7(v7Var, bundle, 0));
    }

    @Override // x9.l2
    public final void b(String str, Bundle bundle, String str2) {
        v7 v7Var = this.f33387a;
        v7Var.c(new i7(v7Var, str, str2, bundle));
    }

    @Override // x9.l2
    public final void c(String str) {
        v7 v7Var = this.f33387a;
        v7Var.c(new m7(v7Var, str, 0));
    }

    @Override // x9.l2
    public final List d(String str, String str2) {
        return this.f33387a.f(str, str2);
    }

    @Override // x9.l2
    public final void e(String str, Bundle bundle, String str2) {
        v7 v7Var = this.f33387a;
        v7Var.c(new g7(v7Var, str, str2, bundle, true));
    }

    @Override // x9.l2
    public final Map f(String str, String str2, boolean z2) {
        return this.f33387a.a(str, str2, z2);
    }

    @Override // x9.l2
    public final String zzh() {
        q6 q6Var = new q6();
        v7 v7Var = this.f33387a;
        v7Var.c(new o7(v7Var, q6Var, 3, false));
        return (String) q6.Z(q6Var.M(500L), String.class);
    }

    @Override // x9.l2
    public final String zzi() {
        q6 q6Var = new q6();
        v7 v7Var = this.f33387a;
        v7Var.c(new o7(v7Var, q6Var, 4, false));
        return (String) q6.Z(q6Var.M(500L), String.class);
    }

    @Override // x9.l2
    public final String zzj() {
        q6 q6Var = new q6();
        v7 v7Var = this.f33387a;
        v7Var.c(new o7(v7Var, q6Var, 1));
        return (String) q6.Z(q6Var.M(50L), String.class);
    }

    @Override // x9.l2
    public final String zzk() {
        q6 q6Var = new q6();
        v7 v7Var = this.f33387a;
        v7Var.c(new o7(v7Var, q6Var, 0));
        return (String) q6.Z(q6Var.M(500L), String.class);
    }

    @Override // x9.l2
    public final long zzl() {
        return this.f33387a.g();
    }
}

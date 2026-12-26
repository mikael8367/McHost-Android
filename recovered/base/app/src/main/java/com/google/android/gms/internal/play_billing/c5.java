package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c5 extends z4 {
    public final /* synthetic */ d5 D;

    public c5(d5 d5Var) {
        this.D = d5Var;
    }

    @Override // com.google.android.gms.internal.play_billing.z4
    public final String b() {
        a5 a5Var = (a5) this.D.f17973a.get();
        return a5Var == null ? "Completer object has been garbage collected, future will fail soon" : s.f0.o("tag=[", String.valueOf(a5Var.f17885a), "]");
    }
}

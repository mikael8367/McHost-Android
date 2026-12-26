package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i3 extends v2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c3 f8893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h3 f8894c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(h3 h3Var, c3 c3Var, c3 c3Var2) {
        super(c3Var);
        this.f8893b = c3Var2;
        this.f8894c = h3Var;
    }

    @Override // com.google.android.gms.internal.ads.v2, com.google.android.gms.internal.ads.c3
    public final b3 a(long j) {
        b3 b3VarA = this.f8893b.a(j);
        d3 d3Var = b3VarA.f6418a;
        long j10 = d3Var.f7119a;
        long j11 = d3Var.f7120b;
        long j12 = this.f8894c.f8519a;
        d3 d3Var2 = new d3(j10, j11 + j12);
        d3 d3Var3 = b3VarA.f6419b;
        return new b3(d3Var2, new d3(d3Var3.f7119a, d3Var3.f7120b + j12));
    }
}

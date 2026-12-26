package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mg0 extends b8.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ og0 f10603e;

    public mg0(og0 og0Var, String str) {
        this.f10602d = str;
        Objects.requireNonNull(og0Var);
        this.f10603e = og0Var;
    }

    @Override // p7.u
    public final void a(p7.k kVar) {
        this.f10603e.j4(og0.m4(kVar));
    }

    @Override // p7.u
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        String str = this.f10602d;
        this.f10603e.i4((sw) obj, str);
    }
}

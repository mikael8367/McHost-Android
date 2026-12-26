package com.google.android.gms.internal.p000firebaseauthapi;

import bb.m;
import java.util.Objects;
import java.util.Set;
import v7.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c6 extends q6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Set f16276g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a6 f16277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z5 f16278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b6 f16279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e3 f16280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l3 f16281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f16282f;

    static {
        m5 m5Var = new m5(13);
        int i4 = m.f2260b;
        try {
            f16276g = (Set) m5Var.d();
        } catch (Exception e10) {
            throw new m(9, e10);
        }
    }

    public c6(a6 a6Var, z5 z5Var, b6 b6Var, l3 l3Var, e3 e3Var, d dVar) {
        this.f16277a = a6Var;
        this.f16278b = z5Var;
        this.f16279c = b6Var;
        this.f16281e = l3Var;
        this.f16280d = e3Var;
        this.f16282f = dVar;
    }

    public static n b() {
        n nVar = new n();
        nVar.f34143a = null;
        nVar.f34144b = null;
        nVar.f34145c = null;
        nVar.f34146d = null;
        nVar.f34147e = e3.f16374u0;
        nVar.f34148f = null;
        return nVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16280d != e3.f16374u0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        return Objects.equals(c6Var.f16277a, this.f16277a) && Objects.equals(c6Var.f16278b, this.f16278b) && Objects.equals(c6Var.f16279c, this.f16279c) && Objects.equals(c6Var.f16281e, this.f16281e) && Objects.equals(c6Var.f16280d, this.f16280d) && Objects.equals(c6Var.f16282f, this.f16282f);
    }

    public final int hashCode() {
        return Objects.hash(c6.class, this.f16277a, this.f16278b, this.f16279c, this.f16281e, this.f16280d, this.f16282f);
    }

    public final String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.f16277a, this.f16278b, this.f16279c, this.f16281e, this.f16280d, this.f16282f);
    }
}

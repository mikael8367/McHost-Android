package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jg0 extends p7.u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ og0 f9396f;

    public jg0(og0 og0Var, String str, int i4) {
        this.f9394d = i4;
        switch (i4) {
            case 1:
                this.f9395e = str;
                Objects.requireNonNull(og0Var);
                this.f9396f = og0Var;
                break;
            default:
                this.f9395e = str;
                Objects.requireNonNull(og0Var);
                this.f9396f = og0Var;
                break;
        }
    }

    @Override // p7.u
    public final void a(p7.k kVar) {
        switch (this.f9394d) {
            case 0:
                this.f9396f.j4(og0.m4(kVar));
                break;
            default:
                this.f9396f.j4(og0.m4(kVar));
                break;
        }
    }

    @Override // p7.u
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        switch (this.f9394d) {
            case 0:
                String str = this.f9395e;
                this.f9396f.i4((wi) obj, str);
                break;
            default:
                String str2 = this.f9395e;
                this.f9396f.i4((yw) obj, str2);
                break;
        }
    }
}

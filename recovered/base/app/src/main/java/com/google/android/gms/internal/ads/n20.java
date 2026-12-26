package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n20 implements f20 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j00 f10744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j00 f10745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j00 f10746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j00 f10747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f10748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f10749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10750h;

    public n20() {
        ByteBuffer byteBuffer = f20.f7832a;
        this.f10748f = byteBuffer;
        this.f10749g = byteBuffer;
        j00 j00Var = j00.f9233e;
        this.f10746d = j00Var;
        this.f10747e = j00Var;
        this.f10744b = j00Var;
        this.f10745c = j00Var;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final j00 c(j00 j00Var) {
        this.f10746d = j00Var;
        this.f10747e = f(j00Var);
        return zzc() ? this.f10747e : j00.f9233e;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void d(i10 i10Var) {
        this.f10749g = f20.f7832a;
        this.f10750h = false;
        this.f10744b = this.f10746d;
        this.f10745c = this.f10747e;
        h();
    }

    public final ByteBuffer e(int i4) {
        if (this.f10748f.capacity() < i4) {
            this.f10748f = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        } else {
            this.f10748f.clear();
        }
        ByteBuffer byteBuffer = this.f10748f;
        this.f10749g = byteBuffer;
        return byteBuffer;
    }

    public abstract j00 f(j00 j00Var);

    @Override // com.google.android.gms.internal.ads.f20
    public boolean zzc() {
        return this.f10747e != j00.f9233e;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void zze() {
        this.f10750h = true;
        g();
    }

    @Override // com.google.android.gms.internal.ads.f20
    public ByteBuffer zzf() {
        ByteBuffer byteBuffer = this.f10749g;
        this.f10749g = f20.f7832a;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public boolean zzg() {
        return this.f10750h && this.f10749g == f20.f7832a;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void zzj() {
        ByteBuffer byteBuffer = f20.f7832a;
        this.f10749g = byteBuffer;
        this.f10750h = false;
        this.f10748f = byteBuffer;
        j00 j00Var = j00.f9233e;
        this.f10746d = j00Var;
        this.f10747e = j00Var;
        this.f10744b = j00Var;
        this.f10745c = j00Var;
        i();
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }
}

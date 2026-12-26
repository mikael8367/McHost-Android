package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class of0 extends uh implements pq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f11304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ms0 f11305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ my f11306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf0 f11307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of0(long j, my myVar, sf0 sf0Var, ms0 ms0Var, Object obj, String str) {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        this.f11302a = obj;
        this.f11303b = str;
        this.f11304c = j;
        this.f11305d = ms0Var;
        this.f11306e = myVar;
        Objects.requireNonNull(sf0Var);
        this.f11307f = sf0Var;
    }

    @Override // com.google.android.gms.internal.ads.pq
    public final void R2(String str) {
        synchronized (this.f11302a) {
            sf0 sf0Var = this.f11307f;
            String str2 = this.f11303b;
            u7.k.C.f33316k.getClass();
            sf0Var.d(str2, (int) (SystemClock.elapsedRealtime() - this.f11304c), str, false);
            sf0Var.f12827l.c(str2, "error");
            sf0Var.f12830o.zzc(str2, "error");
            rs0 rs0Var = sf0Var.f12831p;
            ms0 ms0Var = this.f11305d;
            ms0Var.m(str);
            ms0Var.a(false);
            rs0Var.b(ms0Var.zzm());
            this.f11306e.b(Boolean.FALSE);
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 2) {
            zze();
        } else {
            if (i4 != 3) {
                return false;
            }
            String string = parcel.readString();
            vh.f(parcel);
            R2(string);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.pq
    public final void zze() {
        synchronized (this.f11302a) {
            sf0 sf0Var = this.f11307f;
            String str = this.f11303b;
            u7.k.C.f33316k.getClass();
            sf0Var.d(str, (int) (SystemClock.elapsedRealtime() - this.f11304c), "", true);
            sf0Var.f12827l.b(str);
            sf0Var.f12830o.zzb(str);
            rs0 rs0Var = sf0Var.f12831p;
            ms0 ms0Var = this.f11305d;
            ms0Var.a(true);
            rs0Var.b(ms0Var.zzm());
            this.f11306e.b(Boolean.TRUE);
        }
    }
}

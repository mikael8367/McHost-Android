package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z11 implements i01 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jt1 f15513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jt1 f15514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jt1 f15515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f15519g;

    public z11(jt1 jt1Var, jt1 jt1Var2, jt1 jt1Var3, boolean z2, long j, boolean z8, boolean z10) {
        this.f15513a = jt1Var;
        this.f15514b = jt1Var2;
        this.f15515c = jt1Var3;
        this.f15516d = z2;
        this.f15517e = j;
        this.f15518f = z8;
        this.f15519g = z10;
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture a(Context context, View view, Activity activity) {
        return ((n21) this.f15514b.zzb()).a(context, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture b(Context context) {
        return ((n21) this.f15514b.zzb()).b(context);
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final void c(InputEvent inputEvent) {
        ((n21) this.f15514b.zzb()).c(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture d(Context context, String str, View view) {
        return ((n21) this.f15514b.zzb()).d(context, str, view);
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final String zza() {
        return ((n21) this.f15514b.zzb()).zza();
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final ListenableFuture zzb() {
        int iZzg = ((n21) this.f15514b.zzb()).zzg();
        jt1 jt1Var = this.f15515c;
        da1 da1Var = da1.f7227a;
        if (iZzg == 4 && this.f15518f && this.f15519g) {
            x81 x81VarN = r41.N(ga1.s(((d31) jt1Var.zzb()).zza()), Throwable.class, k6.f9719z, da1Var);
            final int i4 = 0;
            return r41.T(x81VarN, new y91(this) { // from class: com.google.android.gms.internal.ads.y11

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ z11 f14706b;

                {
                    this.f14706b = this;
                }

                @Override // com.google.android.gms.internal.ads.y91
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    switch (i4) {
                        case 0:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 1:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 2:
                            return ((d31) this.f14706b.f15515c.zzb()).zza();
                        default:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                    }
                }
            }, da1Var);
        }
        if (this.f15516d) {
            final int i10 = 2;
            q91 q91VarT = r41.T(r41.N(ga1.s(((i21) this.f15513a.zzb()).a()), Throwable.class, k6.f9718y, da1Var), new y91(this) { // from class: com.google.android.gms.internal.ads.y11

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ z11 f14706b;

                {
                    this.f14706b = this;
                }

                @Override // com.google.android.gms.internal.ads.y91
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    switch (i10) {
                        case 0:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 1:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 2:
                            return ((d31) this.f14706b.f15515c.zzb()).zza();
                        default:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                    }
                }
            }, da1Var);
            final int i11 = 3;
            return r41.T(q91VarT, new y91(this) { // from class: com.google.android.gms.internal.ads.y11

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ z11 f14706b;

                {
                    this.f14706b = this;
                }

                @Override // com.google.android.gms.internal.ads.y91
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    switch (i11) {
                        case 0:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 1:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                        case 2:
                            return ((d31) this.f14706b.f15515c.zzb()).zza();
                        default:
                            return ((n21) this.f14706b.f15514b.zzb()).zzb();
                    }
                }
            }, da1Var);
        }
        x81 x81VarN2 = r41.N(ga1.s(((d31) jt1Var.zzb()).zza()), Throwable.class, k6.f9717x, da1Var);
        final int i12 = 1;
        q91 q91VarT2 = r41.T(x81VarN2, new y91(this) { // from class: com.google.android.gms.internal.ads.y11

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ z11 f14706b;

            {
                this.f14706b = this;
            }

            @Override // com.google.android.gms.internal.ads.y91
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                switch (i12) {
                    case 0:
                        return ((n21) this.f14706b.f15514b.zzb()).zzb();
                    case 1:
                        return ((n21) this.f14706b.f15514b.zzb()).zzb();
                    case 2:
                        return ((d31) this.f14706b.f15515c.zzb()).zza();
                    default:
                        return ((n21) this.f14706b.f15514b.zzb()).zzb();
                }
            }
        }, da1Var);
        q91VarT2.a(new wr0(this, 7), da1Var);
        return q91VarT2;
    }

    @Override // com.google.android.gms.internal.ads.i01
    public final int zzg() {
        return ((n21) this.f15514b.zzb()).zzg();
    }
}

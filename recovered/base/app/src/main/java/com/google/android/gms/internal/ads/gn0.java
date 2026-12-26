package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gn0 implements ho0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f8323c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f8325b;

    public gn0(Context context, ra1 ra1Var) {
        this.f8324a = 3;
        this.f8325b = ra1Var;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f8324a) {
            case 0:
                return ((jy) this.f8325b).I(new ql(1));
            case 1:
                return ((jy) this.f8325b).I(ql.f12079c);
            case 2:
                return ((jy) this.f8325b).I(ql.f12080d);
            case 3:
                return ((jy) this.f8325b).I(new ql(this));
            case 4:
                return ((jy) this.f8325b).I(new ql(5));
            default:
                return ((jy) this.f8325b).I(ql.f12081e);
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f8324a) {
            case 0:
                return 55;
            case 1:
                return 20;
            case 2:
                return 24;
            case 3:
                return 27;
            case 4:
                return 45;
            default:
                return 51;
        }
    }

    public /* synthetic */ gn0(ra1 ra1Var, int i4) {
        this.f8324a = i4;
        this.f8325b = ra1Var;
    }
}

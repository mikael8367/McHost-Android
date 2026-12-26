package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f11704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11705c;

    public /* synthetic */ pm0(Context context, ra1 ra1Var, int i4) {
        this.f11703a = i4;
        this.f11705c = context;
        this.f11704b = ra1Var;
    }

    public Intent a() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.Nc)).booleanValue();
        Context context = this.f11705c;
        return (!zBooleanValue || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f11703a) {
            case 0:
                boolean z2 = false;
                Object obj = null;
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Ve)).booleanValue()) {
                    return r41.f(new qm0(0, obj, z2));
                }
                ContentResolver contentResolver = this.f11705c.getContentResolver();
                if (contentResolver == null) {
                    return r41.f(new qm0(0, obj, z2));
                }
                return ((jy) this.f11704b).I(new sf(contentResolver, 10));
            case 1:
                return ((jy) this.f11704b).I(new sf(this, 13));
            case 2:
                return ((jy) this.f11704b).I(new sf(this, 14));
            case 3:
                return ((jy) this.f11704b).I(new sf(this, 16));
            case 4:
                return ((jy) this.f11704b).I(new sf(this, 17));
            case 5:
                return ((jy) this.f11704b).I(new sf(this, 26));
            case 6:
                if (!((Boolean) wm.f14246b.o()).booleanValue()) {
                    return r41.f(new jo0(-1, -1));
                }
                return ((jy) this.f11704b).I(new sf(this, 27));
            default:
                return ((jy) this.f11704b).I(new sf(this, 29));
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f11703a) {
            case 0:
                return 61;
            case 1:
                return 13;
            case 2:
                return 14;
            case 3:
                return 18;
            case 4:
                return 57;
            case 5:
                return 37;
            case 6:
                return 59;
            default:
                return 39;
        }
    }

    public /* synthetic */ pm0(ra1 ra1Var, Context context, int i4) {
        this.f11703a = i4;
        this.f11704b = ra1Var;
        this.f11705c = context;
    }
}

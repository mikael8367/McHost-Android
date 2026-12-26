package y7;

import a8.m;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.mi;
import com.google.android.gms.internal.ads.pu;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.yl;
import v7.r;
import x9.b0;
import x9.h3;
import z7.d0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends pu implements mi {
    public final boolean C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AdOverlayInfoParcel f36522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f36523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36524d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36525e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36526f = false;
    public boolean D = false;
    public boolean E = false;

    public b(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        e eVar;
        boolean z2 = false;
        this.f36522b = adOverlayInfoParcel;
        this.f36523c = activity;
        ul ulVar = yl.X5;
        r rVar = r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if ((((Boolean) wlVar.a(ulVar)).booleanValue() || ((Boolean) wlVar2.a(yl.Y5)).booleanValue() || ((Boolean) wlVar2.a(yl.f14931c6)).booleanValue()) && (eVar = adOverlayInfoParcel.f5898a) != null && eVar.F && Build.MANUFACTURER.matches((String) wlVar2.a(yl.f14895a6)) && Build.MODEL.matches((String) wlVar2.a(yl.f14913b6))) {
            z2 = true;
        }
        this.C = z2;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J() {
        if (this.f36523c.isFinishing()) {
            i4();
        }
    }

    @Override // com.google.android.gms.internal.ads.mi
    public final void M(boolean z2) {
        if (!z2) {
            this.E = true;
        } else if (this.E) {
            int i4 = z.f37050b;
            m.a("Foregrounded: finishing activity from LauncherOverlay");
            this.f36523c.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void g0(Bundle bundle) {
        k kVar;
        ul ulVar = yl.Aa;
        r rVar = r.f34166e;
        boolean zBooleanValue = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
        Activity activity = this.f36523c;
        if (zBooleanValue && !this.f36526f) {
            activity.requestWindowFeature(1);
        }
        boolean z2 = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z2 = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f36522b;
        if (adOverlayInfoParcel == null) {
            activity.finish();
            return;
        }
        if (z2) {
            activity.finish();
            return;
        }
        if (bundle == null) {
            v7.a aVar = adOverlayInfoParcel.f5899b;
            if (aVar != null) {
                aVar.u();
            }
            v90 v90Var = adOverlayInfoParcel.Q;
            if (v90Var != null) {
                v90Var.w();
            }
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (kVar = adOverlayInfoParcel.f5900c) != null) {
                kVar.zzh();
            }
        }
        if (this.C) {
            if (((Boolean) rVar.f34169c.a(yl.f14931c6)).booleanValue()) {
                u7.k.C.f33313g.i(this);
            }
        }
        e eVar = adOverlayInfoParcel.f5898a;
        c cVar = adOverlayInfoParcel.E;
        b0 b0Var = u7.k.C.f33307a;
        a aVar2 = eVar.E;
        Activity activity2 = this.f36523c;
        if (b0.e(activity2, eVar, cVar, aVar2, null, "")) {
            return;
        }
        activity2.finish();
    }

    public final synchronized void i4() {
        try {
            if (!this.f36525e) {
                k kVar = this.f36522b.f5900c;
                if (kVar != null) {
                    kVar.t2(4);
                }
                this.f36525e = true;
                if (this.C) {
                    if (((Boolean) r.f34166e.f34169c.a(yl.f14931c6)).booleanValue()) {
                        u7.k.C.f33313g.j(this);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void k() {
        if (this.f36523c.isFinishing()) {
            i4();
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void p1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f36524d);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void u() {
        this.f36526f = true;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zze() {
        k kVar = this.f36522b.f5900c;
        if (kVar != null) {
            kVar.g1();
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final boolean zzf() {
        return ((Boolean) r.f34166e.f34169c.a(yl.Y5)).booleanValue() && this.C && this.D;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzj() {
        if (this.f36524d) {
            z.k("LauncherOverlay finishing activity");
            this.f36523c.finish();
            return;
        }
        this.f36524d = true;
        this.D = true;
        k kVar = this.f36522b.f5900c;
        if (kVar != null) {
            kVar.m0();
        }
        if (this.C) {
            ul ulVar = yl.X5;
            r rVar = r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                d0.f36977l.postDelayed(new h3(this, 4), ((Integer) rVar.f34169c.a(yl.Z5)).intValue());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzk() {
        this.D = false;
        k kVar = this.f36522b.f5900c;
        if (kVar != null) {
            kVar.M1();
        }
        if (this.f36523c.isFinishing()) {
            i4();
        }
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzd() {
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzi() {
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void O(e9.a aVar) {
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J3(int i4, int i10, Intent intent) {
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void e1(int i4, String[] strArr, int[] iArr) {
    }
}

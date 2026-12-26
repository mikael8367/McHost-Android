package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m10 extends v7.y1 {
    public boolean C;
    public float E;
    public float F;
    public float G;
    public boolean H;
    public boolean I;
    public yo J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u00 f10429a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v7.b2 f10434f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10430b = new Object();
    public boolean D = true;

    public m10(u00 u00Var, float f10, boolean z2, boolean z8) {
        this.f10429a = u00Var;
        this.E = f10;
        this.f10431c = z2;
        this.f10432d = z8;
    }

    @Override // v7.a2
    public final void S(boolean z2) {
        l4(true != z2 ? "unmute" : "mute", null);
    }

    @Override // v7.a2
    public final void a() {
        l4("stop", null);
    }

    public final void j4(v7.y2 y2Var) {
        Object obj = this.f10430b;
        boolean z2 = y2Var.f34183b;
        boolean z8 = y2Var.f34184c;
        synchronized (obj) {
            this.H = z2;
            this.I = z8;
        }
        boolean z10 = y2Var.f34182a;
        String str = true != z2 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        String str2 = true != z8 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        String str3 = true != z10 ? "0" : UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        q.e eVar = new q.e(3);
        eVar.put("muteStart", str3);
        eVar.put("customControlsRequested", str);
        eVar.put("clickToExpandRequested", str2);
        l4("initialState", Collections.unmodifiableMap(eVar));
    }

    public final void k4(float f10, float f11, int i4, boolean z2, float f12) {
        boolean z8;
        boolean z10;
        int i10;
        synchronized (this.f10430b) {
            try {
                z8 = true;
                if (f11 == this.E && f12 == this.G) {
                    z8 = false;
                }
                this.E = f11;
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Ge)).booleanValue()) {
                    this.F = f10;
                }
                z10 = this.D;
                this.D = z2;
                i10 = this.f10433e;
                this.f10433e = i4;
                float f13 = this.G;
                this.G = f12;
                if (Math.abs(f12 - f13) > 1.0E-4f) {
                    this.f10429a.B().invalidate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z8) {
            try {
                yo yoVar = this.J;
                if (yoVar != null) {
                    yoVar.G1(yoVar.g1(), 2);
                }
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
        ky.f9968f.execute(new l10(this, i10, i4, z10, z2));
    }

    public final void l4(String str, Map map) {
        HashMap map2 = map == null ? new HashMap() : new HashMap(map);
        map2.put(HandleInvocationsFromAdViewer.KEY_ACTION, str);
        ky.f9968f.execute(new pa.k0(14, this, map2));
    }

    @Override // v7.a2
    public final void q3(v7.b2 b2Var) {
        synchronized (this.f10430b) {
            this.f10434f = b2Var;
        }
    }

    @Override // v7.a2
    public final void zze() {
        l4("play", null);
    }

    @Override // v7.a2
    public final void zzf() {
        l4("pause", null);
    }

    @Override // v7.a2
    public final boolean zzh() {
        boolean z2;
        synchronized (this.f10430b) {
            z2 = this.D;
        }
        return z2;
    }

    @Override // v7.a2
    public final int zzi() {
        int i4;
        synchronized (this.f10430b) {
            i4 = this.f10433e;
        }
        return i4;
    }

    @Override // v7.a2
    public final float zzj() {
        float f10;
        synchronized (this.f10430b) {
            f10 = this.E;
        }
        return f10;
    }

    @Override // v7.a2
    public final float zzk() {
        float f10;
        synchronized (this.f10430b) {
            f10 = this.F;
        }
        return f10;
    }

    @Override // v7.a2
    public final float zzm() {
        float f10;
        synchronized (this.f10430b) {
            f10 = this.G;
        }
        return f10;
    }

    @Override // v7.a2
    public final boolean zzn() {
        boolean z2;
        synchronized (this.f10430b) {
            try {
                z2 = false;
                if (this.f10431c && this.H) {
                    z2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z2;
    }

    @Override // v7.a2
    public final v7.b2 zzo() {
        v7.b2 b2Var;
        synchronized (this.f10430b) {
            b2Var = this.f10434f;
        }
        return b2Var;
    }

    @Override // v7.a2
    public final boolean zzp() {
        boolean z2;
        Object obj = this.f10430b;
        boolean zZzn = zzn();
        synchronized (obj) {
            z2 = false;
            if (!zZzn) {
                try {
                    if (this.I && this.f10432d) {
                        z2 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return z2;
    }
}

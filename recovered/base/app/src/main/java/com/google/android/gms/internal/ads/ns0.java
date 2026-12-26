package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ns0 implements ms0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10979a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10993p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10980b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10981c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10982d = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10994q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f10995r = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10983e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10984f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10985g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f10986h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10987i = "";
    public int j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f10988k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f10989l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f10990m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10991n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10992o = false;

    public ns0(Context context, int i4) {
        this.f10979a = context;
        this.f10993p = i4;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 a(boolean z2) {
        synchronized (this) {
            this.f10982d = z2;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 b(Throwable th2) {
        synchronized (this) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15169qa)).booleanValue()) {
                String strD = a8.f.d(dv.f(th2), "SHA-256");
                if (strD == null) {
                    strD = "";
                }
                this.f10989l = strD;
                String strF = dv.f(th2);
                b1.p pVarD = b1.p.d(new u41('\n'));
                strF.getClass();
                this.f10988k = (String) ((h51) ((i51) pVarD.f1848c).d(pVarD, strF)).next();
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 e(int i4) {
        synchronized (this) {
            this.j = i4;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 f(hx hxVar) {
        synchronized (this) {
            try {
                String str = ((jq0) hxVar.f8822c).f9467b;
                if (!TextUtils.isEmpty(str)) {
                    this.f10984f = str;
                }
                Iterator it = ((List) hxVar.f8821b).iterator();
                while (it.hasNext()) {
                    String str2 = ((hq0) it.next()).f8732b0;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f10985g = str2;
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 g(v7.z1 z1Var) {
        synchronized (this) {
            try {
                IBinder iBinder = z1Var.f34189e;
                if (iBinder != null) {
                    h70 h70Var = (h70) iBinder;
                    String str = h70Var.f8584d;
                    if (!TextUtils.isEmpty(str)) {
                        this.f10984f = str;
                    }
                    String str2 = h70Var.f8582b;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f10985g = str2;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 h(int i4) {
        synchronized (this) {
            this.f10994q = i4;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 i(String str) {
        synchronized (this) {
            this.f10986h = str;
        }
        return this;
    }

    public final synchronized void j() {
        Configuration configuration;
        u7.k kVar = u7.k.C;
        z7.e0 e0Var = kVar.f33312f;
        Context context = this.f10979a;
        this.f10983e = e0Var.y(context);
        Resources resources = context.getResources();
        int i4 = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i4 = configuration.orientation == 2 ? 4 : 3;
        }
        this.f10995r = i4;
        kVar.f33316k.getClass();
        this.f10980b = SystemClock.elapsedRealtime();
        this.f10992o = true;
    }

    public final synchronized void k() {
        u7.k.C.f33316k.getClass();
        this.f10981c = SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 m(String str) {
        synchronized (this) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15169qa)).booleanValue()) {
                this.f10990m = str;
            }
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final ms0 n(String str) {
        synchronized (this) {
            this.f10987i = str;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final /* bridge */ /* synthetic */ ms0 zza() {
        j();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final synchronized boolean zzb() {
        return this.f10992o;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final /* bridge */ /* synthetic */ ms0 zzc() {
        k();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final boolean zzl() {
        return !TextUtils.isEmpty(this.f10986h);
    }

    @Override // com.google.android.gms.internal.ads.ms0
    public final synchronized os0 zzm() {
        try {
            if (this.f10991n) {
                return null;
            }
            this.f10991n = true;
            if (!this.f10992o) {
                j();
            }
            if (this.f10981c < 0) {
                k();
            }
            return new os0(this);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

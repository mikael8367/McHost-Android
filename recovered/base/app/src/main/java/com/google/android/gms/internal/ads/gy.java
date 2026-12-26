package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.math.BigInteger;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gy implements mi {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z7.b0 f8446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zu f8447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fy f8448d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8445a = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f8449e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f8450f = new HashSet();
    public boolean C = false;

    public gy(String str, z7.b0 b0Var) {
        this.f8448d = new fy(str, b0Var);
        this.f8446b = b0Var;
        zu zuVar = new zu();
        zuVar.f15778a = BigInteger.ONE;
        zuVar.f15779b = "0";
        this.f8447c = zuVar;
    }

    @Override // com.google.android.gms.internal.ads.mi
    public final void M(boolean z2) {
        long j;
        int i4;
        u7.k.C.f33316k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z2) {
            z7.b0 b0Var = this.f8446b;
            b0Var.i();
            synchronized (b0Var.f36945a) {
                j = b0Var.f36958o;
            }
            if (jCurrentTimeMillis - j > ((Long) v7.r.f34166e.f34169c.a(yl.O1)).longValue()) {
                this.f8448d.f8127d = -1;
            } else {
                fy fyVar = this.f8448d;
                b0Var.i();
                synchronized (b0Var.f36945a) {
                    i4 = b0Var.f36960q;
                }
                fyVar.f8127d = i4;
            }
            this.C = true;
            return;
        }
        z7.b0 b0Var2 = this.f8446b;
        b0Var2.i();
        synchronized (b0Var2.f36945a) {
            try {
                if (b0Var2.f36958o != jCurrentTimeMillis) {
                    b0Var2.f36958o = jCurrentTimeMillis;
                    SharedPreferences.Editor editor = b0Var2.f36951g;
                    if (editor != null) {
                        editor.putLong("app_last_background_time_ms", jCurrentTimeMillis);
                        b0Var2.f36951g.apply();
                    }
                    b0Var2.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i10 = this.f8448d.f8127d;
        b0Var2.i();
        synchronized (b0Var2.f36945a) {
            try {
                if (b0Var2.f36960q == i10) {
                    return;
                }
                b0Var2.f36960q = i10;
                SharedPreferences.Editor editor2 = b0Var2.f36951g;
                if (editor2 != null) {
                    editor2.putInt("request_in_session_count", i10);
                    b0Var2.f36951g.apply();
                }
                b0Var2.j();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void a(zx zxVar) {
        synchronized (this.f8445a) {
            this.f8449e.add(zxVar);
        }
    }
}

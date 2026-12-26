package x9;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.measurement.f7;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 extends g0 {
    public f7 C;
    public volatile boolean D;
    public volatile r2 E;
    public r2 F;
    public boolean G;
    public final Object H;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile r2 f35769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile r2 f35770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r2 f35771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f35772f;

    public u2(j1 j1Var) {
        super(j1Var);
        this.H = new Object();
        this.f35772f = new ConcurrentHashMap();
    }

    @Override // x9.g0
    public final boolean A() {
        return false;
    }

    public final r2 B(boolean z2) {
        y();
        x();
        if (!z2) {
            return this.f35771e;
        }
        r2 r2Var = this.f35771e;
        return r2Var != null ? r2Var : this.F;
    }

    public final String D(String str) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        j1 j1Var = (j1) this.f20791a;
        int length2 = str2.length();
        j1Var.f35597d.getClass();
        if (length2 <= 500) {
            return str2;
        }
        j1Var.f35597d.getClass();
        return str2.substring(0, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    public final void E(r2 r2Var, r2 r2Var2, long j, boolean z2, Bundle bundle) {
        boolean z8;
        long j10;
        long jElapsedRealtime;
        Bundle bundle2;
        boolean z10 = r2Var.f35723e;
        j1 j1Var = (j1) this.f20791a;
        x();
        boolean z11 = false;
        if (r2Var2 != null) {
            if (r2Var2.f35721c == r2Var.f35721c && Objects.equals(r2Var2.f35720b, r2Var.f35720b) && Objects.equals(r2Var2.f35719a, r2Var.f35719a)) {
                z8 = false;
            } else {
                z8 = true;
            }
        } else {
            z8 = true;
        }
        if (z2 && this.f35771e != null) {
            z11 = true;
        }
        if (z8) {
            Bundle bundle3 = bundle != null ? new Bundle(bundle) : new Bundle();
            e4.u0(r2Var, bundle3, true);
            if (r2Var2 != null) {
                String str = r2Var2.f35719a;
                if (str != null) {
                    bundle3.putString("_pn", str);
                }
                String str2 = r2Var2.f35720b;
                if (str2 != null) {
                    bundle3.putString("_pc", str2);
                }
                bundle3.putLong("_pi", r2Var2.f35721c);
            }
            if (z11) {
                k3 k3Var = j1Var.D;
                j1.k(k3Var);
                e6 e6Var = k3Var.f35617f;
                long j11 = j - e6Var.f7564b;
                e6Var.f7564b = j;
                if (j11 > 0) {
                    e4 e4Var = j1Var.E;
                    j1.j(e4Var);
                    e4Var.k0(bundle3, j11);
                }
            }
            g gVar = j1Var.f35597d;
            b9.a aVar = j1Var.G;
            if (!gVar.O()) {
                bundle3.putLong("_mst", 1L);
            }
            String str3 = true != z10 ? "auto" : "app";
            aVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z10) {
                long j12 = r2Var.f35724f;
                if (j12 != 0) {
                    j10 = j12;
                } else {
                    j10 = jCurrentTimeMillis;
                }
            } else {
                j10 = jCurrentTimeMillis;
            }
            if (j1Var.f35597d.K(null, e0.f35463e1)) {
                aVar.getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 0;
            }
            if (z10) {
                bundle2 = bundle3;
                long j13 = r2Var.f35725g;
                if (j13 != 0) {
                    jElapsedRealtime = j13;
                }
            } else {
                bundle2 = bundle3;
            }
            k2 k2Var = j1Var.I;
            j1.k(k2Var);
            k2Var.G(j10, jElapsedRealtime, bundle2, str3, "_vs");
        }
        if (z11) {
            H(this.f35771e, true, j);
        }
        this.f35771e = r2Var;
        if (z10) {
            this.F = r2Var;
        }
        c3 c3VarO = j1Var.o();
        c3VarO.x();
        c3VarO.y();
        c3VarO.N(new u8.j(c3VarO, r2Var));
    }

    public final void F(f7 f7Var, Bundle bundle) {
        Bundle bundle2;
        if (!((j1) this.f20791a).f35597d.O() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f35772f.put(Integer.valueOf(f7Var.f17170a), new r2(bundle2.getLong("id"), bundle2.getString(MediationMetaData.KEY_NAME), bundle2.getString("referrer_name")));
    }

    public final void G(String str, r2 r2Var, boolean z2) {
        r2 r2Var2;
        r2 r2Var3 = this.f35769c == null ? this.f35770d : this.f35769c;
        if (r2Var.f35720b == null) {
            r2Var2 = new r2(r2Var.f35719a, str != null ? D(str) : null, r2Var.f35721c, r2Var.f35723e, r2Var.f35724f, r2Var.f35725g);
        } else {
            r2Var2 = r2Var;
        }
        this.f35770d = this.f35769c;
        this.f35769c = r2Var2;
        j1 j1Var = (j1) this.f20791a;
        j1Var.G.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.H(new s2(this, r2Var2, r2Var3, jElapsedRealtime, z2));
    }

    public final void H(r2 r2Var, boolean z2, long j) {
        j1 j1Var = (j1) this.f20791a;
        z zVar = j1Var.J;
        j1.g(zVar);
        j1Var.G.getClass();
        zVar.A(SystemClock.elapsedRealtime());
        boolean z8 = r2Var != null && r2Var.f35722d;
        k3 k3Var = j1Var.D;
        j1.k(k3Var);
        if (!k3Var.f35617f.e(j, z8, z2) || r2Var == null) {
            return;
        }
        r2Var.f35722d = false;
    }

    public final r2 J(f7 f7Var) {
        w8.z.h(f7Var);
        Integer numValueOf = Integer.valueOf(f7Var.f17170a);
        ConcurrentHashMap concurrentHashMap = this.f35772f;
        r2 r2Var = (r2) concurrentHashMap.get(numValueOf);
        if (r2Var == null) {
            String strD = D(f7Var.f17171b);
            e4 e4Var = ((j1) this.f20791a).E;
            j1.j(e4Var);
            r2 r2Var2 = new r2(e4Var.w0(), null, strD);
            concurrentHashMap.put(numValueOf, r2Var2);
            r2Var = r2Var2;
        }
        return this.E != null ? this.E : r2Var;
    }
}

package x9;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 extends u3 {
    public final z0 C;
    public final z0 D;
    public final z0 E;
    public final z0 F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f35513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z0 f35514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z0 f35515f;

    public e3(z3 z3Var) {
        super(z3Var);
        this.f35513d = new HashMap();
        a1 a1Var = ((j1) this.f20791a).f35598e;
        j1.j(a1Var);
        this.f35514e = new z0(a1Var, "last_delete_stale", 0L);
        a1 a1Var2 = ((j1) this.f20791a).f35598e;
        j1.j(a1Var2);
        this.f35515f = new z0(a1Var2, "last_delete_stale_batch", 0L);
        a1 a1Var3 = ((j1) this.f20791a).f35598e;
        j1.j(a1Var3);
        this.C = new z0(a1Var3, "backoff", 0L);
        a1 a1Var4 = ((j1) this.f20791a).f35598e;
        j1.j(a1Var4);
        this.D = new z0(a1Var4, "last_upload", 0L);
        a1 a1Var5 = ((j1) this.f20791a).f35598e;
        j1.j(a1Var5);
        this.E = new z0(a1Var5, "last_upload_attempt", 0L);
        a1 a1Var6 = ((j1) this.f20791a).f35598e;
        j1.j(a1Var6);
        this.F = new z0(a1Var6, "midnight_offset", 0L);
    }

    public final Pair B(g4 g4Var, v1 v1Var) {
        String str = g4Var.f35544a;
        w8.z.e(str);
        return (v1Var.i(u1.AD_STORAGE) && g4Var.J) ? D(str) : new Pair("", Boolean.FALSE);
    }

    public final Pair D(String str) {
        d3 d3Var;
        t7.a aVarA;
        x();
        j1 j1Var = (j1) this.f20791a;
        b9.a aVar = j1Var.G;
        g gVar = j1Var.f35597d;
        aVar.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f35513d;
        d3 d3Var2 = (d3) map.get(str);
        if (d3Var2 != null && jElapsedRealtime < d3Var2.f35437c) {
            return new Pair(d3Var2.f35435a, Boolean.valueOf(d3Var2.f35436b));
        }
        long jG = gVar.G(str, e0.f35452b) + jElapsedRealtime;
        try {
            try {
                aVarA = t7.b.a(j1Var.f35593a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (d3Var2 != null && jElapsedRealtime < d3Var2.f35437c + gVar.G(str, e0.f35455c)) {
                    return new Pair(d3Var2.f35435a, Boolean.valueOf(d3Var2.f35436b));
                }
                aVarA = null;
            }
            if (aVarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = aVarA.f32862a;
            d3Var = str2 != null ? new d3(jG, str2, aVarA.f32863b) : new d3(jG, "", aVarA.f32863b);
            map.put(str, d3Var);
            return new Pair(d3Var.f35435a, Boolean.valueOf(d3Var.f35436b));
        } catch (Exception e10) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.I.f(e10, "Unable to get advertising id");
            d3Var = new d3(jG, "", false);
        }
    }

    public final String E(g4 g4Var, v1 v1Var) {
        String str = g4Var.f35544a;
        w8.z.e(str);
        if (!v1Var.i(u1.AD_STORAGE) || !g4Var.J) {
            return "";
        }
        x();
        String str2 = (String) D(str).first;
        MessageDigest messageDigestS = e4.S();
        if (messageDigestS == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestS.digest(str2.getBytes())));
    }

    @Override // x9.u3
    public final void A() {
    }
}

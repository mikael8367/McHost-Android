package h8;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.room.n0;
import com.google.android.gms.internal.ads.bu;
import com.google.android.gms.internal.ads.hn;
import com.google.android.gms.internal.ads.jy;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.us0;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import z7.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f23193a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f23194b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f23195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xe0 f23196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f23197e;

    public q(Context context, xe0 xe0Var, jy jyVar) {
        this.f23195c = context;
        this.f23196d = xe0Var;
        this.f23197e = jyVar;
    }

    public final synchronized void a(Object obj, k8.a aVar) {
        u7.k.C.f33316k.getClass();
        ky.f9968f.execute(new n0(10, this, obj, new Pair(aVar, Long.valueOf(System.currentTimeMillis()))));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:5:0x0011, B:10:0x0027, B:12:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x004a, B:26:0x0054, B:29:0x0074, B:30:0x0078, B:32:0x007e, B:21:0x0042, B:17:0x0032), top: B:38:0x0001 }] */
    public final synchronized void b(boolean z2, s sVar) {
        try {
            HashMap map = this.f23193a;
            Boolean boolValueOf = Boolean.valueOf(z2);
            s sVar2 = (s) map.get(boolValueOf);
            boolean z8 = true;
            if (sVar2 != null) {
                u7.k.C.f33316k.getClass();
                if ((sVar2.f23206c <= System.currentTimeMillis()) || sVar2.f23204a == null || sVar.f23204a != null) {
                    map.put(boolValueOf, sVar);
                }
            } else {
                map.put(boolValueOf, sVar);
            }
            long jLongValue = (sVar.f23204a != null ? (Long) hn.f8704f.o() : (Long) hn.f8705g.o()).longValue();
            if (sVar.f23204a != null) {
                z8 = false;
            }
            ky.f9966d.schedule(new us0(1, this, z2, z8), jLongValue, TimeUnit.SECONDS);
            HashMap map2 = this.f23194b;
            List list = (List) map2.get(boolValueOf);
            map2.put(boolValueOf, new ArrayList());
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    e(sVar, (Pair) it.next(), false);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void c(boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z2);
        HashMap map = this.f23194b;
        if (map.containsKey(boolValueOf)) {
            return;
        }
        map.put(boolValueOf, new ArrayList());
        this.f23197e.submit(new bu(3, this, z2));
    }

    public final synchronized void d(boolean z2, boolean z8) {
        Throwable th2;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("query_info_type", "requester_type_6");
                bundle.putBoolean("accept_3p_cookie", z2);
                HashMap map = this.f23193a;
                Boolean boolValueOf = Boolean.valueOf(z2);
                s sVar = (s) map.get(boolValueOf);
                int i4 = 0;
                if (z8 && sVar != null) {
                    try {
                        i4 = sVar.f23207d + 1;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                s sVar2 = (s) map.get(boolValueOf);
                r rVar = new r(this, z2, i4, sVar2 == null ? null : Boolean.valueOf(sVar2.f23208e.get()), this.f23196d);
                p7.f fVar = new p7.f((p7.e) new p7.e(2).k(bundle));
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.Sc)).booleanValue()) {
                    this.f23197e.submit(new com.google.android.gms.internal.consent_sdk.i(4, this, fVar, rVar));
                } else {
                    r8.i.d(this.f23195c, fVar, rVar);
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final void e(s sVar, Pair pair, boolean z2) {
        sVar.f23208e.set(true);
        r8.i iVar = sVar.f23204a;
        if (iVar != null) {
            ((k8.a) pair.first).b(iVar);
        } else {
            ((k8.a) pair.first).a(sVar.f23205b);
        }
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        u7.k.C.f33316k.getClass();
        e0.u(this.f23196d, "sgpcr", pair2, pair3, pair4, pair5, new Pair("lat_ms", Long.toString(System.currentTimeMillis() - ((Long) pair.second).longValue())), new Pair("sgpc_h", Boolean.toString(z2)), new Pair("sgpc_rs", Boolean.toString(iVar != null)));
    }
}

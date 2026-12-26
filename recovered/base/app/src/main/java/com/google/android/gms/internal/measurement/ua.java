package com.google.android.gms.internal.measurement;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ua extends l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17685c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17686d;

    public ua(d6 d6Var) {
        super("internal.registerCallback");
        this.f17686d = d6Var;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final x5 c(w7 w7Var, List list) {
        TreeMap treeMap;
        switch (this.f17685c) {
            case 0:
                qg.c(this.f17404a, 3, list);
                String strZzc = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0)).zzc();
                x5 x5Var = (x5) list.get(1);
                d6 d6Var = (d6) w7Var.f17752c;
                long jL = (long) qg.l(d6Var.e(w7Var, x5Var).zzd().doubleValue());
                x5 x5VarE = d6Var.e(w7Var, (x5) list.get(2));
                HashMap mapN = x5VarE instanceof u5 ? qg.n((u5) x5VarE) : new HashMap();
                ze.f fVar = (ze.f) this.f17686d;
                fVar.getClass();
                HashMap map = new HashMap();
                for (String str : mapN.keySet()) {
                    HashMap map2 = ((b) fVar.f37296b).f17059c;
                    map.put(str, b.b(str, map2.containsKey(str) ? map2.get(str) : null, mapN.get(str)));
                }
                ((ArrayList) fVar.f37298d).add(new b(strZzc, jL, map));
                return x5.f17787p;
            case 1:
                qg.c("getValue", 2, list);
                x5 x5VarE2 = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0));
                x5 x5VarE3 = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(1));
                String strZzc2 = x5VarE2.zzc();
                s1.v vVar = (s1.v) this.f17686d;
                Map map3 = (Map) ((x9.d1) vVar.f31916c).f35429d.get((String) vVar.f31915b);
                String str2 = (map3 == null || !map3.containsKey(strZzc2)) ? null : (String) map3.get(strZzc2);
                return str2 != null ? new a6(str2) : x5VarE3;
            case 2:
                return x5.f17787p;
            case 3:
                try {
                    return h.b(((x9.c1) this.f17686d).call());
                } catch (Exception unused) {
                    return x5.f17787p;
                }
            default:
                qg.c(this.f17404a, 3, list);
                ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0)).zzc();
                x5 x5Var2 = (x5) list.get(1);
                d6 d6Var2 = (d6) w7Var.f17752c;
                x5 x5VarE4 = d6Var2.e(w7Var, x5Var2);
                if (!(x5VarE4 instanceof w5)) {
                    throw new IllegalArgumentException("Invalid callback type");
                }
                x5 x5VarE5 = d6Var2.e(w7Var, (x5) list.get(2));
                if (!(x5VarE5 instanceof u5)) {
                    throw new IllegalArgumentException("Invalid callback params");
                }
                u5 u5Var = (u5) x5VarE5;
                HashMap map4 = u5Var.f17683a;
                if (!map4.containsKey(HandleInvocationsFromAdViewer.KEY_AD_TYPE)) {
                    throw new IllegalArgumentException("Undefined rule type");
                }
                String strZzc3 = u5Var.m(HandleInvocationsFromAdViewer.KEY_AD_TYPE).zzc();
                int iK = map4.containsKey(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY) ? qg.k(u5Var.m(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).zzd().doubleValue()) : 1000;
                d6 d6Var3 = (d6) this.f17686d;
                w5 w5Var = (w5) x5VarE4;
                d6Var3.getClass();
                if ("create".equals(strZzc3)) {
                    treeMap = (TreeMap) d6Var3.f17114c;
                } else {
                    if (!"edit".equals(strZzc3)) {
                        throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(strZzc3)));
                    }
                    treeMap = (TreeMap) d6Var3.f17113b;
                }
                if (treeMap.containsKey(Integer.valueOf(iK))) {
                    iK = ((Integer) treeMap.lastKey()).intValue() + 1;
                }
                treeMap.put(Integer.valueOf(iK), w5Var);
                return x5.f17787p;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(gc gcVar, s1.v vVar) {
        super("getValue");
        this.f17686d = vVar;
    }

    public ua(n6.a aVar) {
        super("internal.logger");
        this.f17686d = aVar;
        this.f17405b.put("log", new qe(this, false, true));
        this.f17405b.put("silent", new gc("silent", 1));
        ((l4) this.f17405b.get("silent")).a("log", new qe(this, true, true));
        this.f17405b.put("unmonitored", new gc("unmonitored", 2));
        ((l4) this.f17405b.get("unmonitored")).a("log", new qe(this, false, false));
    }

    public ua(x9.c1 c1Var) {
        super("internal.appMetadata");
        this.f17686d = c1Var;
    }

    public ua(ze.f fVar) {
        super("internal.eventLogger");
        this.f17686d = fVar;
    }
}

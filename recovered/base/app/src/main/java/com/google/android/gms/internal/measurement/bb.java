package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bb extends u5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ze.f f17068b;

    public bb(ze.f fVar) {
        this.f17068b = fVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.u5, com.google.android.gms.internal.measurement.x5
    public final x5 d(String str, w7 w7Var, ArrayList arrayList) {
        int iHashCode = str.hashCode();
        ze.f fVar = this.f17068b;
        switch (iHashCode) {
            case 21624207:
                if (str.equals("getEventName")) {
                    qg.c("getEventName", 0, arrayList);
                    return new a6(((b) fVar.f37297c).f17057a);
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    qg.c("getTimestamp", 0, arrayList);
                    return new k3(Double.valueOf(((b) fVar.f37297c).f17058b));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    qg.c("getParamValue", 1, arrayList);
                    String strZzc = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc();
                    HashMap map = ((b) fVar.f37297c).f17059c;
                    return h.b(map.containsKey(strZzc) ? map.get(strZzc) : null);
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    qg.c("getParams", 0, arrayList);
                    HashMap map2 = ((b) fVar.f37297c).f17059c;
                    u5 u5Var = new u5();
                    for (String str2 : map2.keySet()) {
                        u5Var.a(str2, h.b(map2.get(str2)));
                    }
                    return u5Var;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    qg.c("setParamValue", 2, arrayList);
                    String strZzc2 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0)).zzc();
                    x5 x5VarE = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(1));
                    b bVar = (b) fVar.f37297c;
                    Object objM = qg.m(x5VarE);
                    HashMap map3 = bVar.f17059c;
                    if (objM == null) {
                        map3.remove(strZzc2);
                        return x5VarE;
                    }
                    map3.put(strZzc2, b.b(strZzc2, map3.get(strZzc2), objM));
                    return x5VarE;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    qg.c("setEventName", 1, arrayList);
                    x5 x5VarE2 = ((d6) w7Var.f17752c).e(w7Var, (x5) arrayList.get(0));
                    if (x5.f17787p.equals(x5VarE2) || x5.f17788q.equals(x5VarE2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    ((b) fVar.f37297c).f17057a = x5VarE2.zzc();
                    return new a6(x5VarE2.zzc());
                }
                break;
        }
        return super.d(str, w7Var, arrayList);
    }
}

package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yf extends l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m6 f17832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17833d;

    public yf(m6 m6Var) {
        super("require");
        this.f17833d = new HashMap();
        this.f17832c = m6Var;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final x5 c(w7 w7Var, List list) {
        x5 x5Var;
        qg.c("require", 1, list);
        String strZzc = ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0)).zzc();
        HashMap map = this.f17833d;
        if (map.containsKey(strZzc)) {
            return (x5) map.get(strZzc);
        }
        HashMap map2 = (HashMap) this.f17832c.f17458b;
        if (map2.containsKey(strZzc)) {
            try {
                x5Var = (x5) ((Callable) map2.get(strZzc)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strZzc)));
            }
        } else {
            x5Var = x5.f17787p;
        }
        if (x5Var instanceof l4) {
            map.put(strZzc, (l4) x5Var);
        }
        return x5Var;
    }
}

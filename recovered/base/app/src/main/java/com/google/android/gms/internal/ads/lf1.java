package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lf1 f10213b = new lf1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10214a = new HashMap();

    public final synchronized void a(String str, ub1 ub1Var) {
        try {
            HashMap map = this.f10214a;
            if (!map.containsKey(str)) {
                map.put(str, ub1Var);
                return;
            }
            if (((ub1) map.get(str)).equals(ub1Var)) {
                return;
            }
            String strValueOf = String.valueOf(map.get(str));
            String strValueOf2 = String.valueOf(ub1Var);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 45 + strValueOf.length() + 17 + strValueOf2.length());
            sb2.append("Parameters object with name ");
            sb2.append(str);
            sb2.append(" already exists (");
            sb2.append(strValueOf);
            sb2.append("), cannot insert ");
            sb2.append(strValueOf2);
            throw new GeneralSecurityException(sb2.toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (ub1) entry.getValue());
        }
    }
}

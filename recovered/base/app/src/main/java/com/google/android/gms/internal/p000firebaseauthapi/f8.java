package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f8 f16432b = new f8();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16433a = new HashMap();

    public final synchronized void a(String str, l3 l3Var) {
        try {
            if (!this.f16433a.containsKey(str)) {
                this.f16433a.put(str, l3Var);
                return;
            }
            if (((l3) this.f16433a.get(str)).equals(l3Var)) {
                return;
            }
            throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(this.f16433a.get(str)) + "), cannot insert " + String.valueOf(l3Var));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            a((String) entry.getKey(), (l3) entry.getValue());
        }
    }
}

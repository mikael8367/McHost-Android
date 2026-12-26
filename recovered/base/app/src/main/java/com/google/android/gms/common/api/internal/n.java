package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f6023b;

    public /* synthetic */ n(Map map, Map map2) {
        this.f6022a = map;
        this.f6023b = map2;
    }

    public static com.google.android.gms.internal.p000firebaseauthapi.f b() {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = new com.google.android.gms.internal.p000firebaseauthapi.f(6, false);
        fVar.f16406b = new HashMap();
        fVar.f16407c = new HashMap();
        return fVar;
    }

    public void a(boolean z2, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = this.f6022a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.f6023b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z2 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).q(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z2 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new com.google.android.gms.common.api.e(status));
            }
        }
    }

    public Enum c(Object obj) throws GeneralSecurityException {
        Enum r7 = (Enum) this.f6023b.get(obj);
        if (r7 != null) {
            return r7;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public Object d(Enum r7) throws GeneralSecurityException {
        Object obj = this.f6022a.get(r7);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r7)));
    }

    public n() {
        this.f6022a = Collections.synchronizedMap(new WeakHashMap());
        this.f6023b = Collections.synchronizedMap(new WeakHashMap());
    }
}

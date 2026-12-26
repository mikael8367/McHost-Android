package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dv0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f7408c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile dv0 f7409d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile ArrayList f7411b;

    public dv0(Context context) {
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        this.f7410a = applicationContext;
        f7408c.put("FireTVFOSDAT", fv0.a(applicationContext));
    }

    public static dv0 a(Context context) {
        if (f7409d == null) {
            synchronized (dv0.class) {
                try {
                    if (f7409d == null) {
                        f7409d = new dv0(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7409d;
    }

    public final List b() {
        if (this.f7411b != null) {
            return this.f7411b;
        }
        synchronized (this) {
            try {
                if (this.f7411b != null) {
                    return this.f7411b;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : f7408c.entrySet()) {
                        if (((fv0) entry.getValue()).b()) {
                            ev0 ev0VarE = r41.e(this.f7410a, (String) entry.getKey());
                            if (ev0VarE != null) {
                                arrayList.add(ev0VarE);
                            }
                        }
                    }
                    this.f7411b = arrayList;
                    return this.f7411b;
                } catch (Exception e10) {
                    bp1.r("Error getting supported attestation mechanisms", e10);
                    this.f7411b = new ArrayList();
                    return this.f7411b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f11513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v31 f11514b;

    public p31(v31 v31Var, Set set) {
        this.f11513a = set;
        this.f11514b = v31Var;
    }

    public final HashMap a() {
        HashMap map = new HashMap();
        Iterator it = this.f11513a.iterator();
        while (it.hasNext()) {
            ((q31) it.next()).b(map);
        }
        return map;
    }

    public final HashMap b(Context context, View view) {
        HashMap map = new HashMap();
        Iterator it = this.f11513a.iterator();
        while (it.hasNext()) {
            ((q31) it.next()).c(map, context, view);
        }
        return map;
    }

    public final HashMap c() {
        HashMap map = new HashMap();
        Iterator it = this.f11513a.iterator();
        while (it.hasNext()) {
            ((q31) it.next()).a(map);
        }
        return map;
    }
}

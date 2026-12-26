package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n71 extends c61 implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Map f10797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f10798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient n51 f10799f;

    public n71(Map map, n51 n51Var) {
        iz.l(map.isEmpty());
        this.f10797d = map;
        this.f10799f = n51Var;
    }

    @Override // com.google.android.gms.internal.ads.c61
    public final Collection a() {
        return new b61(0, this);
    }

    @Override // com.google.android.gms.internal.ads.c61
    public final Map b() {
        Map map = this.f10797d;
        if (map instanceof NavigableMap) {
            return new u51(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new x51(this, (SortedMap) map) : new s51(this, map);
    }

    public final void e() {
        Map map = this.f10797d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f10798e = 0;
    }
}

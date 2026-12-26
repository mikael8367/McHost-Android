package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c61 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Set f6812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Collection f6813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Map f6814c;

    public abstract Collection a();

    public abstract Map b();

    public boolean c(Object obj) {
        Iterator it = d().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public Map d() {
        Map map = this.f6814c;
        if (map != null) {
            return map;
        }
        Map mapB = b();
        this.f6814c = mapB;
        return mapB;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c61) {
            return d().equals(((c61) obj).d());
        }
        return false;
    }

    public final int hashCode() {
        return d().hashCode();
    }

    public final String toString() {
        return d().toString();
    }
}

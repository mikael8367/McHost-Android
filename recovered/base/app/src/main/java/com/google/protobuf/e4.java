package com.google.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e4 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f18452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f18453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z3 f18454c;

    public e4(z3 z3Var, Comparable comparable, Object obj) {
        this.f18454c = z3Var;
        this.f18452a = comparable;
        this.f18453b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f18452a.compareTo(((e4) obj).f18452a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f18452a;
                if (comparable == null) {
                    zEquals = key == null;
                } else {
                    zEquals = comparable.equals(key);
                }
                if (zEquals) {
                    Object obj2 = this.f18453b;
                    Object value = entry.getValue();
                    if (obj2 == null) {
                        zEquals2 = value == null;
                    } else {
                        zEquals2 = obj2.equals(value);
                    }
                    if (zEquals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18452a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f18453b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f18452a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f18453b;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f18454c.c();
        Object obj2 = this.f18453b;
        this.f18453b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f18452a + "=" + this.f18453b;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i61 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j61 f8933c;

    public i61(j61 j61Var, int i4) {
        Objects.requireNonNull(j61Var);
        this.f8933c = j61Var;
        this.f8931a = j61Var.c()[i4];
        this.f8932b = i4;
    }

    public final void a() {
        int i4 = this.f8932b;
        Object obj = this.f8931a;
        j61 j61Var = this.f8933c;
        if (i4 != -1 && i4 < j61Var.size()) {
            if (Objects.equals(obj, j61Var.c()[this.f8932b])) {
                return;
            }
        }
        this.f8932b = j61Var.j(obj);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f8931a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        j61 j61Var = this.f8933c;
        Map mapF = j61Var.f();
        if (mapF != null) {
            return mapF.get(this.f8931a);
        }
        a();
        int i4 = this.f8932b;
        if (i4 == -1) {
            return null;
        }
        return j61Var.d()[i4];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        j61 j61Var = this.f8933c;
        Map mapF = j61Var.f();
        Object obj2 = this.f8931a;
        if (mapF != null) {
            return mapF.put(obj2, obj);
        }
        a();
        int i4 = this.f8932b;
        if (i4 == -1) {
            j61Var.put(obj2, obj);
            return null;
        }
        Object obj3 = j61Var.d()[i4];
        j61Var.d()[this.f8932b] = obj;
        return obj3;
    }

    public final String toString() {
        String strValueOf = String.valueOf(getKey());
        String strValueOf2 = String.valueOf(getValue());
        return a4.a.j(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }
}

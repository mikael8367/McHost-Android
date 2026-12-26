package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bo1 implements Map.Entry {
    public Object C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bo1 f6635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bo1 f6636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bo1 f6637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bo1 f6638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bo1 f6639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f6640f;

    public bo1() {
        this.f6640f = null;
        this.f6639e = this;
        this.f6638d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f6640f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.C;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6640f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.C;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f6640f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.C;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.C;
        this.C = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6640f);
        String strValueOf2 = String.valueOf(this.C);
        return a4.a.j(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }

    public bo1(bo1 bo1Var, Object obj, bo1 bo1Var2, bo1 bo1Var3) {
        this.f6635a = bo1Var;
        this.f6640f = obj;
        this.D = 1;
        this.f6638d = bo1Var2;
        this.f6639e = bo1Var3;
        bo1Var3.f6638d = this;
        bo1Var2.f6639e = this;
    }
}

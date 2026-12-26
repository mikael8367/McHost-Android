package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c71 extends b71 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6821d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object f6822e;

    public c71(d71 d71Var) {
        this.f6822e = d71Var;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final e81 a() {
        switch (this.f6821d) {
            case 0:
                return new x61((d71) this.f6822e);
            default:
                return new h71(this.f6822e);
        }
    }

    @Override // com.google.android.gms.internal.ads.q61, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f6821d) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    d71 d71Var = (d71) this.f6822e;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Collection collection = (Collection) ((w71) d71Var.d()).get(key);
                    if (collection != null && collection.contains(value)) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f6822e.equals(obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.b71, com.google.android.gms.internal.ads.q61
    public v61 f() {
        switch (this.f6821d) {
            case 1:
                return v61.j(this.f6822e);
            default:
                return super.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.q61
    public final boolean g() {
        switch (this.f6821d) {
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q61
    public int h(Object[] objArr, int i4) {
        switch (this.f6821d) {
            case 1:
                objArr[i4] = this.f6822e;
                return i4 + 1;
            default:
                return super.h(objArr, i4);
        }
    }

    @Override // com.google.android.gms.internal.ads.b71, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f6821d) {
            case 1:
                return this.f6822e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        switch (this.f6821d) {
            case 0:
                return new x61((d71) this.f6822e);
            default:
                return new h71(this.f6822e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6821d) {
            case 0:
                return ((d71) this.f6822e).f7179e;
            default:
                return 1;
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        switch (this.f6821d) {
            case 1:
                String string = this.f6822e.toString();
                return a4.a.j(new StringBuilder(String.valueOf(string).length() + 2), "[", string, "]");
            default:
                return super.toString();
        }
    }

    public c71(Object obj) {
        obj.getClass();
        this.f6822e = obj;
    }
}

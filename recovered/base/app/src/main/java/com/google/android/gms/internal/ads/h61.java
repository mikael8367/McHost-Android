package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h61 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j61 f8580b;

    public /* synthetic */ h61(j61 j61Var, int i4) {
        this.f8579a = i4;
        switch (i4) {
            case 1:
                this.f8580b = j61Var;
                break;
            default:
                Objects.requireNonNull(j61Var);
                this.f8580b = j61Var;
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f8579a) {
            case 0:
                this.f8580b.clear();
                break;
            default:
                this.f8580b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f8579a) {
            case 0:
                j61 j61Var = this.f8580b;
                Map mapF = j61Var.f();
                if (mapF != null) {
                    return mapF.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iJ = j61Var.j(entry.getKey());
                    if (iJ != -1 && Objects.equals(j61Var.d()[iJ], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.f8580b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f8579a) {
            case 0:
                j61 j61Var = this.f8580b;
                Map mapF = j61Var.f();
                return mapF != null ? mapF.entrySet().iterator() : new g61(j61Var, 1);
            default:
                j61 j61Var2 = this.f8580b;
                Map mapF2 = j61Var2.f();
                return mapF2 != null ? mapF2.keySet().iterator() : new g61(j61Var2, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f8579a) {
            case 0:
                j61 j61Var = this.f8580b;
                Map mapF = j61Var.f();
                if (mapF != null) {
                    return mapF.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!j61Var.e()) {
                        int iH = j61Var.h();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = j61Var.f9292a;
                        Objects.requireNonNull(obj2);
                        int iV = hf1.v(key, value, iH, obj2, j61Var.a(), j61Var.c(), j61Var.d());
                        if (iV != -1) {
                            j61Var.g(iV, iH);
                            j61Var.f9297f--;
                            j61Var.f9296e += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                j61 j61Var2 = this.f8580b;
                Map mapF2 = j61Var2.f();
                if (mapF2 != null) {
                    return mapF2.keySet().remove(obj);
                }
                return j61Var2.k(obj) != j61.C;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f8579a) {
            case 0:
                break;
        }
        return this.f8580b.size();
    }
}

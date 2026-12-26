package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ao1 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ co1 f6296b;

    public /* synthetic */ ao1(co1 co1Var, int i4) {
        this.f6295a = i4;
        this.f6296b = co1Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f6295a) {
            case 0:
                this.f6296b.clear();
                break;
            default:
                this.f6296b.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        bo1 bo1VarA;
        switch (this.f6295a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                co1 co1Var = this.f6296b;
                co1Var.getClass();
                Object key = entry.getKey();
                bo1 bo1Var = null;
                if (key != null) {
                    try {
                        bo1VarA = co1Var.a(key, false);
                    } catch (ClassCastException unused) {
                        bo1VarA = null;
                    }
                    break;
                } else {
                    bo1VarA = null;
                }
                if (bo1VarA != null && Objects.equals(bo1VarA.C, entry.getValue())) {
                    bo1Var = bo1VarA;
                }
                return bo1Var != null;
            default:
                return this.f6296b.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6295a) {
            case 0:
                return new zn1(this.f6296b, 0);
            default:
                return new zn1(this.f6296b, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        bo1 bo1VarA;
        switch (this.f6295a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                co1 co1Var = this.f6296b;
                co1Var.getClass();
                Object key = entry.getKey();
                bo1 bo1Var = null;
                if (key != null) {
                    try {
                        bo1VarA = co1Var.a(key, false);
                    } catch (ClassCastException unused) {
                        bo1VarA = null;
                    }
                    break;
                } else {
                    bo1VarA = null;
                }
                if (bo1VarA != null && Objects.equals(bo1VarA.C, entry.getValue())) {
                    bo1Var = bo1VarA;
                }
                if (bo1Var == null) {
                    return false;
                }
                co1Var.c(bo1Var, true);
                return true;
            default:
                co1 co1Var2 = this.f6296b;
                co1Var2.getClass();
                bo1 bo1VarA2 = null;
                if (obj != null) {
                    try {
                        bo1VarA2 = co1Var2.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (bo1VarA2 != null) {
                    co1Var2.c(bo1VarA2, true);
                }
                return bo1VarA2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6295a) {
            case 0:
                break;
        }
        return this.f6296b.f6949b;
    }
}

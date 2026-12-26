package com.google.android.gms.internal.consent_sdk;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m6 extends AbstractMap {
    public static final /* synthetic */ int C = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f16027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f16029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c1 f16031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f16032f;

    public m6() {
        Map map = Collections.EMPTY_MAP;
        this.f16029c = map;
        this.f16032f = map;
    }

    public final Set a() {
        return this.f16029c.isEmpty() ? Collections.EMPTY_SET : this.f16029c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        h();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((n6) this.f16027a[iE]).setValue(obj);
        }
        h();
        if (this.f16027a == null) {
            this.f16027a = new Object[16];
        }
        int i4 = -(iE + 1);
        if (i4 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f16028b == 16) {
            n6 n6Var = (n6) this.f16027a[15];
            this.f16028b = 15;
            g().put(n6Var.f16041a, n6Var.f16042b);
        }
        Object[] objArr = this.f16027a;
        int length = objArr.length;
        System.arraycopy(objArr, i4, objArr, i4 + 1, 15 - i4);
        this.f16027a[i4] = new n6(this, comparable, obj);
        this.f16028b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h();
        if (this.f16028b != 0) {
            this.f16027a = null;
            this.f16028b = 0;
        }
        if (this.f16029c.isEmpty()) {
            return;
        }
        this.f16029c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f16029c.containsKey(comparable);
    }

    public final n6 d(int i4) {
        if (i4 < this.f16028b) {
            return (n6) this.f16027a[i4];
        }
        throw new ArrayIndexOutOfBoundsException(i4);
    }

    public final int e(Comparable comparable) {
        int i4 = this.f16028b;
        int i10 = i4 - 1;
        int i11 = 0;
        if (i10 >= 0) {
            int iCompareTo = comparable.compareTo(((n6) this.f16027a[i10]).f16041a);
            if (iCompareTo > 0) {
                return -(i4 + 1);
            }
            if (iCompareTo == 0) {
                return i10;
            }
        }
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int iCompareTo2 = comparable.compareTo(((n6) this.f16027a[i12]).f16041a);
            if (iCompareTo2 < 0) {
                i10 = i12 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -(i11 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f16031e == null) {
            this.f16031e = new androidx.datastore.preferences.protobuf.c1(this, 2);
        }
        return this.f16031e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6)) {
            return super.equals(obj);
        }
        m6 m6Var = (m6) obj;
        int size = size();
        if (size == m6Var.size()) {
            int i4 = this.f16028b;
            if (i4 != m6Var.f16028b) {
                return entrySet().equals(m6Var.entrySet());
            }
            for (int i10 = 0; i10 < i4; i10++) {
                if (d(i10).equals(m6Var.d(i10))) {
                }
            }
            if (i4 != size) {
                return this.f16029c.equals(m6Var.f16029c);
            }
            return true;
        }
        return false;
    }

    public final Object f(int i4) {
        h();
        Object[] objArr = this.f16027a;
        Object obj = ((n6) objArr[i4]).f16042b;
        System.arraycopy(objArr, i4 + 1, objArr, i4, (this.f16028b - i4) - 1);
        this.f16028b--;
        if (!this.f16029c.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f16027a;
            int i10 = this.f16028b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i10] = new n6(this, (Comparable) entry.getKey(), entry.getValue());
            this.f16028b++;
            it.remove();
        }
        return obj;
    }

    public final SortedMap g() {
        h();
        if (this.f16029c.isEmpty() && !(this.f16029c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f16029c = treeMap;
            this.f16032f = treeMap.descendingMap();
        }
        return (SortedMap) this.f16029c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((n6) this.f16027a[iE]).f16042b : this.f16029c.get(comparable);
    }

    public final void h() {
        if (this.f16030d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i4 = this.f16028b;
        int iHashCode = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode += this.f16027a[i10].hashCode();
        }
        return this.f16029c.size() > 0 ? this.f16029c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return f(iE);
        }
        if (this.f16029c.isEmpty()) {
            return null;
        }
        return this.f16029c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f16029c.size() + this.f16028b;
    }
}

package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f17445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f17447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c1 f17449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f17450f;

    public m2() {
        Map map = Collections.EMPTY_MAP;
        this.f17447c = map;
        this.f17450f = map;
    }

    public final n2 a(int i4) {
        if (i4 < this.f17446b) {
            return (n2) this.f17445a[i4];
        }
        throw new ArrayIndexOutOfBoundsException(i4);
    }

    public final Set c() {
        return this.f17447c.isEmpty() ? Collections.EMPTY_SET : this.f17447c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (this.f17446b != 0) {
            this.f17445a = null;
            this.f17446b = 0;
        }
        if (this.f17447c.isEmpty()) {
            return;
        }
        this.f17447c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f17447c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((n2) this.f17445a[iF]).setValue(obj);
        }
        g();
        if (this.f17445a == null) {
            this.f17445a = new Object[16];
        }
        int i4 = -(iF + 1);
        if (i4 >= 16) {
            return h().put(comparable, obj);
        }
        if (this.f17446b == 16) {
            n2 n2Var = (n2) this.f17445a[15];
            this.f17446b = 15;
            h().put(n2Var.f17472a, n2Var.f17473b);
        }
        Object[] objArr = this.f17445a;
        int length = objArr.length;
        System.arraycopy(objArr, i4, objArr, i4 + 1, 15 - i4);
        this.f17445a[i4] = new n2(this, comparable, obj);
        this.f17446b++;
        return null;
    }

    public final Object e(int i4) {
        g();
        Object[] objArr = this.f17445a;
        Object obj = ((n2) objArr[i4]).f17473b;
        System.arraycopy(objArr, i4 + 1, objArr, i4, (this.f17446b - i4) - 1);
        this.f17446b--;
        if (!this.f17447c.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            Object[] objArr2 = this.f17445a;
            int i10 = this.f17446b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i10] = new n2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f17446b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f17449e == null) {
            this.f17449e = new androidx.datastore.preferences.protobuf.c1(this, 3);
        }
        return this.f17449e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return super.equals(obj);
        }
        m2 m2Var = (m2) obj;
        int size = size();
        if (size == m2Var.size()) {
            int i4 = this.f17446b;
            if (i4 != m2Var.f17446b) {
                return entrySet().equals(m2Var.entrySet());
            }
            for (int i10 = 0; i10 < i4; i10++) {
                if (a(i10).equals(m2Var.a(i10))) {
                }
            }
            if (i4 != size) {
                return this.f17447c.equals(m2Var.f17447c);
            }
            return true;
        }
        return false;
    }

    public final int f(Comparable comparable) {
        int i4 = this.f17446b;
        int i10 = i4 - 1;
        int i11 = 0;
        if (i10 >= 0) {
            int iCompareTo = comparable.compareTo(((n2) this.f17445a[i10]).f17472a);
            if (iCompareTo > 0) {
                return -(i4 + 1);
            }
            if (iCompareTo == 0) {
                return i10;
            }
        }
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int iCompareTo2 = comparable.compareTo(((n2) this.f17445a[i12]).f17472a);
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

    public final void g() {
        if (this.f17448d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((n2) this.f17445a[iF]).f17473b : this.f17447c.get(comparable);
    }

    public final SortedMap h() {
        g();
        if (this.f17447c.isEmpty() && !(this.f17447c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f17447c = treeMap;
            this.f17450f = treeMap.descendingMap();
        }
        return (SortedMap) this.f17447c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i4 = this.f17446b;
        int iHashCode = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode += this.f17445a[i10].hashCode();
        }
        return this.f17447c.size() > 0 ? this.f17447c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return e(iF);
        }
        if (this.f17447c.isEmpty()) {
            return null;
        }
        return this.f17447c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f17447c.size() + this.f17446b;
    }
}

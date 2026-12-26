package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 extends AbstractMap {
    public static final /* synthetic */ int C = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f17981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f17983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile androidx.datastore.preferences.protobuf.c1 f17985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f17986f;

    public e3() {
        Map map = Collections.EMPTY_MAP;
        this.f17983c = map;
        this.f17986f = map;
    }

    public final Set a() {
        return this.f17983c.isEmpty() ? Collections.EMPTY_SET : this.f17983c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        h();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((f3) this.f17981a[iE]).setValue(obj);
        }
        h();
        if (this.f17981a == null) {
            this.f17981a = new Object[16];
        }
        int i4 = -(iE + 1);
        if (i4 >= 16) {
            return g().put(comparable, obj);
        }
        if (this.f17982b == 16) {
            f3 f3Var = (f3) this.f17981a[15];
            this.f17982b = 15;
            g().put(f3Var.f17989a, f3Var.f17990b);
        }
        Object[] objArr = this.f17981a;
        int length = objArr.length;
        System.arraycopy(objArr, i4, objArr, i4 + 1, 15 - i4);
        this.f17981a[i4] = new f3(this, comparable, obj);
        this.f17982b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        h();
        if (this.f17982b != 0) {
            this.f17981a = null;
            this.f17982b = 0;
        }
        if (this.f17983c.isEmpty()) {
            return;
        }
        this.f17983c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f17983c.containsKey(comparable);
    }

    public final f3 d(int i4) {
        if (i4 < this.f17982b) {
            return (f3) this.f17981a[i4];
        }
        throw new ArrayIndexOutOfBoundsException(i4);
    }

    public final int e(Comparable comparable) {
        int i4 = this.f17982b;
        int i10 = i4 - 1;
        int i11 = 0;
        if (i10 >= 0) {
            int iCompareTo = comparable.compareTo(((f3) this.f17981a[i10]).f17989a);
            if (iCompareTo > 0) {
                return -(i4 + 1);
            }
            if (iCompareTo == 0) {
                return i10;
            }
        }
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int iCompareTo2 = comparable.compareTo(((f3) this.f17981a[i12]).f17989a);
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
        if (this.f17985e == null) {
            this.f17985e = new androidx.datastore.preferences.protobuf.c1(this, 5);
        }
        return this.f17985e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return super.equals(obj);
        }
        e3 e3Var = (e3) obj;
        int size = size();
        if (size == e3Var.size()) {
            int i4 = this.f17982b;
            if (i4 != e3Var.f17982b) {
                return entrySet().equals(e3Var.entrySet());
            }
            for (int i10 = 0; i10 < i4; i10++) {
                if (d(i10).equals(e3Var.d(i10))) {
                }
            }
            if (i4 != size) {
                return this.f17983c.equals(e3Var.f17983c);
            }
            return true;
        }
        return false;
    }

    public final Object f(int i4) {
        h();
        Object[] objArr = this.f17981a;
        Object obj = ((f3) objArr[i4]).f17990b;
        System.arraycopy(objArr, i4 + 1, objArr, i4, (this.f17982b - i4) - 1);
        this.f17982b--;
        if (!this.f17983c.isEmpty()) {
            Iterator it = g().entrySet().iterator();
            Object[] objArr2 = this.f17981a;
            int i10 = this.f17982b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i10] = new f3(this, (Comparable) entry.getKey(), entry.getValue());
            this.f17982b++;
            it.remove();
        }
        return obj;
    }

    public final SortedMap g() {
        h();
        if (this.f17983c.isEmpty() && !(this.f17983c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f17983c = treeMap;
            this.f17986f = treeMap.descendingMap();
        }
        return (SortedMap) this.f17983c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((f3) this.f17981a[iE]).f17990b : this.f17983c.get(comparable);
    }

    public final void h() {
        if (this.f17984d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i4 = this.f17982b;
        int iHashCode = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            iHashCode += this.f17981a[i10].hashCode();
        }
        return this.f17983c.size() > 0 ? this.f17983c.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return f(iE);
        }
        if (this.f17983c.isEmpty()) {
            return null;
        }
        return this.f17983c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f17983c.size() + this.f17982b;
    }
}

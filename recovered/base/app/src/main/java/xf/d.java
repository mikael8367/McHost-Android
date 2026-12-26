package xf;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Map.Entry, lg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f36024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36026c;

    public d(e map, int i4) {
        m.f(map, "map");
        this.f36024a = map;
        this.f36025b = i4;
        this.f36026c = map.D;
    }

    public final void a() {
        if (this.f36024a.D != this.f36026c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m.a(entry.getKey(), getKey()) && m.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f36024a.f36027a[this.f36025b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f36024a.f36028b;
        m.c(objArr);
        return objArr[this.f36025b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        e eVar = this.f36024a;
        eVar.d();
        Object[] objArr = eVar.f36028b;
        if (objArr == null) {
            int length = eVar.f36027a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            eVar.f36028b = objArr;
        }
        int i4 = this.f36025b;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}

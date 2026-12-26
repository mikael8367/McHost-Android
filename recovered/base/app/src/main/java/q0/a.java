package q0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class a implements Map.Entry, lg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f30126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f30127b;

    public a(Object obj, Object obj2) {
        this.f30126a = obj;
        this.f30127b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && kotlin.jvm.internal.m.a(entry.getKey(), this.f30126a) && kotlin.jvm.internal.m.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f30126a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f30127b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f30126a;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f30126a);
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}

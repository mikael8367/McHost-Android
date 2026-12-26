package o;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f28508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f28509d;

    public c(Object obj, Object obj2) {
        this.f28506a = obj;
        this.f28507b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28506a.equals(cVar.f28506a) && this.f28507b.equals(cVar.f28507b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f28506a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f28507b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f28506a.hashCode() ^ this.f28507b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f28506a + "=" + this.f28507b;
    }
}

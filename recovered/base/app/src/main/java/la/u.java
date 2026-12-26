package la;

import com.google.android.gms.internal.play_billing.f0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient x f26586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Object[] f26587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f26588f;

    public u(x xVar, Object[] objArr, int i4) {
        this.f26586d = xVar;
        this.f26587e = objArr;
        this.f26588f = i4;
    }

    @Override // la.b
    public final int b(Object[] objArr) {
        return a().b(objArr);
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f26586d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // la.b
    public final boolean g() {
        return true;
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return a().listIterator(0);
    }

    @Override // la.i
    public final g k() {
        return new t(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26588f;
    }
}

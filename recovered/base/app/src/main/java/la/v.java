package la;

import com.google.android.gms.internal.play_billing.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient x f26589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient w f26590e;

    public v(x xVar, w wVar) {
        this.f26589d = xVar;
        this.f26590e = wVar;
    }

    @Override // la.i, la.b
    public final g a() {
        return this.f26590e;
    }

    @Override // la.b
    public final int b(Object[] objArr) {
        return this.f26590e.b(objArr);
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26589d.get(obj) != null;
    }

    @Override // la.b
    public final boolean g() {
        return true;
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return this.f26590e.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26589d.f26599f;
    }
}

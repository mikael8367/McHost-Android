package la;

import cf.th;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f26591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f26592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f26593e;

    public w(Object[] objArr, int i4, int i10) {
        this.f26591c = objArr;
        this.f26592d = i4;
        this.f26593e = i10;
    }

    @Override // la.b
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        th.k(i4, this.f26593e);
        Object obj = this.f26591c[(i4 * 2) + this.f26592d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26593e;
    }
}

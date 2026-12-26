package la;

import cf.th;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f26582e = new s(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f26583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f26584d;

    public s(Object[] objArr, int i4) {
        this.f26583c = objArr;
        this.f26584d = i4;
    }

    @Override // la.g, la.b
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f26583c;
        int i4 = this.f26584d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // la.b
    public final Object[] d() {
        return this.f26583c;
    }

    @Override // la.b
    public final int e() {
        return this.f26584d;
    }

    @Override // la.b
    public final int f() {
        return 0;
    }

    @Override // la.b
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        th.k(i4, this.f26584d);
        Object obj = this.f26583c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26584d;
    }
}

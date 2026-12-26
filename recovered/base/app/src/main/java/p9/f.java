package p9;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f29818e = new f(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f29819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f29820d;

    public f(Object[] objArr, int i4) {
        this.f29819c = objArr;
        this.f29820d = i4;
    }

    @Override // p9.a
    public final Object[] a() {
        return this.f29819c;
    }

    @Override // p9.a
    public final int b() {
        return 0;
    }

    @Override // p9.a
    public final int d() {
        return this.f29820d;
    }

    @Override // p9.e, p9.a
    public final int e(Object[] objArr) {
        Object[] objArr2 = this.f29819c;
        int i4 = this.f29820d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.a.o(i4, this.f29820d);
        Object obj = this.f29819c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29820d;
    }
}

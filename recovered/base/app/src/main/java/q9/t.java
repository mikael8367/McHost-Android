package q9;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f30439e = new t(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f30440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f30441d;

    public t(Object[] objArr, int i4) {
        this.f30440c = objArr;
        this.f30441d = i4;
    }

    @Override // q9.i, q9.e
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f30440c;
        int i4 = this.f30441d;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // q9.e
    public final int b() {
        return this.f30441d;
    }

    @Override // q9.e
    public final int d() {
        return 0;
    }

    @Override // q9.e
    public final Object[] f() {
        return this.f30440c;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        a.e(i4, this.f30441d);
        Object obj = this.f30440c[i4];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30441d;
    }
}

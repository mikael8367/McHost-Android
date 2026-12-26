package q9;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends k {
    public static final Object[] E;
    public static final u F;
    public final transient int C;
    public final transient int D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f30442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f30443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f30444f;

    static {
        Object[] objArr = new Object[0];
        E = objArr;
        F = new u(0, 0, 0, objArr, objArr);
    }

    public u(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f30442d = objArr;
        this.f30443e = i4;
        this.f30444f = objArr2;
        this.C = i10;
        this.D = i11;
    }

    @Override // q9.e
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f30442d;
        int i4 = this.D;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // q9.e
    public final int b() {
        return this.D;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f30444f;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i4 = iRotateLeft & this.C;
            Object obj2 = objArr[i4];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i4 + 1;
        }
    }

    @Override // q9.e
    public final int d() {
        return 0;
    }

    @Override // q9.e
    public final z e() {
        return g().listIterator(0);
    }

    @Override // q9.e
    public final Object[] f() {
        return this.f30442d;
    }

    @Override // q9.k
    public final i h() {
        return i.i(this.f30442d, this.D);
    }

    @Override // q9.k, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f30443e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.D;
    }
}

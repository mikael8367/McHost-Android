package la;

import com.google.android.gms.internal.play_billing.f0;
import kb.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends i {
    public static final Object[] E;
    public static final y F;
    public final transient int C;
    public final transient int D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f26600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f26601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Object[] f26602f;

    static {
        Object[] objArr = new Object[0];
        E = objArr;
        F = new y(0, 0, 0, objArr, objArr);
    }

    public y(int i4, int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f26600d = objArr;
        this.f26601e = i4;
        this.f26602f = objArr2;
        this.C = i10;
        this.D = i11;
    }

    @Override // la.b
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f26600d;
        int i4 = this.D;
        System.arraycopy(objArr2, 0, objArr, 0, i4);
        return i4;
    }

    @Override // la.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f26602f;
            if (objArr.length != 0) {
                int iM = a2.m(obj.hashCode());
                while (true) {
                    int i4 = iM & this.C;
                    Object obj2 = objArr[i4];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iM = i4 + 1;
                }
            }
        }
        return false;
    }

    @Override // la.b
    public final Object[] d() {
        return this.f26600d;
    }

    @Override // la.b
    public final int e() {
        return this.D;
    }

    @Override // la.b
    public final int f() {
        return 0;
    }

    @Override // la.b
    public final boolean g() {
        return false;
    }

    @Override // la.b
    /* JADX INFO: renamed from: h */
    public final f0 iterator() {
        return a().listIterator(0);
    }

    @Override // la.i, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f26601e;
    }

    @Override // la.i
    public final g k() {
        return g.i(this.f26600d, this.D);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.D;
    }
}

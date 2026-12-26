package ph;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends wf.e implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k[] f30040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f30041b;

    public x(k[] kVarArr, int[] iArr) {
        this.f30040a = kVarArr;
        this.f30041b = iArr;
    }

    @Override // wf.a
    public final int a() {
        return this.f30040a.length;
    }

    @Override // wf.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof k) {
            return super.contains((k) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i4) {
        return this.f30040a[i4];
    }

    @Override // wf.e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof k) {
            return super.indexOf((k) obj);
        }
        return -1;
    }

    @Override // wf.e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof k) {
            return super.lastIndexOf((k) obj);
        }
        return -1;
    }
}

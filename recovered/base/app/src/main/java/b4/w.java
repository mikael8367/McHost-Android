package b4;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f2003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f2004b;

    public w(int i4) {
        this.f2003a = new SparseArray(i4);
    }

    public final void a(z zVar, int i4, int i10) {
        int iA = zVar.a(i4);
        SparseArray sparseArray = this.f2003a;
        w wVar = sparseArray == null ? null : (w) sparseArray.get(iA);
        if (wVar == null) {
            wVar = new w(1);
            sparseArray.put(zVar.a(i4), wVar);
        }
        if (i10 > i4) {
            wVar.a(zVar, i4 + 1, i10);
        } else {
            wVar.f2004b = zVar;
        }
    }
}

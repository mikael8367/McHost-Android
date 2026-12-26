package q;

import wf.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f30125b;

    public w(v vVar) {
        this.f30125b = vVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30124a < this.f30125b.g();
    }

    @Override // wf.x
    public final int nextInt() {
        int i4 = this.f30124a;
        this.f30124a = i4 + 1;
        return this.f30125b.e(i4);
    }
}

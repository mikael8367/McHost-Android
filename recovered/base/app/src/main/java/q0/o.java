package q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30160d;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f30160d) {
            case 0:
                int i4 = this.f30159c;
                this.f30159c = i4 + 2;
                Object[] objArr = this.f30157a;
                return new a(objArr[i4], objArr[i4 + 1]);
            case 1:
                int i10 = this.f30159c;
                this.f30159c = i10 + 2;
                return this.f30157a[i10];
            default:
                int i11 = this.f30159c;
                this.f30159c = i11 + 2;
                return this.f30157a[i11 + 1];
        }
    }
}

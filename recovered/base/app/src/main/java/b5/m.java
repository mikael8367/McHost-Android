package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m implements e0, androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2079b;

    public /* synthetic */ m(Object obj, int i4) {
        this.f2078a = i4;
        this.f2079b = obj;
    }

    @Override // b5.e0
    public final g5.a b() {
        switch (this.f2078a) {
            case 0:
                return ((r) this.f2079b).f2099b;
            default:
                return ((d0) this.f2079b).f2039b;
        }
    }

    @Override // androidx.room.x
    public final Object d(String str, kg.c cVar, cg.c cVar2) {
        switch (this.f2078a) {
            case 0:
                return ((r) this.f2079b).d(str, cVar, cVar2);
            default:
                return ((d0) this.f2079b).d(str, cVar, cVar2);
        }
    }
}

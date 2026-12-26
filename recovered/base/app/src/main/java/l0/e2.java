package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f1 f26261b;

    public /* synthetic */ e2(f1 f1Var, int i4) {
        this.f26260a = i4;
        this.f26261b = f1Var;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        switch (this.f26260a) {
            case 0:
                this.f26261b.setValue(obj);
                break;
            default:
                this.f26261b.setValue(obj);
                break;
        }
        return vf.r.f34459a;
    }
}

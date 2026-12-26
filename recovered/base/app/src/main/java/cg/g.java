package cg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends a {
    public g(ag.c cVar) {
        super(cVar);
        if (cVar != null && cVar.getContext() != ag.i.f965a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // ag.c
    public final ag.h getContext() {
        return ag.i.f965a;
    }
}

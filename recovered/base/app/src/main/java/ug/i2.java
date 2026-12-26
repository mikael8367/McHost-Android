package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f33562b = 0;

    static {
        new i2();
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        m2 m2Var = (m2) hVar.get(m2.f33577b);
        if (m2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        m2Var.f33578a = true;
    }

    @Override // ug.y
    public final y o0(int i4) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // ug.y
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}

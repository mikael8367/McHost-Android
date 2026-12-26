package ug;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f33571a;

    public l0(Throwable th2, y yVar, ag.h hVar) {
        super("Coroutine dispatcher " + yVar + " threw an exception, context = " + hVar, th2);
        this.f33571a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f33571a;
    }
}

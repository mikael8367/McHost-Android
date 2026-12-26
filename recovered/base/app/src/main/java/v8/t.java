package v8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f34242e;

    public /* synthetic */ t(p pVar) {
        super(null, false, null);
        this.f34242e = pVar;
    }

    @Override // v8.u
    public final String a() {
        try {
            return (String) this.f34242e.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}

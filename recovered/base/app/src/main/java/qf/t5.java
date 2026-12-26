package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t5 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u5 f31027a;

    public /* synthetic */ t5(u5 u5Var, Exception exc, int i4) {
        this(u5Var, "", (i4 & 4) != 0 ? null : exc);
    }

    public t5(u5 u5Var, String str, Throwable th2) {
        super(u5Var.name(), th2);
        this.f31027a = u5Var;
    }
}

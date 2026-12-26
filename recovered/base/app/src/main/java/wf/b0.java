package wf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f35039e;

    public b0(c0 c0Var) {
        this.f35039e = c0Var;
        this.f35037c = c0Var.f35044d;
        this.f35038d = c0Var.f35043c;
    }

    @Override // wf.b
    public final void a() {
        int i4 = this.f35037c;
        if (i4 == 0) {
            this.f35035a = 2;
            return;
        }
        c0 c0Var = this.f35039e;
        Object[] objArr = c0Var.f35041a;
        int i10 = this.f35038d;
        this.f35036b = objArr[i10];
        this.f35035a = 1;
        this.f35038d = (i10 + 1) % c0Var.f35042b;
        this.f35037c = i4 - 1;
    }
}

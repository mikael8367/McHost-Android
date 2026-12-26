package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f27217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f27218c;

    public /* synthetic */ n(kg.c cVar, int i4, int i10) {
        this.f27216a = i10;
        this.f27217b = cVar;
        this.f27218c = i4;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27216a) {
            case 0:
                this.f27217b.invoke(Integer.valueOf(this.f27218c - 1));
                break;
            case 1:
                this.f27217b.invoke(Integer.valueOf(this.f27218c));
                break;
            case 2:
                this.f27217b.invoke(Integer.valueOf(this.f27218c + 1));
                break;
            case 3:
                this.f27217b.invoke(String.valueOf(this.f27218c));
                break;
            case 4:
                this.f27217b.invoke(Integer.valueOf(this.f27218c - 1));
                break;
            case 5:
                this.f27217b.invoke(Integer.valueOf(this.f27218c + 1));
                break;
            case 6:
                this.f27217b.invoke(Integer.valueOf(this.f27218c));
                break;
            default:
                this.f27217b.invoke(Integer.valueOf(this.f27218c));
                break;
        }
        return vf.r.f34459a;
    }
}

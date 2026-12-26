package tg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f33015b = new g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33016a;

    public /* synthetic */ g(int i4) {
        this.f33016a = i4;
    }

    @Override // tg.h
    public f a() {
        return new f(d.b());
    }

    public String toString() {
        switch (this.f33016a) {
            case 0:
                int i4 = d.f33013b;
                return "TimeSource(System.nanoTime())";
            default:
                return super.toString();
        }
    }
}

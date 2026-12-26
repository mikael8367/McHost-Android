package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26362b;

    public /* synthetic */ n(Object obj, int i4) {
        this.f26361a = i4;
        this.f26362b = obj;
    }

    public final void a() {
        switch (this.f26361a) {
            case 0:
                ((o) this.f26362b).f26388z--;
                break;
            default:
                ((v0.v) this.f26362b).j--;
                break;
        }
    }

    public final void b() {
        switch (this.f26361a) {
            case 0:
                ((o) this.f26362b).f26388z++;
                break;
            default:
                ((v0.v) this.f26362b).j++;
                break;
        }
    }
}

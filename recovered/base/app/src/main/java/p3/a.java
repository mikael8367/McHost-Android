package p3;

import j3.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f29619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f29620c;

    public /* synthetic */ a(c cVar, e eVar, int i4) {
        this.f29618a = i4;
        this.f29619b = cVar;
        this.f29620c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29618a) {
            case 0:
                this.f29619b.d().a(this.f29620c);
                break;
            case 1:
                this.f29619b.d().a(this.f29620c);
                break;
            default:
                this.f29619b.d().a(this.f29620c);
                break;
        }
    }
}

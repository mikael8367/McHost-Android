package zc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f37187a;

    public g(h hVar) {
        this.f37187a = hVar;
    }

    public final void a() {
        h hVar = this.f37187a;
        synchronized (hVar) {
            hVar.f37193d = true;
        }
        this.f37187a.g();
    }
}

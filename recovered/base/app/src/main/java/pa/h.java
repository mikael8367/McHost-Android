package pa;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f29858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ListenableFuture f29859b;

    public h(r rVar, ListenableFuture listenableFuture) {
        this.f29858a = rVar;
        this.f29859b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f29858a.f29878a != this) {
            return;
        }
        if (r.f29877f.g(this.f29858a, this, r.j(this.f29859b))) {
            r.g(this.f29858a);
        }
    }
}

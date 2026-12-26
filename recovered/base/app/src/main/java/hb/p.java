package hb;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f23312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f23313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23314c;

    public /* synthetic */ p(s sVar, long j, String str) {
        this.f23312a = sVar;
        this.f23313b = j;
        this.f23314c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        final s sVar = this.f23312a;
        ib.b bVar = sVar.f23332o.f23722b;
        final long j = this.f23313b;
        final String str = this.f23314c;
        return bVar.a(new Runnable() { // from class: hb.q
            @Override // java.lang.Runnable
            public final void run() {
                n nVar = sVar.f23325g;
                u uVar = nVar.f23305n;
                if (uVar == null || !uVar.f23344e.get()) {
                    ((jb.d) nVar.f23301i.f24929b).i(j, str);
                }
            }
        });
    }
}

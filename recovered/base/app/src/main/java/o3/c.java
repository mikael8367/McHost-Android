package o3;

import i3.f;
import j3.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f28532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f28533c;

    public /* synthetic */ c(f fVar, e eVar, int i4) {
        this.f28531a = i4;
        this.f28532b = fVar;
        this.f28533c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28531a) {
            case 0:
                this.f28532b.a(this.f28533c);
                break;
            default:
                Object cVar = this.f28533c;
                if (cVar == null) {
                    cVar = new j3.c("No provider data returned", 3);
                }
                this.f28532b.a(cVar);
                break;
        }
    }
}

package r5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f31478b;

    public /* synthetic */ p(AtomicBoolean atomicBoolean, int i4) {
        this.f31477a = i4;
        this.f31478b = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31477a) {
            case 0:
                this.f31478b.set(true);
                break;
            default:
                this.f31478b.set(true);
                break;
        }
    }
}

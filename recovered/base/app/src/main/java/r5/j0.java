package r5;

import androidx.work.Worker;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Worker f31468b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(Worker worker, int i4) {
        super(0);
        this.f31467a = i4;
        this.f31468b = worker;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31467a) {
            case 0:
                return this.f31468b.getForegroundInfo();
            default:
                return this.f31468b.doWork();
        }
    }
}

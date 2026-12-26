package t1;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f32550b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(e0 e0Var, int i4) {
        super(1);
        this.f32549a = i4;
        this.f32550b = e0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f32549a) {
            case 0:
                e0 e0Var = this.f32550b;
                return Boolean.valueOf(e0Var.f32556d.getParent().requestSendAccessibilityEvent(e0Var.f32556d, (AccessibilityEvent) obj));
            default:
                y1 y1Var = (y1) obj;
                if (y1Var.f32743b.contains(y1Var)) {
                    e0 e0Var2 = this.f32550b;
                    e0Var2.f32556d.getSnapshotObserver().a(y1Var, e0Var2.f32564k0, new a0.g(22, y1Var, e0Var2));
                }
                return vf.r.f34459a;
        }
    }
}

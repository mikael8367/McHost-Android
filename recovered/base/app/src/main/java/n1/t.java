package n1;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f28343b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(u uVar, int i4) {
        super(1);
        this.f28342a = i4;
        this.f28343b = uVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f28342a) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                v vVar = this.f28343b.f28344a;
                if (vVar != null) {
                    vVar.invoke(motionEvent);
                    return vf.r.f34459a;
                }
                kotlin.jvm.internal.m.l("onTouchEvent");
                throw null;
            default:
                MotionEvent motionEvent2 = (MotionEvent) obj;
                v vVar2 = this.f28343b.f28344a;
                if (vVar2 != null) {
                    vVar2.invoke(motionEvent2);
                    return vf.r.f34459a;
                }
                kotlin.jvm.internal.m.l("onTouchEvent");
                throw null;
        }
    }
}

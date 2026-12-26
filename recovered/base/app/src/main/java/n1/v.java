package n1;

import android.view.MotionEvent;
import s1.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2.n f28349b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(p2.n nVar, int i4) {
        super(1);
        this.f28348a = i4;
        this.f28349b = nVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.f28348a) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                p2.n nVar = this.f28349b;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = nVar.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = nVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
            default:
                b1 b1Var = (b1) obj;
                t1.s sVar = b1Var instanceof t1.s ? (t1.s) b1Var : null;
                p2.n nVar2 = this.f28349b;
                if (sVar != null) {
                    a0.g gVar = new a0.g(21, sVar, nVar2);
                    n0.f fVar = sVar.J0;
                    if (!fVar.g(gVar)) {
                        fVar.b(gVar);
                    }
                }
                nVar2.removeAllViewsInLayout();
                return vf.r.f34459a;
        }
    }
}

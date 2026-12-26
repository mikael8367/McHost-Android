package q2;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f30278b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(u uVar, int i4) {
        super(1);
        this.f30277a = i4;
        this.f30278b = uVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f30277a) {
            case 0:
                q1.r rVarG = ((q1.r) obj).G();
                kotlin.jvm.internal.m.c(rVarG);
                this.f30278b.l(rVarG);
                break;
            case 1:
                m2.k kVar = new m2.k(((m2.k) obj).f28117a);
                u uVar = this.f30278b;
                uVar.m346setPopupContentSizefhxjrPA(kVar);
                uVar.m();
                break;
            default:
                kg.a aVar = (kg.a) obj;
                u uVar2 = this.f30278b;
                Handler handler = uVar2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    aVar.invoke();
                } else {
                    Handler handler2 = uVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new p2.a(2, aVar));
                    }
                }
                break;
        }
        return vf.r.f34459a;
    }
}

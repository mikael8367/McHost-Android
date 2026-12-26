package v;

import android.view.View;
import cf.sj;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f33666c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a2(int i4, Object obj, Object obj2) {
        super(1);
        this.f33664a = i4;
        this.f33665b = obj;
        this.f33666c = obj2;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        vf.r rVar;
        int i4 = this.f33664a;
        vf.r rVar2 = vf.r.f34459a;
        Object obj2 = this.f33666c;
        Object obj3 = this.f33665b;
        switch (i4) {
            case 0:
                ((Number) obj).longValue();
                b2 b2Var = (b2) obj3;
                float f10 = b2Var.f33678e;
                b2Var.f33678e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                ((kg.c) obj2).invoke(Float.valueOf(f10));
                return rVar2;
            case 1:
                if (kotlin.jvm.internal.m.a((String) obj, ((File) obj3).getName())) {
                    sj.w((wg.u) obj2, rVar2);
                }
                return rVar2;
            case 2:
                Throwable th2 = (Throwable) obj;
                ((u.c) obj3).invoke(th2);
                wg.h hVar = (wg.h) ((we.m) obj2).f35033c;
                hVar.k(th2, false);
                do {
                    Object objA = wg.o.a(hVar.b());
                    if (objA != null) {
                        ((w3.j0) objA).f34583b.U(th2 == null ? new CancellationException("DataStore scope was cancelled before updateData could complete") : th2);
                        rVar = rVar2;
                    } else {
                        rVar = null;
                    }
                } while (rVar != null);
                return rVar2;
            case 3:
                w5.c it = (w5.c) obj;
                kotlin.jvm.internal.m.f(it, "it");
                ((ug.b2) obj3).cancel(null);
                ((wg.t) ((wg.u) obj2)).f(it);
                return rVar2;
            case 4:
                x.i1 i1Var = (x.i1) obj3;
                View view = (View) obj2;
                x.h0 h0Var = i1Var.f35203u;
                if (i1Var.f35202t == 0) {
                    Field field = e3.e0.f20544a;
                    e3.y.g(view, h0Var);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(h0Var);
                    e3.e0.f(view, h0Var);
                }
                i1Var.f35202t++;
                return new d0.q1(11, i1Var, view);
            case 5:
                z.f0 f0Var = (z.f0) obj3;
                f0Var.f36823c.remove(obj2);
                return new d0.q1(12, f0Var, obj2);
            default:
                return ((ue.u) obj3).invoke(((List) obj2).get(((Number) obj).intValue()));
        }
    }
}

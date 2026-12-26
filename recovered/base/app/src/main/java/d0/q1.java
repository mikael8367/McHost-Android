package d0;

import android.content.Context;
import android.view.View;
import com.google.firebase.auth.FirebaseAuth;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import l0.h2;
import lf.p4;
import qf.h5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements l0.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19183c;

    public /* synthetic */ q1(int i4, Object obj, Object obj2) {
        this.f19181a = i4;
        this.f19182b = obj;
        this.f19183c = obj2;
    }

    @Override // l0.c0
    public final void a() {
        int i4 = this.f19181a;
        Object obj = this.f19183c;
        Object obj2 = this.f19182b;
        switch (i4) {
            case 0:
                l0.t0 t0Var = (l0.t0) obj2;
                w.m mVar = (w.m) t0Var.getValue();
                if (mVar != null) {
                    w.l lVar = new w.l(mVar);
                    w.k kVar = (w.k) obj;
                    if (kVar != null) {
                        kVar.b(lVar);
                    }
                    t0Var.setValue(null);
                }
                break;
            case 1:
                ((FirebaseAuth) obj2).f18326c.remove((bf.f1) obj);
                break;
            case 2:
                ((d.o) obj2).getLifecycle().c((g.d) obj);
                break;
            case 3:
                h5 h5Var = (h5) obj2;
                String key = (String) obj;
                h5Var.getClass();
                kotlin.jvm.internal.m.f(key, "key");
                h5Var.e(new p4(2, h5Var, key, false));
                break;
            case 4:
                ((r4.k) obj2).D.c((s4.j) obj);
                break;
            case 5:
                Iterator it = ((List) ((h2) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((s4.i) obj).b().b((r4.k) it.next());
                }
                break;
            case 6:
                ((t.d0) obj2).f32357a.l((t.b0) obj);
                break;
            case 7:
                ((t.y0) obj2).f32487i.remove((t.y0) obj);
                break;
            case 8:
                t.y0 y0Var = (t.y0) obj2;
                t.s0 s0Var = (t.s0) ((t.t0) obj).f32459b.getValue();
                if (s0Var != null) {
                    y0Var.f32486h.remove(s0Var.f32454a);
                }
                break;
            case 9:
                ((t.y0) obj2).f32486h.remove((t.w0) obj);
                break;
            case 10:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((t1.m0) obj);
                break;
            case 11:
                x.i1 i1Var = (x.i1) obj2;
                View view = (View) obj;
                int i10 = i1Var.f35202t - 1;
                i1Var.f35202t = i10;
                if (i10 == 0) {
                    Field field = e3.e0.f20544a;
                    e3.y.g(view, null);
                    e3.e0.f(view, null);
                    view.removeOnAttachStateChangeListener(i1Var.f35203u);
                }
                break;
            default:
                ((z.f0) obj2).f36823c.add(obj);
                break;
        }
    }
}

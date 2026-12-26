package t1;

import android.view.View;
import android.view.ViewGroup;
import cf.pj;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f32733a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.Collection] */
    public static final u2 a(a aVar, l0.r rVar, t0.a aVar2) {
        s sVar;
        l0.t tVar;
        u2 u2Var;
        Object[] objArr = 0;
        if (j1.f32592a.compareAndSet(false, true)) {
            wg.h hVarC = pj.c(1, 6, null);
            ug.e0.D(ug.e0.b((ag.h) q0.H.getValue()), null, null, new gf.m1((Object) hVarC, (ag.c) (objArr == true ? 1 : 0), 28), 3);
            b0.d dVar = new b0.d(hVarC, 29);
            synchronized (v0.m.f33947b) {
                v0.m.f33953h = wf.m.B0(v0.m.f33953h, dVar);
            }
            v0.m.a();
        }
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof s) {
                sVar = (s) childAt;
            }
            if (sVar == null) {
                sVar = new s(aVar.getContext(), rVar.g());
                aVar.addView(sVar.getView(), f32733a);
            }
            tVar = new l0.t(rVar, new k9.e(sVar.getRoot()));
            Object tag = sVar.getView().getTag(R.id.wrapped_composition_tag);
            u2Var = tag instanceof u2 ? (u2) tag : null;
            if (u2Var == null) {
                u2Var = new u2(sVar, tVar);
                sVar.getView().setTag(R.id.wrapped_composition_tag, u2Var);
            }
            u2Var.b(aVar2);
            return u2Var;
        }
        aVar.removeAllViews();
        sVar = null;
        if (sVar == null) {
            sVar = new s(aVar.getContext(), rVar.g());
            aVar.addView(sVar.getView(), f32733a);
        }
        tVar = new l0.t(rVar, new k9.e(sVar.getRoot()));
        Object tag2 = sVar.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof u2) {
        }
        if (u2Var == null) {
            u2Var = new u2(sVar, tVar);
            sVar.getView().setTag(R.id.wrapped_composition_tag, u2Var);
        }
        u2Var.b(aVar2);
        return u2Var;
    }
}

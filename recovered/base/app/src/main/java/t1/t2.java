package t1;

import af.t3;
import android.view.View;
import com.fatfrog.mchost.R;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u2 f32713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f32714c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t2(u2 u2Var, kg.e eVar, int i4) {
        super(2);
        this.f32712a = i4;
        this.f32713b = u2Var;
        this.f32714c = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f32712a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    n0.a(this.f32713b.f32718a, this.f32714c, oVar, 8);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    u2 u2Var = this.f32713b;
                    s sVar = u2Var.f32718a;
                    Object tag = sVar.getTag(R.id.inspection_slot_table_set);
                    ag.c cVar = null;
                    Set set = (!(tag instanceof Set) || ((tag instanceof lg.a) && !(tag instanceof lg.e))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = sVar.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof lg.a) && !(tag2 instanceof lg.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(oVar2.f26366c);
                        oVar2.f26378p = true;
                        oVar2.B = true;
                    }
                    l0.p.h(sVar, new t3(u2Var, cVar, 20), oVar2);
                    l0.p.a(w0.b.f34487a.a(set), t0.f.b(oVar2, -1193460702, new t2(u2Var, this.f32714c, 0)), oVar2, 56);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

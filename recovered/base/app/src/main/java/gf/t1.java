package gf;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f22767d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(l2 l2Var, int i4, long j, ag.c cVar) {
        super(2, cVar);
        this.f22765b = l2Var;
        this.f22766c = i4;
        this.f22767d = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new t1(this.f22765b, this.f22766c, this.f22767d, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t1) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objI;
        vf.r rVar = vf.r.f34459a;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f22764a;
        if (i4 == 0) {
            n5.y(obj);
            this.f22764a = 1;
            if (ug.e0.n(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        if (((Boolean) this.f22765b.C0.getValue()).booleanValue()) {
            l2 l2Var = this.f22765b;
            if (l2Var.E1 == this.f22766c && l2Var.F1 == this.f22767d) {
                xg.h1 h1Var = l2Var.C0;
                Boolean bool = Boolean.FALSE;
                h1Var.getClass();
                h1Var.k(null, bool);
                this.f22765b.F1 = 0L;
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_37c4df49ce);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Google sign-in returned without a usable account. Try again. If this repeats in the Google Play build after choosing an account, Google rejected this app build. Check Firebase and Google Cloud OAuth for com.fatfrog.mchost, including the Play App Signing SHA certificates.";
                    }
                } else {
                    str = "Google sign-in returned without a usable account. Try again. If this repeats in the Google Play build after choosing an account, Google rejected this app build. Check Firebase and Google Cloud OAuth for com.fatfrog.mchost, including the Play App Signing SHA certificates.";
                }
                this.f22765b.i("[McHost] ".concat(str));
                this.f22765b.g0(str);
            }
        }
        return rVar;
    }
}

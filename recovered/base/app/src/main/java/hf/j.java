package hf;

import android.content.Context;
import android.content.SharedPreferences;
import cf.n5;
import com.fatfrog.mchost.R;
import kf.h0;
import l0.i2;
import l0.t0;
import lf.x6;
import qf.b3;
import qf.w4;
import ug.c0;
import vf.r;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f23415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f23416c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Context context, t0 t0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f23414a = i4;
        this.f23416c = context;
        this.f23415b = t0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f23414a) {
            case 0:
                return new j(this.f23416c, this.f23415b, cVar, 0);
            case 1:
                return new j(this.f23415b, this.f23416c, cVar);
            case 2:
                return new j(this.f23416c, this.f23415b, cVar, 2);
            default:
                return new j(this.f23416c, this.f23415b, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f23414a) {
            case 0:
                j jVar = (j) create(c0Var, cVar);
                r rVar = r.f34459a;
                jVar.invokeSuspend(rVar);
                return rVar;
            case 1:
                j jVar2 = (j) create(c0Var, cVar);
                r rVar2 = r.f34459a;
                jVar2.invokeSuspend(rVar2);
                return rVar2;
            case 2:
                j jVar3 = (j) create(c0Var, cVar);
                r rVar3 = r.f34459a;
                jVar3.invokeSuspend(rVar3);
                return rVar3;
            default:
                j jVar4 = (j) create(c0Var, cVar);
                r rVar4 = r.f34459a;
                jVar4.invokeSuspend(rVar4);
                return rVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        String str;
        Object objI;
        switch (this.f23414a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                w4 w4Var = w4.f31098a;
                Context context = this.f23416c;
                kotlin.jvm.internal.m.f(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("retention_signals", 0);
                if (sharedPreferences.getBoolean("moment_uncounted", false)) {
                    sharedPreferences.edit().putBoolean("moment_uncounted", false).apply();
                    ((kg.a) this.f23415b.getValue()).invoke();
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                t0 t0Var = this.f23415b;
                i2 i2Var = h0.f25966a;
                Long l10 = (Long) t0Var.getValue();
                if (l10 != null) {
                    Context context2 = this.f23416c;
                    long jLongValue = l10.longValue();
                    h1 h1Var = b3.f30540a;
                    kotlin.jvm.internal.m.f(context2, "context");
                    context2.getSharedPreferences("premium_nudge", 0).edit().putLong("timed_premium_end", jLongValue).apply();
                }
                break;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                t0 t0Var2 = this.f23415b;
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI = context3.getString(R.string.premium_nudge_ads_title);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Play without ads";
                    }
                } else {
                    str = "Play without ads";
                }
                i2 i2Var2 = h0.f25966a;
                t0Var2.setValue(str);
                h1 h1Var2 = b3.f30540a;
                b3.a(this.f23416c);
                break;
            default:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                this.f23415b.setValue(Boolean.valueOf(x6.D(this.f23416c)));
                break;
        }
        return r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(t0 t0Var, Context context, ag.c cVar) {
        super(2, cVar);
        this.f23414a = 1;
        this.f23415b = t0Var;
        this.f23416c = context;
    }
}

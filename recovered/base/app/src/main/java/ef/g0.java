package ef;

import android.content.Context;
import cf.n5;
import gf.l2;
import java.util.Set;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l2 f20963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(boolean z2, l2 l2Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f20961a = i4;
        this.f20962b = z2;
        this.f20963c = l2Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20961a) {
            case 0:
                return new g0(this.f20962b, this.f20963c, cVar, 0);
            case 1:
                return new g0(this.f20962b, this.f20963c, cVar, 1);
            default:
                return new g0(this.f20962b, this.f20963c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20961a) {
            case 0:
                g0 g0Var = (g0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                g0Var.invokeSuspend(rVar);
                return rVar;
            case 1:
                g0 g0Var2 = (g0) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                g0Var2.invokeSuspend(rVar2);
                return rVar2;
            default:
                g0 g0Var3 = (g0) create(c0Var, cVar);
                vf.r rVar3 = vf.r.f34459a;
                g0Var3.invokeSuspend(rVar3);
                return rVar3;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f20961a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                if (this.f20962b) {
                    this.f20963c.W("offer_keep_playing_shown_asia");
                }
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                if (this.f20962b) {
                    this.f20963c.W("offer_pass_shown");
                }
                break;
            default:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                if (this.f20962b) {
                    l2 l2Var = this.f20963c;
                    Set set = l2.Q1;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Context context = l2Var.f22556a;
                    xg.h1 h1Var = l2Var.Y0;
                    Long l10 = (Long) l2Var.f22572f0.getValue();
                    if (l10 != null) {
                        long jLongValue = l10.longValue();
                        if (h1Var.getValue() == null && ((Boolean) l2Var.f22566d0.getValue()).booleanValue()) {
                            boolean z2 = qf.z.f31155a;
                            String str = ((ve.h) l2Var.f22575g1.getValue()).f34363e;
                            Set set2 = k.f21006a;
                            boolean zE = k.e((o3) l2Var.S0.f36175a.getValue());
                            kotlin.jvm.internal.m.f(context, "context");
                            long j = qf.z.d(context).getLong("shown_for", 0L);
                            Long l11 = (Long) qf.z.f31156b.getValue();
                            long jA = qf.z.a(context, str);
                            if (l11 != null) {
                                jA = l11.longValue();
                            }
                            Long l12 = (Long) qf.z.f31157c.getValue();
                            long jLongValue2 = l12 != null ? l12.longValue() : 0L;
                            if (l10.longValue() > jCurrentTimeMillis && l10.longValue() - jCurrentTimeMillis < 86400000 && l10.longValue() != j && jA < l10.longValue() - 60000 && zE && jLongValue2 <= l10.longValue() + 60000) {
                                qf.z.d(context).edit().putLong("shown_for", jLongValue).apply();
                                h1Var.k(null, l10);
                                l2Var.W("offer_trialend_shown");
                            }
                        }
                    }
                }
                break;
        }
        return vf.r.f34459a;
    }
}

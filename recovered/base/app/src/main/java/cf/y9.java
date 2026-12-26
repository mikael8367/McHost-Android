package cf;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y9 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f5345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5346c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y9(Object obj, long j, ag.c cVar, int i4) {
        super(2, cVar);
        this.f5344a = i4;
        this.f5346c = obj;
        this.f5345b = j;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f5344a) {
            case 0:
                return new y9((File) this.f5346c, this.f5345b, cVar, 0);
            default:
                return new y9((gf.l2) this.f5346c, this.f5345b, cVar, 1);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f5344a) {
            case 0:
                y9 y9Var = (y9) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                y9Var.invokeSuspend(rVar);
                return rVar;
            default:
                y9 y9Var2 = (y9) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                y9Var2.invokeSuspend(rVar2);
                return rVar2;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f5344a;
        vf.r rVar = vf.r.f34459a;
        long j = this.f5345b;
        Object obj2 = this.f5346c;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                hg.l.H((File) obj2, String.valueOf(j));
                break;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                gf.l2 l2Var = (gf.l2) obj2;
                Context context = l2Var.f22556a;
                kotlin.jvm.internal.m.f(context, "context");
                if (context.getSharedPreferences("returner_taste", 0).getLong("shown_ends_at", 0L) != j) {
                    context.getSharedPreferences("returner_taste", 0).edit().putLong("shown_ends_at", j).apply();
                    l2Var.W("taste_offer_shown");
                    l2Var.r();
                }
                break;
        }
        return rVar;
    }
}

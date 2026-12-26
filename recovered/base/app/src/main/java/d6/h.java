package d6;

import a6.r;
import android.content.Context;
import android.content.SharedPreferences;
import cf.n5;
import cf.p4;
import com.mcdroid.service.ServerProcess;
import df.j0;
import df.l4;
import ef.z1;
import gf.v;
import java.io.IOException;
import java.util.List;
import okhttp3.MediaType;
import ug.c0;
import wg.o;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19423b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(Object obj, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19422a = i4;
        this.f19423b = obj;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19422a) {
            case 0:
                return new h((r) this.f19423b, cVar, 0);
            case 1:
                return new h((ServerProcess) this.f19423b, cVar, 1);
            case 2:
                return new h((l4) this.f19423b, cVar, 2);
            case 3:
                return new h((z1) this.f19423b, cVar, 3);
            case 4:
                return new h((gd.g) this.f19423b, cVar, 4);
            case 5:
                return new h((v) this.f19423b, cVar, 5);
            case 6:
                return new h((h6.d) this.f19423b, cVar, 6);
            default:
                return new h((SharedPreferences) this.f19423b, cVar, 7);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19422a) {
            case 0:
                h hVar = (h) create((w5.c) obj, (ag.c) obj2);
                vf.r rVar = vf.r.f34459a;
                hVar.invokeSuspend(rVar);
                return rVar;
            case 1:
                return ((h) create((c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 2:
                h hVar2 = (h) create((c0) obj, (ag.c) obj2);
                vf.r rVar2 = vf.r.f34459a;
                hVar2.invokeSuspend(rVar2);
                return rVar2;
            case 3:
                h hVar3 = (h) create((c0) obj, (ag.c) obj2);
                vf.r rVar3 = vf.r.f34459a;
                hVar3.invokeSuspend(rVar3);
                return rVar3;
            case 4:
                return ((h) create((gd.g) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            case 5:
                h hVar4 = (h) create((c0) obj, (ag.c) obj2);
                vf.r rVar4 = vf.r.f34459a;
                hVar4.invokeSuspend(rVar4);
                return rVar4;
            case 6:
                return ((h) create((c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                h hVar5 = (h) create((c0) obj, (ag.c) obj2);
                vf.r rVar5 = vf.r.f34459a;
                hVar5.invokeSuspend(rVar5);
                return rVar5;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f19422a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                String str = i.f19424a;
                r rVar = (r) this.f19423b;
                r5.v.e().a(str, "Constraints changed for " + rVar);
                return vf.r.f34459a;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                return new o(((ServerProcess) this.f19423b).f18739f0.f(new j0("save-on", null)));
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                l4 l4Var = (l4) this.f19423b;
                MediaType mediaType = l4.K;
                l4Var.N(3, false);
                return vf.r.f34459a;
            case 3:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                ((z1) this.f19423b).g();
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                n5.y(obj);
                return (gd.g) this.f19423b;
            case 5:
                bg.a aVar6 = bg.a.f2840a;
                n5.y(obj);
                v vVar = (v) this.f19423b;
                h1 h1Var = vVar.f22805i;
                p4 p4Var = vVar.f22798b;
                Context context = vVar.f22799c;
                p4Var.getClass();
                List listA = p4.A(context);
                h1Var.getClass();
                h1Var.k(null, listA);
                return vf.r.f34459a;
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                n5.y(obj);
                h6.d dVar = (h6.d) this.f19423b;
                synchronized (dVar) {
                    try {
                        if (!dVar.H || dVar.I) {
                            return vf.r.f34459a;
                        }
                        try {
                            dVar.r0();
                            break;
                        } catch (IOException unused) {
                            dVar.J = true;
                        }
                        try {
                            if (dVar.E >= 2000) {
                                dVar.t0();
                            }
                            break;
                        } catch (IOException unused2) {
                            dVar.K = true;
                            dVar.F = ph.b.b(new ph.f());
                        }
                        return vf.r.f34459a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                bg.a aVar8 = bg.a.f2840a;
                n5.y(obj);
                ((SharedPreferences) this.f19423b).edit().putBoolean("first_online_done", true).apply();
                return vf.r.f34459a;
        }
    }
}

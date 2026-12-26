package af;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import cf.ae;
import cf.n5;
import cf.uc;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerService;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import qf.q4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f475c;

    public /* synthetic */ c0(int i4, Object obj, Object obj2) {
        this.f473a = i4;
        this.f475c = obj;
        this.f474b = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.a
    public final Object invoke() {
        String[] strArrNames;
        int i4 = 27;
        Object[] objArr = 0;
        ag.c cVar = null;
        switch (this.f473a) {
            case 0:
                ((l0.t0) this.f474b).setValue((c3) this.f475c);
                return vf.r.f34459a;
            case 1:
                ((l0.t0) this.f474b).setValue((bf.e) this.f475c);
                return vf.r.f34459a;
            case 2:
                ((kg.c) this.f475c).invoke(((bf.e) this.f474b).f2404a);
                return vf.r.f34459a;
            case 3:
                Context context = (Context) this.f475c;
                bf.g gVar = (bf.g) this.f474b;
                context.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", qf.c.b(new Object[]{gVar.f2440a, gVar.a(), gVar.b()}, R.string.hr_share_text, "Join my server %1$s in McHost! You will see when it is on and who is playing.\n\n1. Install McHost: %2$s\n2. Or in McHost tap \"Add a friend's server\" and enter the code %3$s")), null));
                return vf.r.f34459a;
            case 4:
                ((t1.h) ((t1.y0) this.f475c)).a(new a2.g(6, ((bf.g) this.f474b).b(), null));
                return vf.r.f34459a;
            case 5:
                bf.l0 l0Var = (bf.l0) this.f475c;
                bf.e eVar = (bf.e) this.f474b;
                xg.h1 h1Var = l0Var.j;
                String strB = qf.c.b(new Object[]{eVar.f2405b}, R.string.win_friend_extended, "Internet play on %1$s: 2 hours from now.");
                h1Var.getClass();
                h1Var.k(null, strB);
                ug.e0.D(androidx.lifecycle.t0.j(l0Var), null, null, new bf.i0(l0Var, cVar, objArr == true ? 1 : 0), 3);
                return vf.r.f34459a;
            case 6:
                ((l0.t0) this.f474b).setValue((Set) this.f475c);
                return vf.r.f34459a;
            case 7:
                ((l0.t0) this.f474b).setValue((Integer) this.f475c);
                return vf.r.f34459a;
            case 8:
                bf.p3 p3Var = (bf.p3) this.f475c;
                String raw = (String) ((l0.t0) this.f474b).getValue();
                kotlin.jvm.internal.m.f(raw, "raw");
                p3Var.b(new bf.n3(raw, p3Var, null));
                return vf.r.f34459a;
            case 9:
                return ((AndroidAttribution) this.f475c).getMeasurementManager((Context) this.f474b);
            case 10:
                return Boolean.valueOf(((ServerService) this.f475c).f18778a0 == ((ug.s) this.f474b));
            case 11:
                ((l0.t0) this.f474b).setValue(((qf.d3) this.f475c).f30583a);
                return vf.r.f34459a;
            case 12:
                ((jf.q) this.f475c).f25077e = ((l0.y0) this.f474b).h();
                return vf.r.f34459a;
            case 13:
                ((r4.a0) this.f475c).i(((kf.s0) this.f474b).f26048a, new df.n1(i4));
                return vf.r.f34459a;
            case 14:
                ((kg.c) this.f475c).invoke((q4) this.f474b);
                return vf.r.f34459a;
            case 15:
                ((kg.c) this.f475c).invoke((File) this.f474b);
                return vf.r.f34459a;
            case 16:
                ((gf.z) this.f475c).j(((uc) this.f474b).f5013a);
                return vf.r.f34459a;
            case 17:
                try {
                    ((Context) this.f475c).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((cf.e2) this.f474b).f3566e)).addFlags(268435456));
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return vf.r.f34459a;
            case 18:
                gf.l lVar = (gf.l) this.f475c;
                kg.a aVar = (kg.a) this.f474b;
                lVar.d();
                aVar.invoke();
                return vf.r.f34459a;
            case 19:
                try {
                    ((t1.r0) this.f475c).a(((cf.l0) this.f474b).f4186a.f4100g);
                    break;
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                return vf.r.f34459a;
            case 20:
                try {
                    ((t1.r0) this.f475c).a("https://modrinth.com/plugin/" + ((ae) this.f474b).f3231a.f3800b);
                    break;
                } catch (Throwable th4) {
                    n5.i(th4);
                }
                return vf.r.f34459a;
            case 21:
                gf.z zVar = (gf.z) this.f475c;
                gf.l2 l2Var = (gf.l2) this.f474b;
                zVar.k();
                l2Var.R();
                return vf.r.f34459a;
            case 22:
                Context context2 = (Context) this.f475c;
                ze.m0.f37386a.c(context2, ((ze.k0) this.f474b).f37341b);
                List list = ServerService.f18777k0;
                cf.f0.g(context2);
                return vf.r.f34459a;
            case 23:
                kg.a aVar2 = (kg.a) this.f475c;
                t1.y0 y0Var = (t1.y0) this.f474b;
                aVar2.invoke();
                ((t1.h) y0Var).a(new a2.g(6, "https://mchostapp.com/control/", null));
                return vf.r.f34459a;
            case 24:
                ((l0.t0) this.f474b).setValue(Boolean.valueOf(((xe.g) this.f475c).f35967o));
                return vf.r.f34459a;
            case 25:
                return l0.p.M(Boolean.valueOf(((Set) this.f475c).contains((String) this.f474b)), l0.o0.f26392e);
            case 26:
                hh.d dVar = (hh.d) this.f475c;
                kh.b bVar = (kh.b) this.f474b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                bVar.f26080a.getClass();
                lh.f.e(dVar, bVar);
                int iE = dVar.e();
                for (int i10 = 0; i10 < iE; i10++) {
                    List listG = dVar.g(i10);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listG) {
                        if (obj instanceof kh.d) {
                            arrayList.add(obj);
                        }
                    }
                    kh.d dVar2 = (kh.d) wf.m.F0(arrayList);
                    if (dVar2 != null && (strArrNames = dVar2.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = kotlin.jvm.internal.m.a(dVar.getKind(), hh.e.f23469g) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                String message = "The suggested name '" + str + "' for " + str2 + ' ' + dVar.f(i10) + " is already one of the names for " + str2 + ' ' + dVar.f(((Number) wf.z.m0(str, linkedHashMap)).intValue()) + " in " + dVar;
                                kotlin.jvm.internal.m.f(message, "message");
                                throw new fh.d(message);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i10));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? wf.u.f35061a : linkedHashMap;
            case 27:
                ((kg.c) this.f475c).invoke(((kotlin.jvm.internal.c0) this.f474b).f26126a);
                return vf.r.f34459a;
            case 28:
                ((Executor) this.f475c).execute(new n3.b((i3.f) this.f474b, 7));
                return vf.r.f34459a;
            default:
                p3.c cVar2 = (p3.c) this.f475c;
                cVar2.e().execute(new androidx.room.z0(27, cVar2, (i3.o) this.f474b));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ c0(y.c cVar, t1.r0 r0Var, ae aeVar) {
        this.f473a = 20;
        this.f475c = r0Var;
        this.f474b = aeVar;
    }
}

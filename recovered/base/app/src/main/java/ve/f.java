package ve;

import android.content.Context;
import cf.n5;
import cf.t5;
import gf.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f34346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4.f f34347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a4.f f34348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a4.f f34349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a4.f f34350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a4.f f34351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a4.f f34352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a4.f f34353i;
    public final a4.f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a4.f f34354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a4.f f34355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.room.m f34356m;

    public f(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f34345a = context;
        this.f34347c = n5.w("tier");
        this.f34348d = n5.w("display_name");
        this.f34349e = n5.w("email");
        this.f34350f = n5.w("photo_url");
        this.f34351g = n5.w("google_user_id");
        this.f34352h = n5.w("daily_ad_date");
        this.f34353i = new a4.f("daily_ad_count");
        this.j = new a4.f("trust_score");
        this.f34354k = n5.v("restricted_until_ms");
        this.f34355l = new a4.f("registration_bonus_claimed");
        this.f34356m = new androidx.room.m(3, ((a4.e) g.a(context)).f175a.getData(), this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(cg.c cVar) {
        a aVar;
        kotlin.jvm.internal.x xVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i4 = aVar.f34289d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aVar.f34289d = i4 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object obj = aVar.f34287b;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = aVar.f34289d;
        if (i10 == 0) {
            n5.y(obj);
            kotlin.jvm.internal.x xVar2 = new kotlin.jvm.internal.x();
            w3.g gVarA = g.a(this.f34345a);
            af.s sVar = new af.s(this, xVar2, null, 23);
            aVar.f34286a = xVar2;
            aVar.f34289d = 1;
            if (t5.g(gVarA, sVar, aVar) == aVar2) {
                return aVar2;
            }
            xVar = xVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xVar = aVar.f34286a;
            n5.y(obj);
        }
        return Boolean.valueOf(xVar.f26132a);
    }

    public final Object b(q0 q0Var) {
        return xg.k.o(this.f34356m, q0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(cg.c cVar) {
        b bVar;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i4 = bVar.f34297c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f34297c = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object obj = bVar.f34295a;
        bg.a aVar = bg.a.f2840a;
        int i10 = bVar.f34297c;
        if (i10 == 0) {
            n5.y(obj);
            w3.g gVarA = g.a(this.f34345a);
            c cVar2 = new c(this, null, 0);
            bVar.f34297c = 1;
            if (t5.g(gVarA, cVar2, bVar) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(String str, String str2, String str3, String str4, cg.c cVar) {
        d dVar;
        String str5;
        String str6;
        String str7;
        String str8;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i4 = dVar.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                dVar.D = i4 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object obj = dVar.f34318f;
        Object obj2 = bg.a.f2840a;
        int i10 = dVar.D;
        if (i10 == 0) {
            n5.y(obj);
            String str9 = sg.k.s0(str2) ? "McHost" : str2;
            dVar.f34313a = str;
            dVar.f34314b = str3;
            dVar.f34315c = str4;
            dVar.f34316d = str9;
            dVar.D = 1;
            Object objA = a(dVar);
            if (objA != obj2) {
                str5 = str;
                str6 = str9;
                str7 = str3;
                obj = objA;
                str8 = str4;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l lVar = dVar.f34317e;
            n5.y(obj);
            return lVar;
        }
        String str10 = dVar.f34316d;
        String str11 = dVar.f34315c;
        String str12 = dVar.f34314b;
        String str13 = dVar.f34313a;
        n5.y(obj);
        str6 = str10;
        str8 = str11;
        str7 = str12;
        str5 = str13;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l lVar2 = new l(zBooleanValue, zBooleanValue ? 1800L : 0L);
        dVar.f34313a = null;
        dVar.f34314b = null;
        dVar.f34315c = null;
        dVar.f34316d = null;
        dVar.f34317e = lVar2;
        dVar.D = 2;
        Object objG = t5.g(g.a(this.f34345a), new lf.g(this, str6, str7, str8, str5, zBooleanValue, null), dVar);
        if (objG != obj2) {
            objG = vf.r.f34459a;
        }
        return objG == obj2 ? obj2 : lVar2;
    }

    public final Object e(e5.a aVar) {
        Object objG = t5.g(g.a(this.f34345a), new c(this, null, 1), aVar);
        return objG == bg.a.f2840a ? objG : vf.r.f34459a;
    }
}

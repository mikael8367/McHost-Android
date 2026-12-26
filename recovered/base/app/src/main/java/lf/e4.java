package lf;

import android.content.Context;
import android.graphics.DashPathEffect;
import cf.ke;
import cf.le;
import cf.xd;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e4 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26884a;

    public /* synthetic */ e4(int i4) {
        this.f26884a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    @Override // kg.c
    public final Object invoke(Object it) throws JSONException {
        String str;
        Object objI;
        Object value;
        Object value2;
        boolean z2 = false;
        z2 = false;
        int i4 = 1;
        switch (this.f26884a) {
            case 0:
                sg.g match = (sg.g) it;
                kotlin.jvm.internal.m.f(match, "match");
                String str2 = (String) ((sg.f) match.a()).get(1);
                return kotlin.jvm.internal.m.a(str2, "INFO") ? "" : s.f0.o("[", str2, "] ");
            case 1:
                xe.g it2 = (xe.g) it;
                kotlin.jvm.internal.m.f(it2, "it");
                return it2.f35954a;
            case 2:
                xe.g it3 = (xe.g) it;
                kotlin.jvm.internal.m.f(it3, "it");
                return "invalid_" + it3.f35954a;
            case 3:
                kotlin.jvm.internal.m.f((String) it, "it");
                return vf.r.f34459a;
            case 4:
                f1.d Canvas = (f1.d) it;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                f1.d.s(Canvas, d1.u.c(0.55f, of.k.f28729f), 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, new f1.h(Canvas.W(2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, new d1.j(new DashPathEffect(new float[]{16.0f, 12.0f}, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)), 14), 110);
                return vf.r.f34459a;
            case 5:
                y1.j semantics = (y1.j) it;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                qg.p[] pVarArr = y1.s.f36466a;
                y1.t tVar = y1.q.f36447h;
                vf.r rVar = vf.r.f34459a;
                semantics.d(tVar, rVar);
                return rVar;
            case 6:
                y1.j semantics2 = (y1.j) it;
                kotlin.jvm.internal.m.f(semantics2, "$this$semantics");
                qg.p[] pVarArr2 = y1.s.f36466a;
                y1.t tVar2 = y1.q.f36447h;
                vf.r rVar2 = vf.r.f34459a;
                semantics2.d(tVar2, rVar2);
                return rVar2;
            case 7:
                ke it4 = (ke) it;
                kotlin.jvm.internal.m.f(it4, "it");
                return v6.a.m(it4);
            case 8:
                le it5 = (le) it;
                kotlin.jvm.internal.m.f(it5, "it");
                return v6.a.n(it5);
            case 9:
                xd it6 = (xd) it;
                kotlin.jvm.internal.m.f(it6, "it");
                return v6.a.l(it6);
            case 10:
                xe.g it7 = (xe.g) it;
                kotlin.jvm.internal.m.f(it7, "it");
                return it7.f35954a;
            case 11:
                File it8 = (File) it;
                kotlin.jvm.internal.m.f(it8, "it");
                String name = it8.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                return name;
            case 12:
                File it9 = (File) it;
                kotlin.jvm.internal.m.f(it9, "it");
                String name2 = it9.getName();
                kotlin.jvm.internal.m.e(name2, "getName(...)");
                return name2;
            case 13:
                return Boolean.valueOf(((File) it).isFile());
            case 14:
                y1.j semantics3 = (y1.j) it;
                kotlin.jvm.internal.m.f(semantics3, "$this$semantics");
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_b04ba49f84);
                    } catch (Throwable th2) {
                        objI = cf.n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    str = (String) objI;
                    if (str == null) {
                        str = "Loading...";
                    }
                    break;
                } else {
                    str = "Loading...";
                }
                y1.s.d(semantics3, str);
                return vf.r.f34459a;
            case 15:
                qf.u it10 = (qf.u) it;
                kotlin.jvm.internal.m.f(it10, "it");
                return "cpu" + it10.f31028a + ':' + it10.f31029b;
            case 16:
                Byte b10 = (Byte) it;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 17:
                l0.d0 DisposableEffect = (l0.d0) it;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                xg.h1 h1Var = qf.v0.f31051b;
                do {
                    value = h1Var.getValue();
                } while (!h1Var.i(value, Integer.valueOf(((Number) value).intValue() + 1)));
                return new qf.y0(z2 ? 1 : 0);
            case 18:
                l0.d0 DisposableEffect2 = (l0.d0) it;
                kotlin.jvm.internal.m.f(DisposableEffect2, "$this$DisposableEffect");
                xg.h1 h1Var2 = qf.v0.f31050a;
                do {
                    value2 = h1Var2.getValue();
                } while (!h1Var2.i(value2, Integer.valueOf(((Number) value2).intValue() + 1)));
                return new qf.y0(i4);
            case 19:
                Byte b11 = (Byte) it;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 20:
                Byte b12 = (Byte) it;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 21:
                qf.r5 r5Var = (qf.r5) it;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = r5Var.f30992a;
                jSONObject.put("runs", jSONObject.optInt("runs") + 1);
                r5Var.f30995d = jCurrentTimeMillis;
                return vf.r.f34459a;
            case 22:
                ((qf.r5) it).a(System.currentTimeMillis());
                return vf.r.f34459a;
            case 23:
                ((qf.r5) it).b(System.currentTimeMillis());
                return vf.r.f34459a;
            case 24:
                qf.r5 update = (qf.r5) it;
                kotlin.jvm.internal.m.f(update, "$this$update");
                update.a(System.currentTimeMillis());
                return vf.r.f34459a;
            case 25:
                String str3 = (String) it;
                kotlin.jvm.internal.m.c(str3);
                if (sg.r.P(str3, "_one_cm", false) && !str3.equals("minecraft:fall_one_cm")) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 26:
                kotlin.jvm.internal.m.f(it, "it");
                ng.d.f28467a.getClass();
                return Integer.valueOf(ng.d.f28468b.f().nextInt(2147418112) + 65536);
            case 27:
                rg.j it11 = (rg.j) it;
                kotlin.jvm.internal.m.f(it11, "it");
                return it11.iterator();
            case 28:
                return it;
            default:
                return Boolean.valueOf(it == null);
        }
    }
}

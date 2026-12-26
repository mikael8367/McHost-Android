package af;

import android.net.Uri;
import cf.l6;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f948b;

    public /* synthetic */ z(l0.t0 t0Var, int i4) {
        this.f947a = i4;
        this.f948b = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f947a;
        vf.r rVar = vf.r.f34459a;
        l0.t0 t0Var = this.f948b;
        switch (i4) {
            case 0:
                t0Var.setValue(new m2.k(((m2.k) obj).f28117a));
                return rVar;
            case 1:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                t0Var.setValue(sg.k.T0(80, it));
                return rVar;
            case 2:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                t0Var.setValue(sg.k.T0(24, it2));
                return rVar;
            case 3:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                t0Var.setValue(sg.k.T0(24, it3));
                return rVar;
            case 4:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                if (it4.length() <= 40) {
                    t0Var.setValue(it4);
                }
                return rVar;
            case 5:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                t0Var.setValue(it5);
                return rVar;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                t0Var.setValue(bool);
                return rVar;
            case 7:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                t0Var.setValue(bool2);
                return rVar;
            case 8:
                String it6 = (String) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                t0Var.setValue(it6);
                return rVar;
            case 9:
                String it7 = (String) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                t0Var.setValue(it7);
                return rVar;
            case 10:
                String v2 = (String) obj;
                kotlin.jvm.internal.m.f(v2, "v");
                String lowerCase = v2.toLowerCase(Locale.ROOT);
                StringBuilder sbP = l.c.p(lowerCase, "toLowerCase(...)");
                int length = lowerCase.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = lowerCase.charAt(i10);
                    if (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '-')) {
                        sbP.append(cCharAt);
                    }
                }
                t0Var.setValue(sg.k.T0(20, sbP.toString()));
                return rVar;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                a8.g gVar = ff.f.f21752a;
                ff.f.e(zBooleanValue, ((ff.h) t0Var.getValue()).f21769b);
                return rVar;
            case 12:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                a8.g gVar2 = ff.f.f21752a;
                ff.f.e(((ff.h) t0Var.getValue()).f21768a, zBooleanValue2);
                return rVar;
            case 13:
                String it8 = (String) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                if (it8.length() <= 128) {
                    t0Var.setValue(it8);
                }
                return rVar;
            case 14:
                String it9 = (String) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                if (it9.length() <= 254) {
                    t0Var.setValue(sg.k.V0(it9).toString());
                }
                return rVar;
            case 15:
                String it10 = (String) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                if (it10.length() <= 128) {
                    t0Var.setValue(it10);
                }
                return rVar;
            case 16:
                String it11 = (String) obj;
                kotlin.jvm.internal.m.f(it11, "it");
                if (it11.length() <= 128) {
                    t0Var.setValue(it11);
                }
                return rVar;
            case 17:
                String it12 = (String) obj;
                kotlin.jvm.internal.m.f(it12, "it");
                t0Var.setValue(it12);
                return rVar;
            case 18:
                t0Var.setValue((Uri) obj);
                return rVar;
            case 19:
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                List list = (List) t0Var.getValue();
                kotlin.jvm.internal.m.c(list);
                LazyColumn.b(list.size(), null, new a2(9, list), new t0.a(-632812321, new bf.b3(1, list), true));
                return rVar;
            case 20:
                cf.d0 it13 = (cf.d0) obj;
                kotlin.jvm.internal.m.f(it13, "it");
                List list2 = l6.f4209a;
                return l6.a(it13, ((gf.j) t0Var.getValue()).f22490b, ((gf.j) t0Var.getValue()).f22489a.f3338a);
            case 21:
                String it14 = (String) obj;
                kotlin.jvm.internal.m.f(it14, "it");
                t0Var.setValue(it14);
                return rVar;
            case 22:
                String it15 = (String) obj;
                kotlin.jvm.internal.m.f(it15, "it");
                t0Var.setValue(it15);
                return rVar;
            case 23:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                t0Var.setValue(bool3);
                return rVar;
            case 24:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                t0Var.setValue(bool4);
                return rVar;
            case 25:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                t0Var.setValue(bool5);
                return rVar;
            case 26:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                t0Var.setValue(bool6);
                return rVar;
            case 27:
                List it16 = (List) obj;
                kotlin.jvm.internal.m.f(it16, "it");
                t0Var.setValue(wf.m.N0(it16));
                return rVar;
            case 28:
                String it17 = (String) obj;
                kotlin.jvm.internal.m.f(it17, "it");
                t0Var.setValue(it17);
                return rVar;
            default:
                t0Var.setValue((Uri) obj);
                return rVar;
        }
    }
}

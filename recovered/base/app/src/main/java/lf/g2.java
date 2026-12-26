package lf;

import cf.ke;
import cf.le;
import cf.xd;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g2 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26964b;

    public /* synthetic */ g2(l0.t0 t0Var, int i4) {
        this.f26963a = i4;
        this.f26964b = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f26963a) {
            case 0:
                List it = (List) obj;
                kotlin.jvm.internal.m.f(it, "it");
                this.f26964b.setValue(it);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.f26964b.setValue(bool);
                break;
            case 2:
                Map it2 = (Map) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                this.f26964b.setValue(it2);
                break;
            case 3:
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                String str = (String) this.f26964b.getValue();
                if (str == null) {
                    str = "…";
                }
                List listH0 = sg.k.H0(str, new String[]{"\n\n"});
                LazyColumn.b(listH0.size(), null, new af.a2(12, listH0), new t0.a(-632812321, new bf.b3(2, listH0), true));
                break;
            case 4:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                this.f26964b.setValue(sg.k.V0(it3).toString());
                break;
            case 5:
                String it4 = (String) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                StringBuilder sb2 = new StringBuilder();
                int length = it4.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = it4.charAt(i4);
                    if (Character.isDigit(cCharAt) || cCharAt == ':') {
                        sb2.append(cCharAt);
                    }
                }
                this.f26964b.setValue(sg.k.T0(5, sb2.toString()));
                break;
            case 6:
                String it5 = (String) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                StringBuilder sb3 = new StringBuilder();
                int length2 = it5.length();
                for (int i10 = 0; i10 < length2; i10++) {
                    char cCharAt2 = it5.charAt(i10);
                    if (Character.isDigit(cCharAt2) || cCharAt2 == ':') {
                        sb3.append(cCharAt2);
                    }
                }
                this.f26964b.setValue(sg.k.T0(5, sb3.toString()));
                break;
            case 7:
                String it6 = (String) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                this.f26964b.setValue(it6);
                break;
            case 8:
                String it7 = (String) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                this.f26964b.setValue(it7);
                break;
            case 9:
                String it8 = (String) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                this.f26964b.setValue(it8);
                break;
            case 10:
                String it9 = (String) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                this.f26964b.setValue(it9);
                break;
            case 11:
                this.f26964b.setValue((String) g6.f26972a.get(((Integer) obj).intValue()));
                break;
            case 12:
                this.f26964b.setValue((String) g6.f26973b.get(((Integer) obj).intValue()));
                break;
            case 13:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                this.f26964b.setValue(bool2);
                break;
            case 14:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                this.f26964b.setValue(bool3);
                break;
            case 15:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                this.f26964b.setValue(bool4);
                break;
            case 16:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                this.f26964b.setValue(bool5);
                break;
            case 17:
                List it10 = (List) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                this.f26964b.setValue(it10);
                break;
            case 18:
                String it11 = (String) obj;
                kotlin.jvm.internal.m.f(it11, "it");
                this.f26964b.setValue(it11);
                break;
            case 19:
                String it12 = (String) obj;
                kotlin.jvm.internal.m.f(it12, "it");
                this.f26964b.setValue(it12);
                break;
            case 20:
                ke it13 = (ke) obj;
                kotlin.jvm.internal.m.f(it13, "it");
                this.f26964b.setValue(it13);
                break;
            case 21:
                le it14 = (le) obj;
                kotlin.jvm.internal.m.f(it14, "it");
                this.f26964b.setValue(Boolean.valueOf(it14 == le.f4258a));
                break;
            case 22:
                xd it15 = (xd) obj;
                kotlin.jvm.internal.m.f(it15, "it");
                this.f26964b.setValue(it15);
                break;
            case 23:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                this.f26964b.setValue(bool6);
                break;
            default:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                this.f26964b.setValue(bool7);
                break;
        }
        return vf.r.f34459a;
    }
}

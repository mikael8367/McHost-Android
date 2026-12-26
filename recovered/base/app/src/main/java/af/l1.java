package af;

import cf.i4;
import java.io.File;
import java.util.List;
import java.util.Locale;
import lf.g4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f664d;

    public /* synthetic */ l1(int i4, Object obj, Object obj2, Object obj3) {
        this.f661a = i4;
        this.f663c = obj;
        this.f662b = obj2;
        this.f664d = obj3;
    }

    @Override // kg.a
    public final Object invoke() throws Exception {
        int i4 = this.f661a;
        vf.r rVar = vf.r.f34459a;
        Object obj = this.f664d;
        Object obj2 = this.f663c;
        Object obj3 = this.f662b;
        switch (i4) {
            case 0:
                ((l0.t0) obj3).setValue((c3) obj2);
                ((l0.t0) obj).setValue(Boolean.FALSE);
                break;
            case 1:
                bf.r0 r0Var = (bf.r0) obj2;
                ((l0.t0) obj3).setValue(r0Var.f2688b);
                ((bf.p3) obj).d(r0Var.f2688b);
                break;
            case 2:
                ((l0.t0) obj3).setValue(((bf.g3) obj2).f2455a);
                xg.h1 h1Var = ((bf.p3) obj).f2660n;
                h1Var.getClass();
                h1Var.k(null, "");
                break;
            case 3:
                bf.p3 p3Var = (bf.p3) obj2;
                p3Var.b(new l3(p3Var, ((bf.g3) obj3).f2455a, ((bf.c1) obj).f2363a, null, null, 3));
                break;
            case 4:
                bf.p3 p3Var2 = (bf.p3) obj2;
                p3Var2.b(new bf.n3(p3Var2, ((bf.g3) obj3).f2455a, ((bf.d) obj).f2389a, null));
                break;
            case 5:
                i4 i4Var = (i4) obj2;
                boolean z2 = i4Var.f3964b;
                File file = i4Var.f3963a;
                if (!z2) {
                    String name = file.getName();
                    kotlin.jvm.internal.m.e(name, "getName(...)");
                    String lowerCase = name.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                    if (sg.r.P(lowerCase, ".txt", false) || sg.r.P(lowerCase, ".properties", false) || sg.r.P(lowerCase, ".json", false) || sg.r.P(lowerCase, ".yml", false) || sg.r.P(lowerCase, ".yaml", false) || sg.r.P(lowerCase, ".log", false) || sg.r.P(lowerCase, ".conf", false)) {
                        ((l0.t0) obj3).setValue(file);
                    }
                } else {
                    ((gf.i) obj).c(file);
                }
                break;
            case 6:
                String str = ((lf.a0) obj2).f26653c;
                List list = g4.f26967a;
                ((l0.t0) obj3).setValue(str);
                ((l0.t0) obj).setValue(Boolean.FALSE);
                break;
            case 7:
                ((l0.t0) obj3).setValue(null);
                ((l0.t0) obj).setValue((xe.g) obj2);
                break;
            default:
                ((l0.t0) obj3).setValue((File) obj2);
                ((e.h) obj).a("McHost-world-" + System.currentTimeMillis() + ".zip");
                break;
        }
        return rVar;
    }

    public /* synthetic */ l1(int i4, Object obj, Object obj2, l0.t0 t0Var) {
        this.f661a = i4;
        this.f663c = obj;
        this.f664d = obj2;
        this.f662b = t0Var;
    }
}

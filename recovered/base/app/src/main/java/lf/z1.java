package lf;

import android.os.Build;
import com.fatfrog.mchost.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z1 implements kg.a {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ l0.t0 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27813f;

    public /* synthetic */ z1(t1.y0 y0Var, boolean z2, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f27808a = 3;
        this.f27810c = y0Var;
        this.f27809b = z2;
        this.f27812e = str;
        this.f27811d = t0Var;
        this.C = t0Var2;
        this.D = t0Var3;
        this.f27813f = t0Var4;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f27808a) {
            case 0:
                u2.e(this.f27809b, (List) this.f27810c, this.f27811d, (l0.x0) this.f27812e, (kg.a) this.f27813f, this.C, this.D);
                break;
            case 1:
                u2.e(this.f27809b, (List) this.f27810c, this.f27811d, (l0.x0) this.f27812e, (kg.a) this.f27813f, this.C, this.D);
                break;
            case 2:
                u2.e(this.f27809b, (List) this.f27810c, this.f27811d, (l0.x0) this.f27812e, (kg.a) this.f27813f, this.C, this.D);
                break;
            default:
                t1.y0 y0Var = (t1.y0) this.f27810c;
                String str = (String) this.f27812e;
                l0.t0 t0Var = (l0.t0) this.f27813f;
                StringBuilder sb2 = new StringBuilder();
                l0.t0 t0Var2 = this.f27811d;
                sb2.append(qf.c.b(new Object[]{"mchostappsupport@gmail.com", hf.a.i((String) this.C.getValue(), ((Boolean) t0Var2.getValue()).booleanValue(), this.f27809b)}, R.string.t_1fbd8852fa, "To: %1$s\nSubject: %2$s\n\n"));
                if (str == null) {
                    str = "";
                }
                sb2.append(hf.a.g(str, (String) this.D.getValue(), Build.VERSION.SDK_INT, wf.t.f35060a, ((Boolean) t0Var2.getValue()).booleanValue()));
                ((t1.h) y0Var).a(new a2.g(6, sb2.toString(), null));
                t0Var.setValue(qf.c.f(R.string.t_4a9126ae2d, "Report copied. Paste it into your email and send it to McHost support."));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ z1(boolean z2, List list, l0.t0 t0Var, l0.x0 x0Var, kg.a aVar, l0.t0 t0Var2, l0.t0 t0Var3, int i4) {
        this.f27808a = i4;
        this.f27809b = z2;
        this.f27810c = list;
        this.f27811d = t0Var;
        this.f27812e = x0Var;
        this.f27813f = aVar;
        this.C = t0Var2;
        this.D = t0Var3;
    }
}

package cf;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ph implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4620b;

    public /* synthetic */ ph(Object obj, int i4) {
        this.f4619a = i4;
        this.f4620b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4619a) {
            case 0:
                return (String) ((e) this.f4620b).invoke(obj);
            case 1:
                String str = (String) this.f4620b;
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size() + 1);
                arrayList.add(str);
                arrayList.addAll(list);
                return arrayList;
            default:
                kb.t0 t0Var = (kb.t0) this.f4620b;
                kb.z1 z1Var = (kb.z1) obj;
                kb.s0 s0VarA = t0Var.a();
                kb.k2 k2Var = t0Var.f25838c;
                kb.u0 u0VarA = k2Var.a();
                kb.w0 w0Var = (kb.w0) ((kb.v0) k2Var).f25865a;
                List list2 = w0Var.f25874a;
                kb.e2 e2Var = w0Var.f25875b;
                kb.u1 u1Var = w0Var.f25876c;
                kb.z0 z0Var = w0Var.f25878e;
                List list3 = w0Var.f25879f;
                if (list3 != null) {
                    u0VarA.f25849a = new kb.w0(list2, e2Var, u1Var, z1Var, z0Var, list3);
                    s0VarA.f25825c = u0VarA.a();
                    return s0VarA.a();
                }
                StringBuilder sb2 = new StringBuilder();
                if (list3 == null) {
                    sb2.append(" binaries");
                }
                throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
        }
    }
}

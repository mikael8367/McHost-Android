package af;

import cf.th;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f942b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(int i4, ArrayList arrayList) {
        super(1);
        this.f941a = i4;
        this.f942b = arrayList;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f941a) {
            case 0:
                this.f942b.get(((Number) obj).intValue());
                return null;
            case 1:
                this.f942b.get(((Number) obj).intValue());
                return null;
            case 2:
                q1.p0 p0Var = (q1.p0) obj;
                ArrayList arrayList = this.f942b;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    q1.p0.g(p0Var, (q1.q0) arrayList.get(i4), 0, 0);
                }
                return vf.r.f34459a;
            case 3:
                q1.p0 p0Var2 = (q1.p0) obj;
                ArrayList arrayList2 = this.f942b;
                int size2 = arrayList2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    q1.p0.d(p0Var2, (q1.q0) arrayList2.get(i10), 0, 0);
                }
                return vf.r.f34459a;
            case 4:
                this.f942b.get(((Number) obj).intValue());
                return null;
            case 5:
                this.f942b.get(((Number) obj).intValue());
                return null;
            case 6:
                q1.p0 p0Var3 = (q1.p0) obj;
                ArrayList arrayList3 = this.f942b;
                int size3 = arrayList3.size();
                for (int i11 = 0; i11 < size3; i11++) {
                    q1.p0.h(p0Var3, (q1.q0) arrayList3.get(i11), 0, 0);
                }
                return vf.r.f34459a;
            case 7:
                q1.p0 p0Var4 = (q1.p0) obj;
                ArrayList arrayList4 = this.f942b;
                int size4 = arrayList4.size();
                for (int i12 = 0; i12 < size4; i12++) {
                    q1.p0.g(p0Var4, (q1.q0) arrayList4.get(i12), 0, 0);
                }
                return vf.r.f34459a;
            case 8:
                q1.p0 p0Var5 = (q1.p0) obj;
                ArrayList arrayList5 = this.f942b;
                int iB = th.B(arrayList5);
                if (iB >= 0) {
                    int i13 = 0;
                    while (true) {
                        q1.p0.g(p0Var5, (q1.q0) arrayList5.get(i13), 0, 0);
                        if (i13 != iB) {
                            i13++;
                        }
                    }
                }
                return vf.r.f34459a;
            default:
                q1.p0 p0Var6 = (q1.p0) obj;
                ArrayList arrayList6 = this.f942b;
                int size5 = arrayList6.size();
                for (int i14 = 0; i14 < size5; i14++) {
                    q1.p0.d(p0Var6, (q1.q0) arrayList6.get(i14), 0, 0);
                }
                return vf.r.f34459a;
        }
    }
}

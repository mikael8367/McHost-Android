package ef;

import cf.jg;
import java.util.Comparator;
import qf.d3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d3 f20997b;

    public /* synthetic */ j(d3 d3Var, int i4) {
        this.f20996a = i4;
        this.f20997b = d3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f20996a) {
            case 0:
                d3 d3Var = this.f20997b;
                return jg.i(Boolean.valueOf(!kotlin.jvm.internal.m.a((d3) obj, d3Var)), Boolean.valueOf(!kotlin.jvm.internal.m.a((d3) obj2, d3Var)));
            default:
                d3 d3Var2 = this.f20997b;
                return jg.i(Boolean.valueOf(!kotlin.jvm.internal.m.a((d3) obj, d3Var2)), Boolean.valueOf(!kotlin.jvm.internal.m.a((d3) obj2, d3Var2)));
        }
    }
}

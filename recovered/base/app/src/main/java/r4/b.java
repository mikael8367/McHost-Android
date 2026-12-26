package r4;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.c {
    public static final b C;
    public static final b D;
    public static final b E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f31297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f31298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f31299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f31300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f31301f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31302a;

    static {
        int i4 = 1;
        f31297b = new b(i4, 0);
        f31298c = new b(i4, 1);
        f31299d = new b(i4, 2);
        f31300e = new b(i4, 3);
        f31301f = new b(i4, 4);
        C = new b(i4, 5);
        D = new b(i4, 6);
        E = new b(i4, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i10) {
        super(i4);
        this.f31302a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31302a) {
            case 0:
                Context it = (Context) obj;
                kotlin.jvm.internal.m.f(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 1:
                Context it2 = (Context) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                if (it2 instanceof ContextWrapper) {
                    return ((ContextWrapper) it2).getBaseContext();
                }
                return null;
            case 2:
                e0 navOptions = (e0) obj;
                kotlin.jvm.internal.m.f(navOptions, "$this$navOptions");
                navOptions.f31320c = true;
                return vf.r.f34459a;
            case 3:
                v destination = (v) obj;
                kotlin.jvm.internal.m.f(destination, "destination");
                x xVar = destination.f31389b;
                if (xVar == null || xVar.F != destination.f31393f) {
                    return null;
                }
                return xVar;
            case 4:
                v destination2 = (v) obj;
                kotlin.jvm.internal.m.f(destination2, "destination");
                x xVar2 = destination2.f31389b;
                if (xVar2 == null || xVar2.F != destination2.f31393f) {
                    return null;
                }
                return xVar2;
            case 5:
                v it3 = (v) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                return it3.f31389b;
            case 6:
                v it4 = (v) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                if (!(it4 instanceof x)) {
                    return null;
                }
                x xVar3 = (x) it4;
                return xVar3.g(xVar3.F, true);
            default:
                e0 navOptions2 = (e0) obj;
                kotlin.jvm.internal.m.f(navOptions2, "$this$navOptions");
                navOptions2.f31319b = true;
                return vf.r.f34459a;
        }
    }
}

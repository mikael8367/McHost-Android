package p2;

import androidx.lifecycle.v;
import vf.r;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.n implements kg.e {
    public static final k C;
    public static final k D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f29600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f29601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f29602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f29603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f29604f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29605a;

    static {
        int i4 = 2;
        f29600b = new k(i4, 0);
        f29601c = new k(i4, 1);
        f29602d = new k(i4, 2);
        f29603e = new k(i4, 3);
        f29604f = new k(i4, 4);
        C = new k(i4, 5);
        D = new k(i4, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i4, int i10) {
        super(i4);
        this.f29605a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        int i4;
        switch (this.f29605a) {
            case 0:
                j.c((androidx.compose.ui.node.a) obj).setUpdateBlock((kg.c) obj2);
                return r.f34459a;
            case 1:
                j.c((androidx.compose.ui.node.a) obj).setReleaseBlock((kg.c) obj2);
                return r.f34459a;
            case 2:
                j.c((androidx.compose.ui.node.a) obj).setModifier((o) obj2);
                return r.f34459a;
            case 3:
                j.c((androidx.compose.ui.node.a) obj).setDensity((m2.b) obj2);
                return r.f34459a;
            case 4:
                j.c((androidx.compose.ui.node.a) obj).setLifecycleOwner((v) obj2);
                return r.f34459a;
            case 5:
                j.c((androidx.compose.ui.node.a) obj).setSavedStateRegistryOwner((f5.h) obj2);
                return r.f34459a;
            default:
                n nVarC = j.c((androidx.compose.ui.node.a) obj);
                int iOrdinal = ((m2.l) obj2).ordinal();
                if (iOrdinal != 0) {
                    i4 = 1;
                    if (iOrdinal != 1) {
                        throw new bb.m(false);
                    }
                } else {
                    i4 = 0;
                }
                nVarC.setLayoutDirection(i4);
                return r.f34459a;
        }
    }
}

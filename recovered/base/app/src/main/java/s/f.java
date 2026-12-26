package s;

import cf.e1;
import t.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f31710c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31711a;

    static {
        int i4 = 2;
        f31709b = new f(i4, 0);
        f31710c = new f(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i4, int i10) {
        super(i4);
        this.f31711a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f31711a) {
            case 0:
                long j = ((m2.k) obj).f28117a;
                long j10 = ((m2.k) obj2).f28117a;
                Object obj3 = h1.f32387a;
                return t.c.o(1, new m2.k(e1.a(1, 1)));
            default:
                u uVar = (u) obj2;
                return Boolean.valueOf(((u) obj) == uVar && uVar == u.f31766c);
        }
    }
}

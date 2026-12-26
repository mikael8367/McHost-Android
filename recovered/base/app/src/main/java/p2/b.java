package p2;

import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f29573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f29574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f29575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f29576e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29577a;

    static {
        int i4 = 1;
        f29573b = new b(i4, 0);
        f29574c = new b(i4, 1);
        f29575d = new b(i4, 2);
        f29576e = new b(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i10) {
        super(i4);
        this.f29577a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f29577a) {
            case 0:
                h hVar = (h) obj;
                hVar.getHandler().post(new a(1, hVar.J));
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return r.f34459a;
    }
}

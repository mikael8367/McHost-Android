package wb;

import java.util.Date;
import java.util.HashMap;
import ub.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements vb.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f34871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f34872g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f34874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f34875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f34876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f34870e = new a(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f34873h = new c();

    /* JADX WARN: Type inference failed for: r0v1, types: [wb.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [wb.b] */
    static {
        final int i4 = 0;
        f34871f = new ub.f() { // from class: wb.b
            @Override // ub.a
            public final void a(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((g) obj2).f((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i10 = 1;
        f34872g = new ub.f() { // from class: wb.b
            @Override // ub.a
            public final void a(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        ((g) obj2).f((String) obj);
                        break;
                    default:
                        ((g) obj2).g(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public d() {
        HashMap map = new HashMap();
        this.f34874a = map;
        HashMap map2 = new HashMap();
        this.f34875b = map2;
        this.f34876c = f34870e;
        this.f34877d = false;
        map2.put(String.class, f34871f);
        map.remove(String.class);
        map2.put(Boolean.class, f34872g);
        map.remove(Boolean.class);
        map2.put(Date.class, f34873h);
        map.remove(Date.class);
    }

    public final vb.a a(Class cls, ub.d dVar) {
        this.f34874a.put(cls, dVar);
        this.f34875b.remove(cls);
        return this;
    }
}

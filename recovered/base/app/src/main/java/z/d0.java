package z;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0.j f36814b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(u0.j jVar, int i4) {
        super(1);
        this.f36813a = i4;
        this.f36814b = jVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f36813a) {
            case 0:
                u0.j jVar = this.f36814b;
                return Boolean.valueOf(jVar != null ? jVar.a(obj) : true);
            default:
                return new f0(this.f36814b, (Map) obj);
        }
    }
}

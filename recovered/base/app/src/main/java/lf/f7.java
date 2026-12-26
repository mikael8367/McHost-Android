package lf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.c f26946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f26947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26948d;

    public /* synthetic */ f7(kg.c cVar, List list, String str, int i4) {
        this.f26945a = i4;
        this.f26946b = cVar;
        this.f26947c = list;
        this.f26948d = str;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f26945a) {
            case 0:
                this.f26946b.invoke(wf.m.z0(this.f26947c, this.f26948d));
                break;
            default:
                this.f26946b.invoke(wf.m.z0(this.f26947c, this.f26948d));
                break;
        }
        return vf.r.f34459a;
    }
}

package a6;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f246b;

    public /* synthetic */ t(v vVar, int i4) {
        this.f245a = i4;
        this.f246b = vVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f245a) {
            case 0:
                this.f246b.b((HashMap) obj);
                break;
            default:
                this.f246b.a((HashMap) obj);
                break;
        }
        return vf.r.f34459a;
    }
}

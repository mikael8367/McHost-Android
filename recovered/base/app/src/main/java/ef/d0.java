package ef;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f20932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f20933c;

    public /* synthetic */ d0(z1 z1Var, Activity activity, int i4) {
        this.f20931a = i4;
        this.f20932b = z1Var;
        this.f20933c = activity;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        String it = (String) obj;
        switch (this.f20931a) {
            case 0:
                kotlin.jvm.internal.m.f(it, "it");
                this.f20932b.b(this.f20933c, it);
                break;
            default:
                kotlin.jvm.internal.m.f(it, "id");
                this.f20932b.b(this.f20933c, it);
                break;
        }
        return vf.r.f34459a;
    }
}

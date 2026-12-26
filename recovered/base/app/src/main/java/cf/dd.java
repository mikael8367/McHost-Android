package cf;

import java.util.List;
import okhttp3.Call;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dd implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f3532b;

    public /* synthetic */ dd(int i4, List list) {
        this.f3531a = i4;
        this.f3532b = list;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        Call call = (Call) obj;
        switch (this.f3531a) {
            case 0:
                List list = this.f3532b;
                kotlin.jvm.internal.m.c(list);
                list.add(call);
                break;
            default:
                List list2 = this.f3532b;
                kotlin.jvm.internal.m.c(list2);
                list2.add(call);
                break;
        }
        return vf.r.f34459a;
    }
}

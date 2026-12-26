package a2;

import cf.th;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f98a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ we.d f99b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(we.d dVar, int i4) {
        super(0);
        this.f98a = i4;
        this.f99b = dVar;
    }

    @Override // kg.a
    public final Object invoke() {
        Object obj;
        Object obj2;
        switch (this.f98a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f99b.f34994f;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float fB = ((o) obj3).f107a.E.b();
                    int iB = th.B(arrayList);
                    int i4 = 1;
                    if (1 <= iB) {
                        while (true) {
                            Object obj4 = arrayList.get(i4);
                            float fB2 = ((o) obj4).f107a.E.b();
                            if (Float.compare(fB, fB2) < 0) {
                                obj3 = obj4;
                                fB = fB2;
                            }
                            if (i4 != iB) {
                                i4++;
                            }
                        }
                    }
                    obj = obj3;
                }
                o oVar = (o) obj;
                return Float.valueOf(oVar != null ? oVar.f107a.E.b() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            default:
                ArrayList arrayList2 = (ArrayList) this.f99b.f34994f;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float fB3 = ((o) obj5).f107a.b();
                    int iB2 = th.B(arrayList2);
                    int i10 = 1;
                    if (1 <= iB2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i10);
                            float fB4 = ((o) obj6).f107a.b();
                            if (Float.compare(fB3, fB4) < 0) {
                                obj5 = obj6;
                                fB3 = fB4;
                            }
                            if (i10 != iB2) {
                                i10++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                o oVar2 = (o) obj2;
                return Float.valueOf(oVar2 != null ? oVar2.f107a.b() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }
}

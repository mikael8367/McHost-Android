package cf;

import android.content.res.Resources;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g7 extends kotlin.jvm.internal.k implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g7(int i4, Object obj, Class cls, String str, String str2, int i10, int i11) {
        super(i4, i10, cls, obj, str, str2);
        this.f3766a = i11;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f3766a) {
            case 0:
                return ((v8) this.receiver).s((File) obj, (kg.h) obj2, (ag.c) obj3);
            case 1:
                return ((v8) this.receiver).v((File) obj, (kg.f) obj2, (ag.c) obj3);
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                t1.s sVar = (t1.s) this.receiver;
                Resources resources = sVar.getContext().getResources();
                return Boolean.valueOf(t1.h0.f32583a.a(sVar, null, new z0.a(new m2.c(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((c1.f) obj2).f2957a, (kg.c) obj3)));
        }
    }
}

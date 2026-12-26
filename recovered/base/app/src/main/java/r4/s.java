package r4;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f31369b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i4, Bundle bundle) {
        super(1);
        this.f31368a = i4;
        this.f31369b = bundle;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f31368a) {
            case 0:
                String argName = (String) obj;
                kotlin.jvm.internal.m.f(argName, "argName");
                return Boolean.valueOf(!this.f31369b.containsKey(argName));
            default:
                String key = (String) obj;
                kotlin.jvm.internal.m.f(key, "key");
                return Boolean.valueOf(!this.f31369b.containsKey(key));
        }
    }
}

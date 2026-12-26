package ue;

import com.mcdroid.MainActivity;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f33444b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(MainActivity mainActivity, int i4) {
        super(0);
        this.f33443a = i4;
        this.f33444b = mainActivity;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f33443a) {
            case 0:
                return this.f33444b.getDefaultViewModelProviderFactory();
            case 1:
                return this.f33444b.getViewModelStore();
            default:
                return this.f33444b.getDefaultViewModelCreationExtras();
        }
    }
}

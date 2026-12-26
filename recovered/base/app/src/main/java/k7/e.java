package k7;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements f7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uf.a f25484b;

    public /* synthetic */ e(uf.a aVar, int i4) {
        this.f25483a = i4;
        this.f25484b = aVar;
    }

    @Override // uf.a
    public final Object get() {
        switch (this.f25483a) {
            case 0:
                String packageName = ((Context) this.f25484b.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new k(Integer.valueOf(k.f25497d).intValue(), (Context) this.f25484b.get(), "com.google.android.datatransport.events");
        }
    }
}

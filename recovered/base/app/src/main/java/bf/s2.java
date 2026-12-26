package bf;

import android.content.Context;
import android.content.Intent;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2722c;

    public /* synthetic */ s2(int i4, Context context, String str) {
        this.f2720a = i4;
        this.f2721b = context;
        this.f2722c = str;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f2720a) {
            case 0:
                this.f2721b.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", this.f2722c), null));
                return vf.r.f34459a;
            default:
                return ContextExtensionsKt.unityAdsDataStoreFile(this.f2721b, this.f2722c);
        }
    }
}

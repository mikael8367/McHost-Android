package o6;

import kotlin.jvm.internal.n;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f28551a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f28551a = cVar;
    }

    @Override // kg.a
    public final Object invoke() {
        String strA = this.f28551a.f28557f.a("Content-Type");
        if (strA == null) {
            return null;
        }
        MediaType.f28972c.getClass();
        return MediaType.Companion.b(strA);
    }
}

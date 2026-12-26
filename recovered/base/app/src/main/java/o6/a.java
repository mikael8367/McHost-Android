package o6;

import kotlin.jvm.internal.n;
import okhttp3.CacheControl;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f28550a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f28550a = cVar;
    }

    @Override // kg.a
    public final Object invoke() {
        CacheControl.Companion companion = CacheControl.f28859n;
        Headers headers = this.f28550a.f28557f;
        companion.getClass();
        return CacheControl.Companion.a(headers);
    }
}

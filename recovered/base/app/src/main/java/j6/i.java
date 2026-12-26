package j6;

import android.net.Uri;
import com.unity3d.services.core.network.model.HttpRequest;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vf.k f24849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vf.k f24850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24851c;

    public i(vf.k kVar, vf.k kVar2, boolean z2) {
        this.f24849a = kVar;
        this.f24850b = kVar2;
        this.f24851c = z2;
    }

    @Override // j6.f
    public final g a(Object obj, p6.m mVar) {
        Uri uri = (Uri) obj;
        if (!kotlin.jvm.internal.m.a(uri.getScheme(), "http") && !kotlin.jvm.internal.m.a(uri.getScheme(), HttpRequest.DEFAULT_SCHEME)) {
            return null;
        }
        return new l(uri.toString(), mVar, this.f24849a, this.f24850b, this.f24851c);
    }
}

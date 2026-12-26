package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import ph.b0;
import ph.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealResponseBody extends ResponseBody {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f29206e;

    public RealResponseBody(String str, long j, b0 b0Var) {
        this.f29204c = str;
        this.f29205d = j;
        this.f29206e = b0Var;
    }

    @Override // okhttp3.ResponseBody
    public final long Q() {
        return this.f29205d;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType X() {
        String str = this.f29204c;
        if (str == null) {
            return null;
        }
        MediaType.f28972c.getClass();
        return MediaType.Companion.b(str);
    }

    @Override // okhttp3.ResponseBody
    public final j l0() {
        return this.f29206e;
    }
}

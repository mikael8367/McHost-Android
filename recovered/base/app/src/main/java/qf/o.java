package qf;

import java.io.EOFException;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f30856a;

    static {
        String strY0 = sg.k.Y0("https://api.mchostapp.com", '/');
        b(strY0);
        f30856a = strY0;
    }

    public static OkHttpClient a(OkHttpClient shared) {
        kotlin.jvm.internal.m.f(shared, "shared");
        OkHttpClient.Builder builderC = shared.c();
        builderC.f28991h = false;
        builderC.f28992i = false;
        builderC.f28986c.add(new n());
        return new OkHttpClient(builderC);
    }

    public static void b(String address) throws EOFException {
        kotlin.jvm.internal.m.f(address, "address");
        HttpUrl.f28952k.getClass();
        HttpUrl httpUrlC = HttpUrl.Companion.c(address);
        if (!httpUrlC.j || !kotlin.jvm.internal.m.a(httpUrlC.f28957d, "api.mchostapp.com") || httpUrlC.f28958e != 443 || httpUrlC.f28955b.length() != 0 || httpUrlC.f28956c.length() != 0 || httpUrlC.f28961h != null) {
            throw new IllegalArgumentException("Backend requires the trusted HTTPS endpoint.");
        }
    }
}

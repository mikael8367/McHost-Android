package d7;

import android.content.Context;
import androidx.lifecycle.h0;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile k f19473e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m7.a f19474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m7.a f19475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7.d f19476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.internal.consent_sdk.d f19477d;

    public r(m7.a aVar, m7.a aVar2, i7.d dVar, com.google.android.gms.internal.consent_sdk.d dVar2, we.m mVar) {
        this.f19474a = aVar;
        this.f19475b = aVar2;
        this.f19476c = dVar;
        this.f19477d = dVar2;
        ((Executor) mVar.f35031a).execute(new h0(mVar, 11));
    }

    public static r a() {
        k kVar = f19473e;
        if (kVar != null) {
            return (r) kVar.f19464f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f19473e == null) {
            synchronized (r.class) {
                try {
                    if (f19473e == null) {
                        j jVar = new j();
                        context.getClass();
                        jVar.f19458a = context;
                        f19473e = jVar.a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final q c(l lVar) {
        byte[] bytes;
        Set setUnmodifiableSet = lVar != null ? Collections.unmodifiableSet(b7.a.f2174d) : Collections.singleton(new a7.c("proto"));
        ze.f fVarA = i.a();
        lVar.getClass();
        fVarA.f37296b = "cct";
        b7.a aVar = (b7.a) lVar;
        String str = aVar.f2177a;
        String str2 = aVar.f2178b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = com.google.android.recaptcha.internal.a.l("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        fVarA.f37297c = bytes;
        return new q(setUnmodifiableSet, fVarA.b(), this);
    }
}

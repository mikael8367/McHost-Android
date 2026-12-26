package af;

import android.os.SystemClock;
import cf.hh;
import cf.kg;
import cf.uf;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f898a;

    public /* synthetic */ w0(int i4) {
        this.f898a = i4;
    }

    @Override // kg.a
    public final Object invoke() throws InvalidKeySpecException, IOException {
        int i4 = this.f898a;
        vf.r rVar = vf.r.f34459a;
        switch (i4) {
            case 0:
                return l0.p.M("", l0.o0.f26392e);
            case 1:
                return l0.p.M("", l0.o0.f26392e);
            case 2:
                return rVar;
            case 3:
                return Boolean.TRUE;
            case 4:
                sg.i iVar = cf.f.f3643a;
                return rVar;
            case 5:
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEmsoDpg1dSwNKdD3U1zfj8TvtZyDyYjRLIeAqVxW37iwf/a81FmgkszB8sLqa5DnVJlSk6vFlVEdpE4NnKLUJHw==")));
                kotlin.jvm.internal.m.e(publicKeyGeneratePublic, "generatePublic(...)");
                return publicKeyGeneratePublic;
            case 6:
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                builder.c(30L, TimeUnit.SECONDS);
                builder.d(5L, TimeUnit.MINUTES);
                return new OkHttpClient(builder);
            case 7:
                sg.i iVar2 = cf.v3.f5063a;
                return rVar;
            case 8:
                return rVar;
            case 9:
                List list = uf.E;
                return Boolean.FALSE;
            case 10:
                InputStream resourceAsStream = kg.class.getResourceAsStream("/mchost-compat/reviewed-hmi-forge-data-peer-sha256.txt");
                if (resourceAsStream == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, sg.a.f32172a), 8192);
                try {
                    Set setS0 = wf.m.S0(androidx.room.p0.m(bufferedReader));
                    bufferedReader.close();
                    int size = setS0.size();
                    if (1 <= size && size < 129 && setS0.contains("0062e9bc6212f028402cd67bc107b2cc4b19e0875022c2ab73403c7733bf2966")) {
                        Set<String> set = setS0;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            for (String str : set) {
                                if (x8.b.g("[a-f0-9]{64}", "compile(...)", str, "input", str)) {
                                }
                            }
                        }
                        return setS0;
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(bufferedReader, th2);
                        throw th3;
                    }
                }
            case 11:
                InputStream resourceAsStream2 = hh.class.getResourceAsStream("/mchost-compat/reviewed-fog141-peer-sha256.txt");
                if (resourceAsStream2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream2, sg.a.f32172a), 8192);
                try {
                    Set setS1 = wf.m.S0(androidx.room.p0.m(bufferedReader2));
                    bufferedReader2.close();
                    if (setS1.size() == 85 && setS1.contains("823b6fd078dbd25c7d9ddb123de57282696dbea8c593c39018ab2f282be5b469")) {
                        Set<String> set2 = setS1;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (String str2 : set2) {
                                if (x8.b.g("[a-f0-9]{64}", "compile(...)", str2, "input", str2)) {
                                }
                            }
                        }
                        return setS1;
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        v6.a.e(bufferedReader2, th4);
                        throw th5;
                    }
                }
            case 12:
                InputStream resourceAsStream3 = hh.class.getResourceAsStream("/mchost-compat/reviewed-passive-fog-peer-sha256.txt");
                if (resourceAsStream3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(resourceAsStream3, sg.a.f32172a), 8192);
                try {
                    Set setS2 = wf.m.S0(androidx.room.p0.m(bufferedReader3));
                    bufferedReader3.close();
                    int size2 = setS2.size();
                    if (1 <= size2 && size2 < 129 && setS2.contains("e6945f170729829b42ea2716e25db16f5251ffa91dd834b94d069792f79ebf7b")) {
                        Set<String> set3 = setS2;
                        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                            for (String str3 : set3) {
                                if (x8.b.g("[a-f0-9]{64}", "compile(...)", str3, "input", str3)) {
                                }
                            }
                        }
                        return setS2;
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        v6.a.e(bufferedReader3, th6);
                        throw th7;
                    }
                }
            case 13:
                return WebViewAdPlayer.sendActivityDestroyed$lambda$19();
            case 14:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 15:
                return Long.valueOf(SdkProperties.getInitializationTime());
            case 16:
                return Long.valueOf(SystemClock.elapsedRealtimeNanos());
            case 17:
                return CommonAdViewerExposedFunctionsKt.writeStorage();
            case 18:
                return CommonAdViewerExposedFunctionsKt.readStorage();
            case 19:
                return CommonAdViewerExposedFunctionsKt.showOfferwallAd();
            case 20:
                return CommonAdViewerExposedFunctionsKt.deleteStorage();
            case 21:
                return CommonAdViewerExposedFunctionsKt.clearStorage();
            case 22:
                return CommonAdViewerExposedFunctionsKt.getKeysStorage();
            case 23:
                return CommonAdViewerExposedFunctionsKt.getStorage();
            case 24:
                return CommonAdViewerExposedFunctionsKt.setStorage();
            case 25:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 26:
                return ServiceProvider.initialize$lambda$246$lambda$190();
            case 27:
                return ServiceProvider.initialize$lambda$246$lambda$201();
            case 28:
                return ServiceProvider.initialize$lambda$246$lambda$229();
            default:
                return ServiceProvider.initialize$lambda$246$lambda$236();
        }
    }

    public /* synthetic */ w0(androidx.room.j jVar) {
        this.f898a = 2;
    }
}

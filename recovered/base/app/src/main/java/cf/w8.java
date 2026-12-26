package cf;

import com.unity3d.services.core.network.model.HttpRequest;
import java.util.Set;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w8 f5168a = new w8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f5169b = wf.l.W(new String[]{"api.modrinth.com", "cdn.modrinth.com", "github.com", "raw.githubusercontent.com", "gitlab.com", "release-assets.githubusercontent.com", "objects.githubusercontent.com", "meta.fabricmc.net", "maven.fabricmc.net", "libraries.minecraft.net", "piston-meta.mojang.com", "piston-data.mojang.com", "launchermeta.mojang.com", "maven.minecraftforge.net", "maven.neoforged.net", "meta.quiltmc.org", "maven.quiltmc.org"});

    public static String a(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        return b(value, f5169b);
    }

    public static String b(String str, Set set) throws sc {
        int i4 = 0;
        while (true) {
            int length = str.length();
            wf.u uVar = wf.u.f35061a;
            if (i4 >= length) {
                HttpUrl.f28952k.getClass();
                HttpUrl httpUrlE = HttpUrl.Companion.e(str);
                if (httpUrlE == null) {
                    throw new sc("INVALID_URL", "Invalid download URL.", uVar);
                }
                if (kotlin.jvm.internal.m.a(httpUrlE.f28954a, HttpRequest.DEFAULT_SCHEME) && set.contains(httpUrlE.f28957d) && httpUrlE.f28958e == 443 && httpUrlE.f28955b.length() <= 0 && httpUrlE.f28956c.length() <= 0 && httpUrlE.f28961h == null) {
                    return httpUrlE.f28962i;
                }
                throw new sc("INVALID_URL", "Download host or scheme is not permitted.", uVar);
            }
            char cCharAt = str.charAt(i4);
            if (l3.F(cCharAt) || cCharAt == '\\') {
                throw new sc("INVALID_URL", "Invalid download URL.", uVar);
            }
            i4++;
        }
    }
}

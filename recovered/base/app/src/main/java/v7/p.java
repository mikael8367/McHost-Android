package v7;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.fp;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f34156g = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a8.f f34157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f34158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.a f34160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Random f34161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34162f;

    public p() {
        a8.f fVar = new a8.f();
        n nVar = new n(new fp("com.google.android.gms.ads.AdManagerCreatorImpl", 4), new fp("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", 3), new fp("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl", 2), new fp("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl", 0), new fp("com.google.android.gms.ads.AdOverlayCreatorImpl", 1), new fp("com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl", 5));
        a8.a aVar = new a8.a(0, ModuleDescriptor.MODULE_VERSION, true);
        Random random = new Random();
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        String string = new BigInteger(1, byteArray).toString();
        for (int i4 = 0; i4 < 2; i4++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                string = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        this.f34157a = fVar;
        this.f34158b = nVar;
        this.f34159c = false;
        this.f34160d = aVar;
        this.f34161e = random;
        this.f34162f = string;
    }

    public static void a() {
        f34156g.f34159c = false;
    }
}

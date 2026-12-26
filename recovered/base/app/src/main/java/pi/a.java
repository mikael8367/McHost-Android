package pi;

import com.google.android.gms.internal.p000firebaseauthapi.e6;
import java.security.MessageDigest;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends e6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f30051e;

    public a(int i4) {
        this.f30050d = i4;
        switch (i4) {
            case 1:
                this.f16393b = 32;
                this.f16394c = "SHA-256";
                this.f30051e = MessageDigest.getInstance("SHA-256");
                break;
            default:
                this.f30051e = new CRC32();
                this.f16393b = 4;
                this.f16394c = "CRC32";
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e6
    public final byte[] a() {
        int i4 = this.f30050d;
        Object obj = this.f30051e;
        switch (i4) {
            case 0:
                CRC32 crc32 = (CRC32) obj;
                long value = crc32.getValue();
                byte[] bArr = {(byte) value, (byte) (value >>> 8), (byte) (value >>> 16), (byte) (value >>> 24)};
                crc32.reset();
                return bArr;
            default:
                MessageDigest messageDigest = (MessageDigest) obj;
                byte[] bArrDigest = messageDigest.digest();
                messageDigest.reset();
                return bArrDigest;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.e6
    public final void b(byte[] bArr, int i4, int i10) {
        switch (this.f30050d) {
            case 0:
                ((CRC32) this.f30051e).update(bArr, i4, i10);
                break;
            default:
                ((MessageDigest) this.f30051e).update(bArr, i4, i10);
                break;
        }
    }
}

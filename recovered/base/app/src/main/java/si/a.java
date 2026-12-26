package si;

import cf.pc;
import com.google.android.gms.internal.p000firebaseauthapi.e6;
import java.io.DataInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import oi.c;
import oi.o;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f32310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f32311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f32314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e6 f32315f;

    public a() {
        c cVar = new c();
        this.f32311b = 0L;
        this.f32312c = 0L;
        this.f32313d = 0L;
        this.f32314e = 0L;
        this.f32310a = cVar;
        try {
            this.f32315f = new pi.a(1);
        } catch (NoSuchAlgorithmException unused) {
            this.f32315f = new pi.a(0);
        }
    }

    public final void a(long j, long j10) throws c {
        this.f32311b += (3 + j) & (-4);
        this.f32312c += j10;
        this.f32313d += (long) (pc.j(j10) + pc.j(j));
        long j11 = this.f32314e + 1;
        this.f32314e = j11;
        if (this.f32311b >= 0 && this.f32312c >= 0 && ((((long) (pc.j(j11) + 1)) + this.f32313d + 7) & (-4)) <= 17179869184L) {
            if (((((long) (pc.j(this.f32314e) + 1)) + this.f32313d + 7) & (-4)) + this.f32311b + 12 + 12 >= 0) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
                byteBufferAllocate.putLong(j);
                byteBufferAllocate.putLong(j10);
                byte[] bArrArray = byteBufferAllocate.array();
                e6 e6Var = this.f32315f;
                e6Var.getClass();
                e6Var.b(bArrArray, 0, bArrArray.length);
                return;
            }
        }
        throw this.f32310a;
    }

    public final void b(InputStream inputStream) throws c {
        CRC32 crc32 = new CRC32();
        crc32.update(0);
        CheckedInputStream checkedInputStream = new CheckedInputStream(inputStream, crc32);
        if (pc.g(checkedInputStream) != this.f32314e) {
            throw new c("XZ Block Header or the start of XZ Index is corrupt");
        }
        a aVar = new a();
        for (long j = 0; j < this.f32314e; j++) {
            try {
                aVar.a(pc.g(checkedInputStream), pc.g(checkedInputStream));
                if (aVar.f32311b > this.f32311b || aVar.f32312c > this.f32312c || aVar.f32313d > this.f32313d) {
                    throw new c("XZ Index is corrupt");
                }
            } catch (o unused) {
                throw new c("XZ Index is corrupt");
            }
        }
        if (aVar.f32311b != this.f32311b || aVar.f32312c != this.f32312c || aVar.f32313d != this.f32313d || !Arrays.equals(aVar.f32315f.a(), this.f32315f.a())) {
            throw new c("XZ Index is corrupt");
        }
        DataInputStream dataInputStream = new DataInputStream(checkedInputStream);
        for (int iJ = (int) (3 & (4 - ((((long) (pc.j(this.f32314e) + 1)) + this.f32313d) + 4))); iJ > 0; iJ--) {
            if (dataInputStream.readUnsignedByte() != 0) {
                throw new c("XZ Index is corrupt");
            }
        }
        long value = crc32.getValue();
        for (int i4 = 0; i4 < 4; i4++) {
            if (((value >>> (i4 * 8)) & 255) != dataInputStream.readUnsignedByte()) {
                throw new c("XZ Index is corrupt");
            }
        }
    }
}

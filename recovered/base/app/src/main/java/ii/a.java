package ii;

import di.c;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f23876a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f23879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23880e;

    public a() {
        synchronized (this) {
            k(1024);
        }
    }

    public final synchronized byte[] I() {
        byte[] bArr;
        int i4 = this.f23880e;
        if (i4 == 0) {
            bArr = c.f20336a;
        } else {
            byte[] bArr2 = c.f20336a;
            byte[] bArr3 = new byte[i4];
            ArrayList arrayList = this.f23876a;
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                byte[] bArr4 = (byte[]) obj;
                int iMin = Math.min(bArr4.length, i4);
                System.arraycopy(bArr4, 0, bArr3, i10, iMin);
                i10 += iMin;
                i4 -= iMin;
                if (i4 == 0) {
                    break;
                }
            }
            bArr = bArr3;
        }
        return bArr;
    }

    public final void k(int i4) {
        int i10 = this.f23877b;
        ArrayList arrayList = this.f23876a;
        if (i10 < arrayList.size() - 1) {
            this.f23878c += this.f23879d.length;
            int i11 = this.f23877b + 1;
            this.f23877b = i11;
            this.f23879d = (byte[]) arrayList.get(i11);
            return;
        }
        byte[] bArr = this.f23879d;
        if (bArr == null) {
            this.f23878c = 0;
        } else {
            i4 = Math.max(bArr.length << 1, i4 - this.f23878c);
            this.f23878c += this.f23879d.length;
        }
        this.f23877b++;
        byte[] bArr2 = c.f20336a;
        byte[] bArr3 = new byte[i4];
        this.f23879d = bArr3;
        arrayList.add(bArr3);
    }

    public final String toString() {
        return new String(I(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i4, int i10) {
        int i11;
        if (i4 < 0 || i4 > bArr.length || i10 < 0 || (i11 = i4 + i10) > bArr.length || i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == 0) {
            return;
        }
        synchronized (this) {
            int i12 = this.f23880e;
            int i13 = i12 + i10;
            int i14 = i12 - this.f23878c;
            while (i10 > 0) {
                int iMin = Math.min(i10, this.f23879d.length - i14);
                System.arraycopy(bArr, i11 - i10, this.f23879d, i14, iMin);
                i10 -= iMin;
                if (i10 > 0) {
                    k(i13);
                    i14 = 0;
                }
            }
            this.f23880e = i13;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i4) {
        int i10 = this.f23880e;
        int i11 = i10 - this.f23878c;
        if (i11 == this.f23879d.length) {
            k(i10 + 1);
            i11 = 0;
        }
        this.f23879d[i11] = (byte) i4;
        this.f23880e++;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

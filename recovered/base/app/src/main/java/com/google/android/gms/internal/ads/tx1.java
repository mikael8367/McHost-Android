package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tx1 extends n20 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s81 f13364i;
    public s81 j;

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:64:0x0124  */
    @Override // com.google.android.gms.internal.ads.f20
    public final void b(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i4;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        s81 s81Var = this.j;
        s81Var.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferE = e(((iLimit - iPosition) / this.f10744b.f9237d) * this.f10745c.f9237d);
        while (iPosition < iLimit) {
            for (int i14 = 0; i14 < s81Var.f12727b; i14++) {
                int iF = (zr0.f(this.f10744b.f9236c) * s81Var.a(i14)) + iPosition;
                int i15 = this.f10744b.f9236c;
                if (i15 == 2) {
                    byteBufferE.putShort(byteBuffer.getShort(iF));
                } else if (i15 == 3) {
                    byteBufferE.put(byteBuffer.get(iF));
                } else if (i15 == 4) {
                    byteBufferE.putFloat(byteBuffer.getFloat(iF));
                } else if (i15 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i4 = iF;
                    } else {
                        i4 = iF + 2;
                    }
                    byte b10 = byteBuffer.get(i4);
                    byte b11 = byteBuffer.get(iF + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iF += 2;
                    }
                    i10 = ((b10 << 24) & (-16777216)) | ((b11 << 16) & 16711680) | ((byteBuffer.get(iF) << 8) & 65280);
                    i11 = i10 >> 8;
                    if ((i11 & (-16777216)) != 0 || (i11 & (-8388608)) == -8388608) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iz.L(z2, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    iz.l(byteBufferE.remaining() >= 3);
                    if (byteBufferE.order() == byteOrder) {
                        i12 = (i10 >> 24) & 255;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b12 = (byte) i12;
                    int i16 = (i10 >> 16) & 255;
                    if (byteBufferE.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i10 >> 24) & 255;
                    }
                    byteBufferE.put(b12).put((byte) i16).put((byte) i13);
                } else if (i15 == 22) {
                    byteBufferE.putInt(byteBuffer.getInt(iF));
                } else if (i15 == 268435456) {
                    byteBufferE.putShort(byteBuffer.getShort(iF));
                } else if (i15 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i4 = iF;
                    } else {
                        i4 = iF + 2;
                    }
                    byte b13 = byteBuffer.get(i4);
                    byte b14 = byteBuffer.get(iF + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iF += 2;
                    }
                    i10 = ((b13 << 24) & (-16777216)) | ((b14 << 16) & 16711680) | ((byteBuffer.get(iF) << 8) & 65280);
                    i11 = i10 >> 8;
                    if ((i11 & (-16777216)) != 0) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    iz.L(z2, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    iz.l(byteBufferE.remaining() >= 3);
                    if (byteBufferE.order() == byteOrder) {
                        i12 = (i10 >> 24) & 255;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b15 = (byte) i12;
                    int i17 = (i10 >> 16) & 255;
                    if (byteBufferE.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i10 >> 24) & 255;
                    }
                    byteBufferE.put(b15).put((byte) i17).put((byte) i13);
                } else if (i15 != 1610612736) {
                    if (i15 != 1879048192) {
                        if (i15 == 1895825408) {
                            byteBufferE.putFloat(byteBuffer.getFloat(iF));
                        } else if (i15 != 1912602624) {
                            throw new IllegalStateException(s.f0.m(i15, "Unexpected encoding: ", new StringBuilder(String.valueOf(i15).length() + 21)));
                        }
                    }
                    byteBufferE.putDouble(byteBuffer.getDouble(iF));
                } else {
                    byteBufferE.putInt(byteBuffer.getInt(iF));
                }
            }
            iPosition += this.f10744b.f9237d;
        }
        byteBuffer.position(iLimit);
        byteBufferE.flip();
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final j00 f(j00 j00Var) throws t10 {
        s81 s81Var = this.f13364i;
        if (s81Var == null) {
            return j00.f9233e;
        }
        int i4 = j00Var.f9236c;
        if (!zr0.d(i4)) {
            throw new t10("Unhandled input format:", j00Var);
        }
        int i10 = s81Var.f12727b;
        int i11 = j00Var.f9235b;
        boolean z2 = i11 != i10;
        int i12 = 0;
        while (i12 < i10) {
            int iA = s81Var.a(i12);
            if (iA >= i11) {
                String string = s81Var.toString();
                throw new t10(a4.a.j(new StringBuilder(string.length() + 59), "Channel map (", string, ") trying to access non-existent input channel."), j00Var);
            }
            z2 |= iA != i12;
            i12++;
        }
        return z2 ? new j00(j00Var.f9234a, i10, i4) : j00.f9233e;
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void h() {
        this.j = this.f13364i;
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final void i() {
        this.j = null;
        this.f13364i = null;
    }
}

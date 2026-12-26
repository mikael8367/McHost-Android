package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s40 extends n20 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f12614i;

    public static void j(int i4, ByteBuffer byteBuffer) {
        float f10 = (float) (((double) i4) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f10) ? 0 : Float.floatToIntBits(f10));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    @Override // com.google.android.gms.internal.ads.f20
    public final void b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferE;
        switch (this.f12614i) {
            case 0:
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                int i4 = iLimit - iPosition;
                int i10 = this.f10744b.f9236c;
                if (i10 == 3) {
                    i4 += i4;
                } else if (i10 == 4) {
                    i4 /= 2;
                } else {
                    if (i10 != 21) {
                        if (i10 == 22) {
                            i4 /= 2;
                        } else if (i10 != 268435456) {
                            if (i10 != 1342177280) {
                                if (i10 == 1610612736) {
                                    i4 /= 2;
                                } else {
                                    if (i10 != 1879048192) {
                                        if (i10 == 1895825408) {
                                            i4 /= 2;
                                        } else if (i10 != 1912602624) {
                                            throw new IllegalStateException();
                                        }
                                    }
                                    i4 /= 4;
                                }
                            }
                        }
                    }
                    i4 /= 3;
                    i4 += i4;
                }
                ByteBuffer byteBufferE2 = e(i4);
                int i11 = this.f10744b.f9236c;
                if (i11 == 3) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put((byte) 0);
                        byteBufferE2.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                        iPosition++;
                    }
                } else if (i11 == 4) {
                    while (iPosition < iLimit) {
                        float f10 = byteBuffer.getFloat(iPosition);
                        String str = zr0.f15760a;
                        short sMax = (short) (Math.max(-1.0f, Math.min(f10, 1.0f)) * 32767.0f);
                        byteBufferE2.put((byte) (sMax & 255));
                        byteBufferE2.put((byte) ((sMax >> 8) & 255));
                        iPosition += 4;
                    }
                } else if (i11 == 21) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put(byteBuffer.get(iPosition + 1));
                        byteBufferE2.put(byteBuffer.get(iPosition + 2));
                        iPosition += 3;
                    }
                } else if (i11 == 22) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put(byteBuffer.get(iPosition + 2));
                        byteBufferE2.put(byteBuffer.get(iPosition + 3));
                        iPosition += 4;
                    }
                } else if (i11 == 268435456) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put(byteBuffer.get(iPosition + 1));
                        byteBufferE2.put(byteBuffer.get(iPosition));
                        iPosition += 2;
                    }
                } else if (i11 == 1342177280) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put(byteBuffer.get(iPosition + 1));
                        byteBufferE2.put(byteBuffer.get(iPosition));
                        iPosition += 3;
                    }
                } else if (i11 == 1610612736) {
                    while (iPosition < iLimit) {
                        byteBufferE2.put(byteBuffer.get(iPosition + 1));
                        byteBufferE2.put(byteBuffer.get(iPosition));
                        iPosition += 4;
                    }
                } else if (i11 == 1879048192) {
                    while (iPosition < iLimit) {
                        short sMax2 = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(iPosition), 1.0d)) * 32767.0d);
                        byteBufferE2.put((byte) (sMax2 & 255));
                        byteBufferE2.put((byte) ((sMax2 >> 8) & 255));
                        iPosition += 8;
                    }
                } else if (i11 == 1895825408) {
                    while (iPosition < iLimit) {
                        float fIntBitsToFloat = Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition)));
                        String str2 = zr0.f15760a;
                        short sMax3 = (short) (Math.max(-1.0f, Math.min(fIntBitsToFloat, 1.0f)) * 32767.0f);
                        byteBufferE2.put((byte) (sMax3 & 255));
                        byteBufferE2.put((byte) ((sMax3 >> 8) & 255));
                        iPosition += 4;
                    }
                } else {
                    if (i11 != 1912602624) {
                        throw new IllegalStateException();
                    }
                    while (iPosition < iLimit) {
                        short sMax4 = (short) (Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))), 1.0d)) * 32767.0d);
                        byteBufferE2.put((byte) (sMax4 & 255));
                        byteBufferE2.put((byte) ((sMax4 >> 8) & 255));
                        iPosition += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                byteBufferE2.flip();
                return;
            default:
                int iPosition2 = byteBuffer.position();
                int iLimit2 = byteBuffer.limit();
                int i12 = iLimit2 - iPosition2;
                int i13 = this.f10744b.f9236c;
                if (i13 == 2) {
                    byteBufferE = e(i12 + i12);
                    while (iPosition2 < iLimit2) {
                        j(byteBuffer.getShort(iPosition2) << 16, byteBufferE);
                        iPosition2 += 2;
                    }
                } else if (i13 == 3) {
                    byteBufferE = e(i12 * 4);
                    while (iPosition2 < iLimit2) {
                        j(((byteBuffer.get(iPosition2) & 255) - 128) << 24, byteBufferE);
                        iPosition2++;
                    }
                } else if (i13 == 21) {
                    byteBufferE = e((i12 / 3) * 4);
                    while (iPosition2 < iLimit2) {
                        j((byteBuffer.get(iPosition2 + 2) << 24) | ((byteBuffer.get(iPosition2 + 1) & 255) << 16) | ((byteBuffer.get(iPosition2) & 255) << 8), byteBufferE);
                        iPosition2 += 3;
                    }
                } else if (i13 == 22) {
                    byteBufferE = e(i12);
                    while (iPosition2 < iLimit2) {
                        j(byteBuffer.getInt(iPosition2), byteBufferE);
                        iPosition2 += 4;
                    }
                } else if (i13 == 268435456) {
                    byteBufferE = e(i12 + i12);
                    while (iPosition2 < iLimit2) {
                        j(Short.reverseBytes(byteBuffer.getShort(iPosition2)) << 16, byteBufferE);
                        iPosition2 += 2;
                    }
                } else if (i13 == 1342177280) {
                    byteBufferE = e((i12 / 3) * 4);
                    while (iPosition2 < iLimit2) {
                        j((byteBuffer.get(iPosition2) << 24) | ((byteBuffer.get(iPosition2 + 1) & 255) << 16) | ((byteBuffer.get(iPosition2 + 2) & 255) << 8), byteBufferE);
                        iPosition2 += 3;
                    }
                } else if (i13 == 1610612736) {
                    byteBufferE = e(i12);
                    while (iPosition2 < iLimit2) {
                        j(Integer.reverseBytes(byteBuffer.getInt(iPosition2)), byteBufferE);
                        iPosition2 += 4;
                    }
                } else if (i13 == 1879048192) {
                    byteBufferE = e(i12 / 2);
                    while (iPosition2 < iLimit2) {
                        byteBufferE.putFloat((float) byteBuffer.getDouble(iPosition2));
                        iPosition2 += 8;
                    }
                } else if (i13 == 1895825408) {
                    byteBufferE = e(i12);
                    while (iPosition2 < iLimit2) {
                        byteBufferE.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition2))));
                        iPosition2 += 4;
                    }
                } else {
                    if (i13 != 1912602624) {
                        throw new IllegalStateException();
                    }
                    byteBufferE = e(i12 / 2);
                    while (iPosition2 < iLimit2) {
                        byteBufferE.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition2))));
                        iPosition2 += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                byteBufferE.flip();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.n20
    public final j00 f(j00 j00Var) throws t10 {
        switch (this.f12614i) {
            case 0:
                int i4 = j00Var.f9236c;
                if (zr0.d(i4)) {
                    return i4 != 2 ? new j00(j00Var.f9234a, j00Var.f9235b, 2) : j00.f9233e;
                }
                throw new t10("Unhandled input format:", j00Var);
            default:
                int i10 = j00Var.f9236c;
                if (zr0.d(i10)) {
                    return i10 != 4 ? new j00(j00Var.f9234a, j00Var.f9235b, 4) : j00.f9233e;
                }
                throw new t10("Unhandled input format:", j00Var);
        }
    }
}

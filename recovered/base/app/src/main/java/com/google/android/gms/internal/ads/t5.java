package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import com.google.protobuf.CodedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t5 implements f6, zi1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f13109d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f13110e = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f13111f = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f13114c;

    public t5(int i4) {
        switch (i4) {
            case 6:
                this.f13114c = new u50(21);
                this.f13112a = 8000;
                this.f13113b = 8000;
                break;
            default:
                this.f13114c = new byte[8];
                break;
        }
    }

    public static final void d(ByteBuffer byteBuffer, long j, int i4, int i10, boolean z2) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(true != z2 ? (byte) 0 : (byte) 2);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i4);
        byteBuffer.putInt(0);
        byteBuffer.put(iz.a(i10));
    }

    public static long e(int i4, boolean z2, byte[] bArr) {
        long j = ((long) bArr[0]) & 255;
        if (z2) {
            j &= ~f13109d[i4 - 1];
        }
        for (int i10 = 1; i10 < i4; i10++) {
            j = (j << 8) | (((long) bArr[i10]) & 255);
        }
        return j;
    }

    public String a(ArrayList arrayList, ArrayList arrayList2) {
        boolean z2;
        int i4 = this.f13112a;
        Collections.sort(arrayList2, new d(18));
        HashSet hashSet = new HashSet();
        loop0: for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((pi) arrayList2.get(i10)).f11660e), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                    String str = strArrSplit[i11];
                    if (str.contains("'")) {
                        StringBuilder sb2 = new StringBuilder(str);
                        int i12 = 1;
                        boolean z8 = false;
                        while (true) {
                            int i13 = i12 + 2;
                            if (i13 > sb2.length()) {
                                break;
                            }
                            if (sb2.charAt(i12) == '\'') {
                                char c10 = ' ';
                                if (sb2.charAt(i12 - 1) != ' ') {
                                    int i14 = i12 + 1;
                                    if (sb2.charAt(i14) == 's' || sb2.charAt(i14) == 'S') {
                                        if (i13 != sb2.length()) {
                                            c10 = ' ';
                                            if (sb2.charAt(i13) == ' ') {
                                            }
                                        } else {
                                            c10 = ' ';
                                        }
                                        sb2.insert(i12, c10);
                                        i12 = i13;
                                    } else {
                                        c10 = ' ';
                                    }
                                    sb2.setCharAt(i12, c10);
                                } else {
                                    sb2.setCharAt(i12, c10);
                                }
                                z8 = true;
                            }
                            i12++;
                        }
                        z2 = true;
                        String string = z8 ? sb2.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    } else {
                        z2 = true;
                    }
                    String[] strArrD = bp1.D(str, z2);
                    int length = strArrD.length;
                    int i15 = this.f13113b;
                    if (length >= i15) {
                        for (int i16 = 0; i16 < strArrD.length; i16++) {
                            String strConcat = "";
                            for (int i17 = 0; i17 < i15; i17++) {
                                int i18 = i16 + i17;
                                if (i18 >= strArrD.length) {
                                    break;
                                }
                                if (i17 > 0) {
                                    strConcat = strConcat.concat(" ");
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrD[i18]));
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= i4) {
                                break loop0;
                            }
                        }
                        if (hashSet.size() >= i4) {
                            break loop0;
                        }
                    }
                }
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(CodedOutputStream.DEFAULT_BUFFER_SIZE);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((ti) this.f13114c).s((String) it.next()));
            } catch (IOException e10) {
                int i19 = z7.z.f37050b;
                a8.m.d("Error while writing hash to byteStream", e10);
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException e11) {
            int i20 = z7.z.f37050b;
            a8.m.d("HashManager: Unable to convert to Base64.", e11);
        }
        try {
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toString();
        } catch (IOException e12) {
            int i21 = z7.z.f37050b;
            a8.m.d("HashManager: Unable to convert to Base64.", e12);
            return "";
        }
    }

    public void b(cu1 cu1Var, List list) {
        int length;
        ByteBuffer byteBuffer;
        int i4;
        ByteBuffer byteBuffer2 = cu1Var.f7010e;
        byteBuffer2.getClass();
        if (byteBuffer2.limit() - cu1Var.f7010e.position() == 0) {
            return;
        }
        byte[] bArr = null;
        if (this.f13112a == 2 && (list.size() == 1 || list.size() == 3)) {
            bArr = (byte[]) list.get(0);
        }
        ByteBuffer byteBuffer3 = cu1Var.f7010e;
        int iPosition = byteBuffer3.position();
        int iLimit = byteBuffer3.limit();
        int i10 = iLimit - iPosition;
        int i11 = (i10 + 255) / 255;
        int i12 = i11 + 27 + i10;
        if (this.f13112a == 2) {
            length = bArr != null ? bArr.length + 28 : 47;
            i12 += length + 44;
        } else {
            length = 0;
        }
        if (((ByteBuffer) this.f13114c).capacity() < i12) {
            this.f13114c = ByteBuffer.allocate(i12).order(ByteOrder.LITTLE_ENDIAN);
        } else {
            ((ByteBuffer) this.f13114c).clear();
        }
        ByteBuffer byteBuffer4 = (ByteBuffer) this.f13114c;
        if (this.f13112a == 2) {
            if (bArr != null) {
                byteBuffer = byteBuffer4;
                i4 = 22;
                d(byteBuffer, 0L, 0, 1, true);
                int length2 = bArr.length;
                byteBuffer.put(iz.a(length2));
                byteBuffer.put(bArr);
                int i13 = length2 + 28;
                byteBuffer.putInt(22, zr0.h(byteBuffer.arrayOffset(), byteBuffer.array(), i13, 0));
                byteBuffer.position(i13);
            } else {
                byteBuffer = byteBuffer4;
                i4 = 22;
                byteBuffer.put(f13110e);
            }
            byteBuffer.put(f13111f);
        } else {
            byteBuffer = byteBuffer4;
            i4 = 22;
        }
        int iG = this.f13113b + ((int) ((tt.G(byteBuffer3.get(0), byteBuffer3.limit() > 1 ? byteBuffer3.get(1) : (byte) 0) * 48000) / 1000000));
        this.f13113b = iG;
        int i14 = i4;
        ByteBuffer byteBuffer5 = byteBuffer;
        d(byteBuffer5, iG, this.f13112a, i11, false);
        for (int i15 = 0; i15 < i11; i15++) {
            if (i10 >= 255) {
                byteBuffer5.put((byte) -1);
                i10 -= 255;
            } else {
                byteBuffer5.put((byte) i10);
                i10 = 0;
            }
        }
        while (iPosition < iLimit) {
            byteBuffer5.put(byteBuffer3.get(iPosition));
            iPosition++;
        }
        byteBuffer3.position(byteBuffer3.limit());
        byteBuffer5.flip();
        if (this.f13112a == 2) {
            byteBuffer5.putInt(length + 66, zr0.h(byteBuffer5.arrayOffset() + length + 44, byteBuffer5.array(), byteBuffer5.limit() - byteBuffer5.position(), 0));
        } else {
            byteBuffer5.putInt(i14, zr0.h(byteBuffer5.arrayOffset(), byteBuffer5.array(), byteBuffer5.limit() - byteBuffer5.position(), 0));
        }
        this.f13112a++;
        this.f13114c = byteBuffer5;
        cu1Var.j();
        cu1Var.k(((ByteBuffer) this.f13114c).remaining());
        cu1Var.f7010e.put((ByteBuffer) this.f13114c);
        cu1Var.m();
    }

    public long c(q2 q2Var, boolean z2, boolean z8, int i4) {
        int i10;
        byte[] bArr = (byte[]) this.f13114c;
        if (this.f13112a == 0) {
            if (!q2Var.j(bArr, 0, 1, z2)) {
                return -1L;
            }
            int i11 = bArr[0] & 255;
            int i12 = 0;
            while (true) {
                if (i12 >= 8) {
                    i10 = -1;
                    break;
                }
                i10 = i12 + 1;
                if ((f13109d[i12] & ((long) i11)) != 0) {
                    break;
                }
                i12 = i10;
            }
            this.f13113b = i10;
            if (i10 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f13112a = 1;
        }
        int i13 = this.f13113b;
        if (i13 > i4) {
            this.f13112a = 0;
            return -2L;
        }
        if (i13 != 1) {
            q2Var.d(bArr, 1, i13 - 1);
        }
        this.f13112a = 0;
        return e(this.f13113b, z8, bArr);
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zza() {
        return this.f13113b;
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zzb() {
        return this.f13112a;
    }

    @Override // com.google.android.gms.internal.ads.f6
    public int zzc() {
        int i4 = this.f13112a;
        return i4 == -1 ? ((bn0) this.f13114c).h() : i4;
    }

    @Override // com.google.android.gms.internal.ads.zi1
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public yj1 mo47zza() {
        return new ep1(null, this.f13112a, this.f13113b, false, (u50) this.f13114c);
    }

    public /* synthetic */ t5(int i4, Object obj, int i10) {
        this.f13112a = i4;
        this.f13113b = i10;
        this.f13114c = obj;
    }
}

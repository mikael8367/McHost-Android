package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.display.DisplayManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.os.RemoteException;
import android.util.Pair;
import android.view.Display;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class hf1 implements s2 {
    public static Task F;
    public static com.google.android.gms.internal.p000firebaseauthapi.f G;
    public static final /* synthetic */ int N = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f8630a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f8631b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f8632c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ob f8633d = new ob("gads:pan:experiment_id", 4, "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final hi f8634e = new hi(14);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final hi f8635f = new hi(29);
    public static final ha0 C = new ha0(10);
    public static final ha0 D = new ha0(18);
    public static final ha0 E = new ha0(25);
    public static final Object H = new Object();
    public static final sn0 I = new sn0(13);
    public static final sn0 J = new sn0(19);
    public static final oe1 K = new oe1(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final bc0 L = new bc0(16, new ju0(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, 8), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final byte[] M = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static void A(gl0 gl0Var) {
        gl0Var.f(3);
        gl0Var.f(8);
        boolean zG = gl0Var.g();
        boolean zG2 = gl0Var.g();
        if (zG) {
            gl0Var.f(5);
        }
        if (zG2) {
            gl0Var.f(6);
        }
    }

    public static void B(String str, boolean z2) throws sd0 {
        if (z2) {
            return;
        }
        s61 s61Var = v61.f13811b;
        throw new sd0(str, r71.f12346e);
    }

    public static /* synthetic */ boolean C(long[] jArr) {
        long[] jArr2 = new long[11];
        System.arraycopy(jArr, 0, jArr2, 0, 10);
        bp1.M(jArr2);
        byte[] bArrA0 = bp1.a0(jArr2);
        for (int i4 = 0; i4 < 32; i4++) {
            if (bArrA0[i4] != 0) {
                return true;
            }
        }
        return false;
    }

    public static int D(gl0 gl0Var, int i4, int i10, int i11) {
        iz.l(Math.max(Math.max(i4, i10), i11) <= 31);
        int i12 = (1 << i4) - 1;
        int i13 = (1 << i10) - 1;
        Math.addExact(Math.addExact(i12, i13), 1 << i11);
        if (gl0Var.b() >= i4) {
            int iH = gl0Var.h(i4);
            if (iH == i12) {
                if (gl0Var.b() >= i10) {
                    int iH2 = gl0Var.h(i10);
                    iH += iH2;
                    if (iH2 == i13) {
                        if (gl0Var.b() >= i11) {
                            return gl0Var.h(i11) + iH;
                        }
                    }
                }
            }
            return iH;
        }
        return -1;
    }

    public static void E(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    public static boolean F(String str) throws sd0 {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        B("No EGL display.", !eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY));
        B("Error in eglInitialize.", EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0));
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            String strEglQueryString = EGL14.eglQueryString(eGLDisplayEglGetDisplay, 12373);
            return strEglQueryString != null && strEglQueryString.contains(str);
        }
        throw new sd0("Error in getDefaultEglDisplay, error code: 0x".concat(String.valueOf(Integer.toHexString(iEglGetError))), v61.j(Integer.valueOf(iEglGetError)));
    }

    public static void G(bc0 bc0Var, u50 u50Var, oe1 oe1Var) {
        ju0 ju0Var = (ju0) u50Var.f13491b;
        ju0 ju0Var2 = (ju0) bc0Var.f6535b;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) ju0Var2.f9494b;
        long[] jArr3 = (long[]) ju0Var.f9495c;
        long[] jArr4 = (long[]) ju0Var.f9494b;
        bp1.s(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) ju0Var2.f9495c;
        bp1.A(jArr5, jArr3, jArr4);
        bp1.P(jArr5, jArr5, oe1Var.f11300b);
        long[] jArr6 = oe1Var.f11299a;
        long[] jArr7 = (long[]) ju0Var2.f9496d;
        bp1.P(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) bc0Var.f6536c;
        bp1.P(jArr8, (long[]) u50Var.f13492c, oe1Var.f11301c);
        oe1Var.a(jArr2, (long[]) ju0Var.f9496d);
        bp1.s(jArr, jArr2, jArr2);
        bp1.A(jArr2, jArr7, jArr5);
        bp1.s(jArr5, jArr7, jArr5);
        bp1.s(jArr7, jArr, jArr8);
        bp1.A(jArr8, jArr, jArr8);
    }

    public static void H(bc0 bc0Var, u50 u50Var, oe1 oe1Var) {
        ju0 ju0Var = (ju0) u50Var.f13491b;
        ju0 ju0Var2 = (ju0) bc0Var.f6535b;
        long[] jArr = new long[10];
        long[] jArr2 = (long[]) ju0Var2.f9494b;
        long[] jArr3 = (long[]) ju0Var.f9495c;
        long[] jArr4 = (long[]) ju0Var.f9494b;
        bp1.s(jArr2, jArr3, jArr4);
        long[] jArr5 = (long[]) ju0Var2.f9495c;
        bp1.A(jArr5, jArr3, jArr4);
        bp1.P(jArr5, jArr5, oe1Var.f11299a);
        long[] jArr6 = oe1Var.f11300b;
        long[] jArr7 = (long[]) ju0Var2.f9496d;
        bp1.P(jArr7, jArr2, jArr6);
        long[] jArr8 = (long[]) bc0Var.f6536c;
        bp1.P(jArr8, (long[]) u50Var.f13492c, oe1Var.f11301c);
        oe1Var.a(jArr2, (long[]) ju0Var.f9496d);
        bp1.s(jArr, jArr2, jArr2);
        bp1.A(jArr2, jArr7, jArr5);
        bp1.s(jArr5, jArr7, jArr5);
        bp1.A(jArr7, jArr, jArr8);
        bp1.s(jArr8, jArr, jArr8);
    }

    public static void I(bc0 bc0Var, ju0 ju0Var) {
        ju0 ju0Var2 = (ju0) bc0Var.f6535b;
        long[] jArr = (long[]) ju0Var2.f9494b;
        long[] jArr2 = (long[]) ju0Var.f9494b;
        long[] jArr3 = new long[10];
        bp1.U(jArr, jArr2);
        long[] jArr4 = (long[]) ju0Var2.f9496d;
        long[] jArr5 = (long[]) ju0Var.f9495c;
        bp1.U(jArr4, jArr5);
        long[] jArr6 = (long[]) bc0Var.f6536c;
        bp1.U(jArr6, (long[]) ju0Var.f9496d);
        bp1.s(jArr6, jArr6, jArr6);
        long[] jArr7 = (long[]) ju0Var2.f9495c;
        bp1.s(jArr7, jArr2, jArr5);
        bp1.U(jArr3, jArr7);
        bp1.s(jArr7, jArr4, jArr);
        bp1.A(jArr4, jArr4, jArr);
        bp1.A(jArr, jArr3, jArr7);
        bp1.A(jArr6, jArr6, jArr4);
    }

    public static void J(oe1 oe1Var, int i4, byte b10) {
        oe1[][] oe1VarArr = re1.f12407d;
        int i10 = (b10 & 255) >> 7;
        int i11 = (-i10) & b10;
        int i12 = b10 - (i11 + i11);
        int i13 = (i12 ^ (-2)) & 255;
        int i14 = i13 & (i13 << 4);
        int i15 = i14 & (i14 << 2);
        oe1Var.b(oe1VarArr[i4][0], (i15 & (i15 + i15)) >> 7);
        int i16 = (i12 ^ (-3)) & 255;
        int i17 = i16 & (i16 << 4);
        int i18 = i17 & (i17 << 2);
        oe1Var.b(oe1VarArr[i4][1], (i18 & (i18 + i18)) >> 7);
        int i19 = (i12 ^ (-4)) & 255;
        int i20 = i19 & (i19 << 4);
        int i21 = i20 & (i20 << 2);
        oe1Var.b(oe1VarArr[i4][2], (i21 & (i21 + i21)) >> 7);
        int i22 = (i12 ^ (-5)) & 255;
        int i23 = i22 & (i22 << 4);
        int i24 = i23 & (i23 << 2);
        oe1Var.b(oe1VarArr[i4][3], (i24 & (i24 + i24)) >> 7);
        int i25 = (i12 ^ (-6)) & 255;
        int i26 = i25 & (i25 << 4);
        int i27 = i26 & (i26 << 2);
        oe1Var.b(oe1VarArr[i4][4], (i27 & (i27 + i27)) >> 7);
        int i28 = (i12 ^ (-7)) & 255;
        int i29 = i28 & (i28 << 4);
        int i30 = i29 & (i29 << 2);
        oe1Var.b(oe1VarArr[i4][5], (i30 & (i30 + i30)) >> 7);
        int i31 = (i12 ^ (-8)) & 255;
        int i32 = i31 & (i31 << 4);
        int i33 = i32 & (i32 << 2);
        oe1Var.b(oe1VarArr[i4][6], (i33 & (i33 + i33)) >> 7);
        int i34 = (i12 ^ (-9)) & 255;
        int i35 = i34 & (i34 << 4);
        int i36 = i35 & (i35 << 2);
        oe1Var.b(oe1VarArr[i4][7], (i36 & (i36 + i36)) >> 7);
        long[] jArr = oe1Var.f11300b;
        long[] jArr2 = oe1Var.f11299a;
        long[] jArr3 = oe1Var.f11301c;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, 10);
        for (int i37 = 0; i37 < jArrCopyOf3.length; i37++) {
            jArrCopyOf3[i37] = -jArrCopyOf3[i37];
        }
        s80.q(jArr2, jArrCopyOf, i10);
        s80.q(jArr, jArrCopyOf2, i10);
        s80.q(jArr3, jArrCopyOf3, i10);
    }

    public static byte[] K(byte[] bArr) {
        int i4;
        byte[] bArr2 = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            bArr2[i10] = (byte) (1 & ((bArr[i10 >> 3] & 255) >> (i10 & 7)));
        }
        for (int i11 = 0; i11 < 256; i11++) {
            if (bArr2[i11] != 0) {
                for (int i12 = 1; i12 <= 6 && (i4 = i11 + i12) < 256; i12++) {
                    byte b10 = bArr2[i4];
                    if (b10 != 0) {
                        byte b11 = bArr2[i11];
                        int i13 = b10 << i12;
                        int i14 = b11 + i13;
                        if (i14 > 15) {
                            int i15 = b11 - i13;
                            if (i15 < -15) {
                                break;
                            }
                            bArr2[i11] = (byte) i15;
                            while (i4 < 256) {
                                if (bArr2[i4] == 0) {
                                    bArr2[i4] = 1;
                                    break;
                                }
                                bArr2[i4] = 0;
                                i4++;
                            }
                        } else {
                            bArr2[i11] = (byte) i14;
                            bArr2[i4] = 0;
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static long L(int i4, byte[] bArr) {
        return (((long) (bArr[i4 + 2] & 255)) << 16) | (bArr[i4] & 255) | (((long) (bArr[i4 + 1] & 255)) << 8);
    }

    public static long M(int i4, byte[] bArr) {
        return (((long) (bArr[i4 + 3] & 255)) << 24) | L(i4, bArr);
    }

    public static gx0 a(Context context, lh lhVar, String str, String str2, kw0 kw0Var) {
        gx0 gx0Var;
        ow0 ow0Var = new ow0(context, lhVar, str, str2, kw0Var);
        try {
            gx0Var = (gx0) ((LinkedBlockingQueue) ow0Var.f11420f).poll(50000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            ow0Var.i(2009, ow0Var.f11415a, e10);
            gx0Var = null;
        }
        ow0Var.i(3004, ow0Var.f11415a, null);
        if (gx0Var != null) {
            if (gx0Var.f8440c == 7) {
                kw0.f9936e = 3;
            } else {
                kw0.f9936e = 2;
            }
        }
        return gx0Var == null ? new gx0() : gx0Var;
    }

    public static fe1 b(rb1 rb1Var, bg1 bg1Var) throws GeneralSecurityException {
        pn1 pn1VarH;
        List arrayList;
        if (!fg1.b(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            qb1 qb1VarQ = rb1Var.q(i4);
            if (qb1VarQ.f11980b.equals(ob1.f11271c)) {
                tt ttVar = qb1VarQ.f11979a;
                if (ttVar instanceof fc1) {
                    pn1VarH = ((fc1) ttVar).H();
                } else {
                    if (!(ttVar instanceof ff1)) {
                        String name = ttVar.getClass().getName();
                        String strValueOf = String.valueOf(ttVar.h());
                        throw new GeneralSecurityException(s.f0.q(new StringBuilder(name.length() + 59 + strValueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", strValueOf));
                    }
                    pn1VarH = ((ff1) ttVar).H();
                }
                ee1 ee1Var = new ee1((lb1) bg1Var.f(qb1VarQ), qb1VarQ.f11981c);
                byte[] bArr = pn1VarH.f11716a;
                if (bArr.length != 0 && bArr.length != 5) {
                    throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                }
                if (map.containsKey(pn1VarH)) {
                    arrayList = (List) map.get(pn1VarH);
                } else {
                    arrayList = new ArrayList();
                    map.put(pn1VarH, arrayList);
                }
                arrayList.add(ee1Var);
            }
        }
        if (rb1Var.f12372c.get(hf1.class) != null) {
            throw new ClassCastException();
        }
        rb1Var.n();
        return new fe1(new vf1(map));
    }

    public static Object c(int i4) {
        if (i4 < 2 || i4 > 1073741824 || Integer.highestOneBit(i4) != i4) {
            throw new IllegalArgumentException(s.f0.m(i4, "must be power of 2 between 2^1 and 2^30: ", new StringBuilder(String.valueOf(i4).length() + 41)));
        }
        if (i4 <= 256) {
            return new byte[i4];
        }
        return i4 <= 65536 ? new short[i4] : new int[i4];
    }

    public static ArrayList e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
            try {
                byte b10 = byteBufferAsReadOnlyBuffer.get();
                int i4 = b10 >> 3;
                if (((b10 >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                int iW = ((b10 >> 1) & 1) != 0 ? w(byteBufferAsReadOnlyBuffer) : byteBufferAsReadOnlyBuffer.remaining();
                if (byteBufferAsReadOnlyBuffer.position() + iW > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position());
                ByteBuffer byteBufferDuplicate2 = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate2.limit(byteBufferAsReadOnlyBuffer.position() + iW);
                arrayList.add(new t61(i4 & 15, byteBufferDuplicate2));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iW);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static void f(long j, String str) {
        if (j >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 17);
        sb2.append(str);
        sb2.append(" (");
        sb2.append(j);
        sb2.append(") must be >= 0");
        throw new IllegalArgumentException(sb2.toString());
    }

    public static void g(Context context, String str, tk0 tk0Var) {
        ev0 ev0VarE;
        if (context == null || str == null) {
            return;
        }
        try {
            if (str.trim().isEmpty()) {
                return;
            }
            dv0.a(context).getClass();
            fv0 fv0Var = (fv0) dv0.f7408c.get(str);
            if ((fv0Var != null ? fv0Var.b() : false) && (ev0VarE = r41.e(context, str)) != null) {
                ev0VarE.a(tk0Var);
            }
        } catch (Exception e10) {
            bp1.r("Error during attestation with mechanism: ".concat(str), e10);
        }
    }

    public static void h(Context context, boolean z2) {
        synchronized (H) {
            try {
                if (G == null) {
                    G = new com.google.android.gms.internal.p000firebaseauthapi.f(context);
                }
                Task task = F;
                if (task == null || ((task.isComplete() && !F.isSuccessful()) || (z2 && F.isComplete()))) {
                    try {
                        com.google.android.gms.internal.p000firebaseauthapi.f fVar = G;
                        w8.z.i(fVar, "the appSetIdClient shouldn't be null");
                        F = fVar.a();
                    } catch (ArrayIndexOutOfBoundsException e10) {
                        String message = e10.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 31);
                        sb2.append("Failed to get app set ID info: ");
                        sb2.append(message);
                        z7.z.k(sb2.toString());
                        F = Tasks.forException(e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void i(AtomicReference atomicReference, lp0 lp0Var) {
        Object obj = atomicReference.get();
        if (obj == null) {
            return;
        }
        try {
            lp0Var.zza(obj);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e10);
        } catch (NullPointerException e11) {
            int i10 = z7.z.f37050b;
            a8.m.g("NullPointerException occurs when invoking a method from a delegating listener.", e11);
        }
    }

    public static boolean j(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
            return false;
        }
        for (int i4 : hdrCapabilities.getSupportedHdrTypes()) {
            if (i4 == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(q2 q2Var, boolean z2) {
        int i4;
        bn0 bn0Var = new bn0(16);
        boolean z8 = true;
        while (true) {
            bn0Var.y(8);
            if (!q2Var.l(bn0Var.f6617a, 0, 8, true)) {
                break;
            }
            long jP = bn0Var.P();
            int iB = bn0Var.b();
            if (jP != 1) {
                i4 = 8;
            } else {
                if (!q2Var.l(bn0Var.f6617a, 8, 8, true)) {
                    break;
                }
                bn0Var.C(16);
                jP = bn0Var.j();
                i4 = 16;
            }
            long j = i4;
            if (jP < j) {
                break;
            }
            int i10 = (int) (jP - j);
            if (z8) {
                if (iB != 1718909296 || i10 < 8) {
                    break;
                }
                bn0Var.y(4);
                q2Var.i(bn0Var.f6617a, 0, 4);
                if (bn0Var.b() != 1751476579) {
                    break;
                }
                if (!z2) {
                    return true;
                }
                q2Var.c(i10 - 4);
                z8 = false;
            } else {
                if (iB == 1836086884) {
                    return true;
                }
                if (i10 != 0) {
                    q2Var.c(i10);
                }
                z8 = false;
            }
        }
        return false;
    }

    public static byte[] l(byte[] bArr) {
        int i4;
        byte[] bArr2 = new byte[64];
        int i10 = 0;
        while (true) {
            if (i10 >= 32) {
                break;
            }
            int i11 = i10 + i10;
            bArr2[i11] = (byte) (bArr[i10] & 15);
            bArr2[i11 + 1] = (byte) ((bArr[i10] & 255) >> 4);
            i10++;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < 63) {
            byte b10 = (byte) (bArr2[i12] + i13);
            bArr2[i12] = b10;
            int i14 = (b10 + 8) >> 4;
            bArr2[i12] = (byte) (b10 - (i14 << 4));
            i12++;
            i13 = i14;
        }
        bArr2[63] = (byte) (bArr2[63] + i13);
        bc0 bc0Var = new bc0();
        u50 u50Var = new u50(17);
        for (i4 = 1; i4 < 64; i4 += 2) {
            oe1 oe1Var = new oe1();
            J(oe1Var, i4 / 2, bArr2[i4]);
            u50.w(u50Var, bc0Var);
            G(bc0Var, u50Var, oe1Var);
        }
        ju0 ju0Var = new ju0(8);
        ju0.e(bc0Var, ju0Var);
        I(bc0Var, ju0Var);
        ju0.e(bc0Var, ju0Var);
        I(bc0Var, ju0Var);
        ju0.e(bc0Var, ju0Var);
        I(bc0Var, ju0Var);
        ju0.e(bc0Var, ju0Var);
        I(bc0Var, ju0Var);
        for (int i15 = 0; i15 < 64; i15 += 2) {
            oe1 oe1Var2 = new oe1();
            J(oe1Var2, i15 / 2, bArr2[i15]);
            u50.w(u50Var, bc0Var);
            G(bc0Var, u50Var, oe1Var2);
        }
        ju0 ju0Var2 = new ju0(bc0Var);
        long[] jArr = new long[10];
        bp1.U(jArr, (long[]) ju0Var2.f9494b);
        long[] jArr2 = new long[10];
        bp1.U(jArr2, (long[]) ju0Var2.f9495c);
        long[] jArr3 = new long[10];
        bp1.U(jArr3, (long[]) ju0Var2.f9496d);
        long[] jArr4 = new long[10];
        bp1.U(jArr4, jArr3);
        long[] jArr5 = new long[10];
        bp1.A(jArr5, jArr2, jArr);
        bp1.P(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        bp1.P(jArr6, jArr, jArr2);
        bp1.P(jArr6, jArr6, re1.f12404a);
        bp1.s(jArr6, jArr6, jArr4);
        bp1.I(jArr6, jArr6);
        if (MessageDigest.isEqual(bp1.a0(jArr5), bp1.a0(jArr6))) {
            return ju0Var2.h();
        }
        throw new IllegalStateException("arithmetic error in scalar multiplication");
    }

    public static byte[] m(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        int i4 = 0;
        while (i4 < 16) {
            int i10 = i4 + 1;
            byte b10 = bArr[i4];
            byte b11 = (byte) ((b10 + b10) & 254);
            bArr2[i4] = b11;
            if (i4 < 15) {
                bArr2[i4] = (byte) (((bArr[i10] >> 7) & 1) | b11);
            }
            i4 = i10;
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static int n(int i4) {
        if (i4 == 0) {
            return 2;
        }
        if (i4 == 1) {
            return 3;
        }
        if (i4 == 2) {
            return 4;
        }
        if (i4 == 3) {
            return 5;
        }
        if (i4 != 4) {
            return i4 != 5 ? 8 : 7;
        }
        return 6;
    }

    public static int o(int i4, Object obj) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i4] & 255;
        }
        return obj instanceof short[] ? (char) ((short[]) obj)[i4] : ((int[]) obj)[i4];
    }

    public static void p(boolean z2) {
        if (!z2) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static byte[] q(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) dn1.f7343e.f7346a.zza("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        int i4 = bArrDigest[31] & 127;
        bArrDigest[31] = (byte) i4;
        bArrDigest[31] = (byte) (i4 | 64);
        return bArrDigest;
    }

    public static final ResolveInfo r(Intent intent, ArrayList arrayList, Context context) {
        ResolveInfo resolveInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i4 = 0; i4 < listQueryIntentActivities.size(); i4++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i4).activityInfo.name)) {
                        resolveInfo = resolveInfoResolveActivity;
                        break;
                    }
                }
            }
            arrayList.addAll(listQueryIntentActivities);
            return resolveInfo;
        } catch (Throwable th2) {
            u7.k.C.f33314h.d("OpenSystemBrowserHandler.getDefaultBrowserResolverForIntent", th2);
            return resolveInfo;
        }
    }

    public static r71 s(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i4 = 0;
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (s80.A(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strD = s80.D(xmlPullParser, strConcat2);
                String strD2 = s80.D(xmlPullParser, strConcat3);
                String strD3 = s80.D(xmlPullParser, strConcat4);
                String strD4 = s80.D(xmlPullParser, strConcat5);
                if (strD == null || strD2 == null) {
                    return r71.f12346e;
                }
                l4 l4Var = new l4(strD, strD3 != null ? Long.parseLong(strD3) : 0L, strD4 != null ? Long.parseLong(strD4) : 0L);
                int length = objArrCopyOf.length;
                int i10 = i4 + 1;
                int iD = p61.d(length, i10);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i4] = l4Var;
                i4 = i10;
            }
        } while (!s80.r(xmlPullParser, str.concat(":Directory")));
        return v61.p(objArrCopyOf, i4);
    }

    public static void t(int i4, Object obj, int i10) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i4] = (byte) i10;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i4] = (short) i10;
        } else {
            ((int[]) obj)[i4] = i10;
        }
    }

    public static void u(gl0 gl0Var) {
        int iH;
        int iH2 = gl0Var.h(2);
        if (iH2 == 0) {
            gl0Var.f(6);
            return;
        }
        int iD = D(gl0Var, 5, 8, 16) + 1;
        if (iH2 == 1) {
            gl0Var.f(iD * 7);
            return;
        }
        if (iH2 == 2) {
            boolean zG = gl0Var.g();
            int i4 = true != zG ? 5 : 1;
            int i10 = true == zG ? 7 : 5;
            int i11 = true == zG ? 8 : 6;
            int i12 = 0;
            while (i12 < iD) {
                if (gl0Var.g()) {
                    gl0Var.f(7);
                    iH = 0;
                } else {
                    if (gl0Var.h(2) == 3 && gl0Var.h(i10) * i4 != 0) {
                        gl0Var.e();
                    }
                    iH = gl0Var.h(i11) * i4;
                    if (iH != 0 && iH != 180) {
                        gl0Var.e();
                    }
                    gl0Var.e();
                }
                if (iH != 0 && iH != 180 && gl0Var.g()) {
                    i12++;
                }
                i12++;
            }
        }
    }

    public static int v(Object obj, Object obj2, int i4, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iP = tt.p(obj);
        int i10 = iP & i4;
        int iO = o(i10, obj3);
        if (iO != 0) {
            int i11 = ~i4;
            int i12 = iP & i11;
            int i13 = -1;
            while (true) {
                int i14 = iO - 1;
                int i15 = iArr[i14];
                int i16 = i15 & i4;
                if ((i15 & i11) != i12 || !Objects.equals(obj, objArr[i14]) || (objArr2 != null && !Objects.equals(obj2, objArr2[i14]))) {
                    if (i16 == 0) {
                        break;
                    }
                    i13 = i14;
                    iO = i16;
                } else {
                    if (i13 == -1) {
                        t(i10, obj3, i16);
                        return i14;
                    }
                    iArr[i13] = (iArr[i13] & i11) | (i16 & i4);
                    return i14;
                }
            }
        }
        return -1;
    }

    public static int w(ByteBuffer byteBuffer) {
        int i4 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            byte b10 = byteBuffer.get();
            i4 |= (b10 & 127) << (i10 * 7);
            if ((b10 & 128) == 0) {
                return i4;
            }
        }
        return i4;
    }

    public static final Intent x(Intent intent, ResolveInfo resolveInfo) {
        Intent intent2 = new Intent(intent);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public static Pair y(RandomAccessFile randomAccessFile, int i4) throws IOException {
        int i10;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i4, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - ((long) byteBufferAllocate.capacity());
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        E(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity >= 22) {
            int i11 = iCapacity - 22;
            int iMin = Math.min(i11, 65535);
            int i12 = 0;
            while (true) {
                if (i12 >= iMin) {
                    i10 = -1;
                    break;
                }
                i10 = i11 - i12;
                if (byteBufferAllocate.getInt(i10) == 101010256 && ((char) byteBufferAllocate.getShort(i10 + 20)) == i12) {
                    break;
                }
                i12++;
            }
        } else {
            i10 = -1;
            break;
        }
        if (i10 == -1) {
            return null;
        }
        byteBufferAllocate.position(i10);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + ((long) i10)));
    }

    public static Executor z(Executor executor, fa1 fa1Var) {
        executor.getClass();
        return executor == da1.f7227a ? executor : new ta1(executor, fa1Var, 0);
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zx1 {
    public long A;
    public int B;
    public int C;
    public long D;
    public boolean E;
    public boolean F;
    public long G;
    public long H;
    public float I;
    public ByteBuffer J;
    public int K;
    public ByteBuffer L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public me0 S;
    public AudioDeviceInfo T;
    public int U;
    public long V;
    public long W;
    public long X;
    public Handler Y;
    public final ju0 Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tx1 f15829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ey1 f15830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s40 f15831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s40 f15832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r71 f15833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f15834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ux1 f15835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ta f15836i;
    public final ta j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public qw1 f15837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public fl0 f15838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public wx1 f15839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public wx1 f15840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public tz f15841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final rx1 f15842p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public xx1 f15843q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public px1 f15844r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a60 f15845s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public yx1 f15846t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public yx1 f15847u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public tb f15848v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f15849w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f15850x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f15851y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f15852z;

    public zx1(vx1 vx1Var) {
        int deviceId;
        Context context = (Context) vx1Var.f14001b;
        this.f15828a = context == null ? null : context.getApplicationContext();
        this.f15845s = a60.f6143b;
        this.Z = (ju0) vx1Var.f14005f;
        this.f15842p = (rx1) vx1Var.f14004e;
        tx1 tx1Var = new tx1();
        this.f15829b = tx1Var;
        ey1 ey1Var = new ey1();
        ey1Var.f7787m = zr0.f15761b;
        this.f15830c = ey1Var;
        this.f15831d = new s40(0);
        this.f15832e = new s40(1);
        this.f15833f = v61.k(ey1Var, tx1Var);
        this.I = 1.0f;
        this.Q = 0;
        this.S = new me0();
        tb tbVar = tb.f13197d;
        this.f15847u = new yx1(tbVar, 0L, 0L);
        this.f15848v = tbVar;
        this.f15849w = false;
        this.f15834g = new ArrayDeque();
        this.f15836i = new ta(this);
        this.j = new ta(this);
        int i4 = -1;
        if (Build.VERSION.SDK_INT >= 34 && context != null && (deviceId = context.getDeviceId()) != 0 && deviceId != -1) {
            i4 = deviceId;
        }
        this.U = i4;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    public static int c(int i4, ByteBuffer byteBuffer) {
        int i10;
        int i11;
        int i12;
        byte b10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (i4 == 20) {
            if ((byteBuffer.get(5) & 2) == 0) {
                i10 = 0;
            } else {
                byte b11 = byteBuffer.get(26);
                int i18 = 28;
                int i19 = 28;
                for (int i20 = 0; i20 < b11; i20++) {
                    i19 += byteBuffer.get(i20 + 27);
                }
                byte b12 = byteBuffer.get(i19 + 26);
                for (int i21 = 0; i21 < b12; i21++) {
                    i18 += byteBuffer.get(i19 + 27 + i21);
                }
                i10 = i19 + i18;
            }
            int i22 = byteBuffer.get(i10 + 26) + 27 + i10;
            return (int) ((tt.G(byteBuffer.get(i22), byteBuffer.limit() - i22 > 1 ? byteBuffer.get(i22 + 1) : (byte) 0) * 48000) / 1000000);
        }
        if (i4 != 30) {
            switch (i4) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iPosition = byteBuffer.position();
                    String str = zr0.f15760a;
                    int iReverseBytes = byteBuffer.getInt(iPosition);
                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                        iReverseBytes = Integer.reverseBytes(iReverseBytes);
                    }
                    if ((iReverseBytes & (-2097152)) != -2097152 || (i15 = (iReverseBytes >>> 19) & 3) == 1 || (i16 = (iReverseBytes >>> 17) & 3) == 0) {
                        i14 = -1;
                    } else {
                        int i23 = iReverseBytes >>> 12;
                        int i24 = (iReverseBytes >>> 10) & 3;
                        int i25 = i23 & 15;
                        if (i25 == 0 || i25 == 15 || i24 == 3) {
                            i14 = -1;
                        } else {
                            i14 = 1152;
                            if (i16 != 1) {
                                if (i16 != 2) {
                                    i14 = 384;
                                }
                            } else if (i15 != 3) {
                                i14 = 576;
                            }
                        }
                    }
                    if (i14 != -1) {
                        return i14;
                    }
                    throw new IllegalArgumentException();
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return 2048;
                default:
                    switch (i4) {
                        case 14:
                            int iPosition2 = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i26 = iPosition2;
                            while (true) {
                                if (i26 <= iLimit) {
                                    String str2 = zr0.f15760a;
                                    int iReverseBytes2 = byteBuffer.getInt(i26 + 4);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        iReverseBytes2 = Integer.reverseBytes(iReverseBytes2);
                                    }
                                    if ((iReverseBytes2 & (-2)) == -126718022) {
                                        i17 = i26 - iPosition2;
                                    } else {
                                        i26++;
                                    }
                                } else {
                                    i17 = -1;
                                }
                            }
                            if (i17 != -1) {
                                return (40 << ((byteBuffer.get((byteBuffer.position() + i17) + ((byteBuffer.get((byteBuffer.position() + i17) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                            }
                            return 0;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition3 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition3);
                            return s80.t(new gl0(bArr, 16)).f14687c;
                        case 18:
                            break;
                        default:
                            throw new IllegalStateException(s.f0.m(i4, "Unexpected audio encoding: ", new StringBuilder(String.valueOf(i4).length() + 27)));
                    }
                    break;
            }
            if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                return iz.f9206b[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
            }
            return 1536;
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return CodedOutputStream.DEFAULT_BUFFER_SIZE;
        }
        int iPosition4 = byteBuffer.position();
        byte b13 = byteBuffer.get(iPosition4);
        if (b13 != -2) {
            if (b13 != -1) {
                if (b13 != 31) {
                    i12 = (byteBuffer.get(iPosition4 + 4) & 1) << 6;
                    i13 = byteBuffer.get(iPosition4 + 5) & 252;
                } else {
                    i12 = (byteBuffer.get(iPosition4 + 5) & 7) << 4;
                    b10 = byteBuffer.get(iPosition4 + 6);
                }
                i11 = (i13 >> 2) | i12;
            } else {
                i12 = (byteBuffer.get(iPosition4 + 4) & 7) << 4;
                b10 = byteBuffer.get(iPosition4 + 7);
            }
            i13 = b10 & 60;
            i11 = (i13 >> 2) | i12;
        } else {
            i11 = ((byteBuffer.get(iPosition4 + 5) & 1) << 6) | ((byteBuffer.get(iPosition4 + 4) & 252) >> 2);
        }
        return (i11 + 1) * 32;
    }

    public final void a() {
        if (l()) {
            this.f15850x = 0L;
            this.f15851y = 0L;
            this.f15852z = 0L;
            this.A = 0L;
            this.B = 0;
            this.C = 0;
            this.D = 0L;
            this.f15847u = new yx1(this.f15848v, 0L, 0L);
            this.G = 0L;
            this.f15846t = null;
            this.f15834g.clear();
            this.J = null;
            this.K = 0;
            this.L = null;
            this.N = false;
            this.M = false;
            this.O = false;
            this.f15830c.f7789o = 0L;
            d(-9223372036854775807L);
            this.f15835h = null;
            wx1 wx1Var = this.f15839m;
            if (wx1Var != null) {
                this.f15840n = wx1Var;
                this.f15839m = null;
            }
            px1 px1Var = this.f15844r;
            if (px1Var.f11772e.f12969d.getPlayState() == 3) {
                px1Var.f11768a.pause();
            }
            if (Build.VERSION.SDK_INT >= 29 && px1Var.b()) {
                ju0 ju0Var = px1Var.f11775h;
                ju0Var.getClass();
                ((px1) ju0Var.f9496d).f11768a.unregisterStreamEventCallback((ox1) ju0Var.f9495c);
                ((Handler) ju0Var.f9494b).removeCallbacksAndMessages(null);
            }
            qc1 qc1Var = px1Var.f11771d;
            if (qc1Var != null) {
                mx1 mx1Var = (mx1) qc1Var.f11992e;
                mx1Var.getClass();
                ((AudioTrack) qc1Var.f11989b).removeOnRoutingChangedListener(mx1Var);
                qc1Var.f11992e = null;
                px1Var.f11771d = null;
            }
            AudioTrack audioTrack = px1Var.f11768a;
            zg0 zg0Var = px1Var.f11776i;
            Handler handlerP = zr0.p();
            synchronized (px1.f11765o) {
                try {
                    if (px1.f11766p == null) {
                        px1.f11766p = Executors.newSingleThreadScheduledExecutor(new gr0());
                    }
                    px1.f11767q++;
                    px1.f11766p.schedule(new s1(17, audioTrack, handlerP, zg0Var), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f15844r = null;
        }
        ta taVar = this.j;
        taVar.f13184c = null;
        taVar.f13182a = -9223372036854775807L;
        taVar.f13183b = -9223372036854775807L;
        ta taVar2 = this.f15836i;
        taVar2.f13184c = null;
        taVar2.f13182a = -9223372036854775807L;
        taVar2.f13183b = -9223372036854775807L;
        this.W = 0L;
        this.X = 0L;
        Handler handler = this.Y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void b() {
        a();
        r71 r71Var = this.f15833f;
        int i4 = r71Var.f12348d;
        for (int i10 = 0; i10 < i4; i10++) {
            ((f20) r71Var.get(i10)).zzj();
        }
        this.f15831d.zzj();
        this.f15832e.zzj();
        tz tzVar = this.f15841o;
        if (tzVar != null) {
            int i11 = 0;
            while (true) {
                v61 v61Var = tzVar.f13378a;
                if (i11 >= v61Var.size()) {
                    break;
                }
                f20 f20Var = (f20) v61Var.get(i11);
                f20Var.d(i10.f8870d);
                f20Var.zzj();
                i11++;
            }
            tzVar.f13379b.clear();
            tzVar.f13380c = new ByteBuffer[0];
            j00 j00Var = j00.f9233e;
            tzVar.f13381d = false;
        }
        this.P = false;
    }

    public final void d(long j) {
        long j10;
        wx1 wx1Var = this.f15840n;
        this.f15841o = (tz) wx1Var.f14349f;
        if (j == -9223372036854775807L) {
            j10 = 0;
        } else {
            j10 = j - this.H;
            if (((oh) wx1Var.f14350g) != oh.f11325a && wx1Var.f14351h != null) {
                og ogVar = new og();
                wx1 wx1Var2 = this.f15840n;
                ((oh) wx1Var2.f14350g).o(wx1Var2.f14351h, ogVar);
            }
        }
        tz tzVar = this.f15841o;
        w00 w00Var = new w00(0);
        wx1 wx1Var3 = this.f15840n;
        w00Var.f14025b = (oh) wx1Var3.f14350g;
        w00Var.f14026c = wx1Var3.f14351h;
        w00Var.f14024a = j10;
        i10 i10VarB = w00Var.b();
        ArrayList arrayList = tzVar.f13379b;
        arrayList.clear();
        tzVar.f13381d = false;
        int i4 = 0;
        while (true) {
            v61 v61Var = tzVar.f13378a;
            if (i4 >= v61Var.size()) {
                break;
            }
            f20 f20Var = (f20) v61Var.get(i4);
            f20Var.d(i10VarB);
            if (f20Var.zzc()) {
                w00 w00Var2 = new w00();
                long j11 = i10VarB.f8871a;
                w00Var2.f14024a = j11;
                w00Var2.f14025b = i10VarB.f8872b;
                w00Var2.f14026c = i10VarB.f8873c;
                w00Var2.f14024a = f20Var.a(j11);
                i10VarB = w00Var2.b();
                arrayList.add(f20Var);
            }
            i4++;
        }
        tzVar.f13380c = new ByteBuffer[arrayList.size()];
        for (int i10 = 0; i10 <= tzVar.e(); i10++) {
            tzVar.f13380c[i10] = ((f20) arrayList.get(i10)).zzf();
        }
    }

    public final px1 e(dx1 dx1Var) throws ix1 {
        try {
            return this.f15842p.c(dx1Var);
        } catch (cx1 e10) {
            int i4 = dx1Var.f7450b;
            int i10 = dx1Var.f7451c;
            int i11 = dx1Var.f7449a;
            int i12 = dx1Var.f7452d;
            String strValueOf = String.valueOf((jy1) this.f15840n.f14346c);
            int length = String.valueOf(i4).length();
            int length2 = String.valueOf(i10).length();
            int length3 = String.valueOf(i11).length();
            StringBuilder sb2 = new StringBuilder(length + 34 + length2 + 2 + length3 + 2 + String.valueOf(i12).length() + 2 + strValueOf.length());
            a4.a.t(sb2, "AudioTrack init failed 0 Config(", i4, ", ", i10);
            a4.a.t(sb2, ", ", i11, ", ", i12);
            ix1 ix1Var = new ix1(a4.a.j(sb2, ") ", strValueOf, ""), e10);
            fl0 fl0Var = this.f15838l;
            if (fl0Var == null) {
                throw ix1Var;
            }
            fl0Var.k(ix1Var);
            throw ix1Var;
        }
    }

    public final void f(long j) throws Exception {
        ByteBuffer byteBuffer;
        i(j);
        if (this.L != null) {
            return;
        }
        if (!this.f15841o.b()) {
            ByteBuffer byteBuffer2 = this.J;
            if (byteBuffer2 != null) {
                h(byteBuffer2);
                i(j);
                return;
            }
            return;
        }
        while (!this.f15841o.c()) {
            do {
                tz tzVar = this.f15841o;
                if (tzVar.b()) {
                    ByteBuffer byteBuffer3 = tzVar.f13380c[tzVar.e()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        tzVar.d(f20.f7832a);
                        byteBuffer = tzVar.f13380c[tzVar.e()];
                    }
                } else {
                    byteBuffer = f20.f7832a;
                }
                if (byteBuffer.hasRemaining()) {
                    h(byteBuffer);
                    i(j);
                } else {
                    ByteBuffer byteBuffer4 = this.J;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    tz tzVar2 = this.f15841o;
                    ByteBuffer byteBuffer5 = this.J;
                    if (tzVar2.b() && !tzVar2.f13381d) {
                        tzVar2.d(byteBuffer5);
                    }
                }
            } while (this.L == null);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0045 A[RETURN] */
    public final boolean g() throws Exception {
        ByteBuffer byteBuffer;
        if (!this.f15841o.b()) {
            i(Long.MIN_VALUE);
            if (this.L == null) {
                return true;
            }
            return false;
        }
        tz tzVar = this.f15841o;
        if (tzVar.b() && !tzVar.f13381d) {
            tzVar.f13381d = true;
            ((f20) tzVar.f13379b.get(0)).zze();
        }
        f(Long.MIN_VALUE);
        if (!this.f15841o.c() || ((byteBuffer = this.L) != null && byteBuffer.hasRemaining())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x029b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x029d  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:110:0x02db  */
    /* JADX WARN: Code duplicated, block: B:116:0x0209 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[PHI: r3
      0x00bd: PHI (r3v98 double) = (r3v93 double), (r3v106 double) binds: [B:46:0x00fb, B:34:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3 A[PHI: r3
      0x00c3: PHI (r3v94 double) = (r3v93 double), (r3v106 double) binds: [B:46:0x00fb, B:34:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4 A[PHI: r3 r23
      0x00e4: PHI (r3v68 float) = (r3v63 float), (r3v105 float) binds: [B:57:0x01a2, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r23v7 long) = (r23v4 long), (r23v15 long) binds: [B:57:0x01a2, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[PHI: r3 r23
      0x00ea: PHI (r3v64 float) = (r3v63 float), (r3v105 float) binds: [B:57:0x01a2, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r23v5 long) = (r23v4 long), (r23v15 long) binds: [B:57:0x01a2, B:41:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0211  */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:0x0226 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0228  */
    /* JADX WARN: Code duplicated, block: B:94:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x0239  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    /* JADX WARN: Code duplicated, block: B:97:0x0264  */
    /* JADX WARN: Code duplicated, block: B:98:0x0271  */
    /* JADX WARN: Code duplicated, block: B:99:0x0288  */
    public final void h(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i4;
        int i10;
        int i11;
        int i12;
        float f10;
        double d10;
        float fMax;
        float f11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        double dMax;
        double d11;
        iz.N(this.L == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f15840n.c()) {
                int iW = (int) zr0.w(zr0.u(20L), ((dx1) this.f15840n.f14348e).f7450b, 1000000L, RoundingMode.UP);
                long jM = m();
                long j = iW;
                if (jM < j) {
                    wx1 wx1Var = this.f15840n;
                    int i20 = ((dx1) wx1Var.f14348e).f7449a;
                    int i21 = wx1Var.f14345b;
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i22 = (int) jM;
                    while (byteBuffer.hasRemaining() && i22 < iW) {
                        if (i20 != 2) {
                            if (i20 == 3) {
                                j = j;
                                i11 = (byteBuffer.get() & 255) << 24;
                            } else if (i20 != 4) {
                                if (i20 != 21) {
                                    if (i20 == 22) {
                                        i16 = byteBuffer.get() & 255;
                                        i17 = (byteBuffer.get() & 255) << 8;
                                        i18 = (byteBuffer.get() & 255) << 16;
                                        i19 = (byteBuffer.get() & 255) << 24;
                                    } else if (i20 == 268435456) {
                                        i4 = (byteBuffer.get() & 255) << 24;
                                        i10 = (byteBuffer.get() & 255) << 16;
                                    } else if (i20 == 1342177280) {
                                        i13 = (byteBuffer.get() & 255) << 24;
                                        i14 = (byteBuffer.get() & 255) << 16;
                                        i15 = (byteBuffer.get() & 255) << 8;
                                    } else if (i20 != 1610612736) {
                                        j = j;
                                        if (i20 == 1879048192) {
                                            dMax = Math.max(-1.0d, Math.min(byteBuffer.getDouble(), 1.0d));
                                            if (dMax < 0.0d) {
                                                d11 = (-dMax) * (-2.147483648E9d);
                                            } else {
                                                d11 = dMax * 2.147483647E9d;
                                            }
                                        } else if (i20 == 1895825408) {
                                            fMax = Math.max(-1.0f, Math.min(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), 1.0f));
                                            if (fMax < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                                f11 = (-fMax) * (-2.1474836E9f);
                                            } else {
                                                f11 = fMax * 2.1474836E9f;
                                            }
                                            i11 = (int) f11;
                                        } else {
                                            if (i20 != 1912602624) {
                                                throw new IllegalStateException();
                                            }
                                            dMax = Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), 1.0d));
                                            if (dMax < 0.0d) {
                                                d11 = (-dMax) * (-2.147483648E9d);
                                            } else {
                                                d11 = dMax * 2.147483647E9d;
                                            }
                                        }
                                        i11 = (int) d11;
                                    } else {
                                        i16 = (byteBuffer.get() & 255) << 24;
                                        i17 = (byteBuffer.get() & 255) << 16;
                                        i18 = (byteBuffer.get() & 255) << 8;
                                        i19 = byteBuffer.get() & 255;
                                    }
                                    i11 = i16 | i17 | i18 | i19;
                                } else {
                                    i13 = (byteBuffer.get() & 255) << 8;
                                    i14 = (byteBuffer.get() & 255) << 16;
                                    i15 = (byteBuffer.get() & 255) << 24;
                                }
                                i11 = i13 | i14 | i15;
                            } else {
                                j = j;
                                fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                if (fMax < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    f11 = (-fMax) * (-2.1474836E9f);
                                } else {
                                    f11 = fMax * 2.1474836E9f;
                                }
                                i11 = (int) f11;
                            }
                            i12 = (int) ((((long) i11) * ((long) i22)) / j);
                            if (i20 != 2) {
                                byteBufferOrder.put((byte) (i12 >> 16));
                                byteBufferOrder.put((byte) (i12 >> 24));
                            } else if (i20 != 3) {
                                byteBufferOrder.put((byte) (i12 >> 24));
                            } else if (i20 != 4) {
                                if (i20 != 21) {
                                    byteBufferOrder.put((byte) (i12 >> 8));
                                    byteBufferOrder.put((byte) (i12 >> 16));
                                    byteBufferOrder.put((byte) (i12 >> 24));
                                } else if (i20 != 22) {
                                    byteBufferOrder.put((byte) i12);
                                    byteBufferOrder.put((byte) (i12 >> 8));
                                    byteBufferOrder.put((byte) (i12 >> 16));
                                    byteBufferOrder.put((byte) (i12 >> 24));
                                } else if (i20 != 268435456) {
                                    byteBufferOrder.put((byte) (i12 >> 24));
                                    byteBufferOrder.put((byte) (i12 >> 16));
                                } else if (i20 != 1342177280) {
                                    byteBufferOrder.put((byte) (i12 >> 24));
                                    byteBufferOrder.put((byte) (i12 >> 16));
                                    byteBufferOrder.put((byte) (i12 >> 8));
                                } else if (i20 != 1610612736) {
                                    byteBufferOrder.put((byte) (i12 >> 24));
                                    byteBufferOrder.put((byte) (i12 >> 16));
                                    byteBufferOrder.put((byte) (i12 >> 8));
                                    byteBufferOrder.put((byte) i12);
                                } else if (i20 != 1879048192) {
                                    if (i20 != 1895825408) {
                                        if (i12 < 0) {
                                            f10 = (-i12) / (-2.1474836E9f);
                                        } else {
                                            f10 = i12 / 2.1474836E9f;
                                        }
                                        byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f10)));
                                    } else {
                                        if (i20 == 1912602624) {
                                            throw new IllegalStateException();
                                        }
                                        if (i12 < 0) {
                                            d10 = (-i12) / (-2.147483648E9d);
                                        } else {
                                            d10 = ((double) i12) / 2.147483647E9d;
                                        }
                                        byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d10)));
                                    }
                                } else if (i12 < 0) {
                                    byteBufferOrder.putDouble((-i12) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i12) / 2.147483647E9d);
                                }
                            } else if (i12 < 0) {
                                byteBufferOrder.putFloat((-i12) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i12 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + i21) {
                                i22++;
                                iPosition = byteBuffer.position();
                            }
                            j = j;
                        } else {
                            i4 = (byteBuffer.get() & 255) << 16;
                            i10 = (byteBuffer.get() & 255) << 24;
                        }
                        i11 = i4 | i10;
                        i12 = (int) ((((long) i11) * ((long) i22)) / j);
                        if (i20 != 2) {
                            byteBufferOrder.put((byte) (i12 >> 16));
                            byteBufferOrder.put((byte) (i12 >> 24));
                        } else if (i20 != 3) {
                            byteBufferOrder.put((byte) (i12 >> 24));
                        } else if (i20 != 4) {
                            if (i20 != 21) {
                                byteBufferOrder.put((byte) (i12 >> 8));
                                byteBufferOrder.put((byte) (i12 >> 16));
                                byteBufferOrder.put((byte) (i12 >> 24));
                            } else if (i20 != 22) {
                                byteBufferOrder.put((byte) i12);
                                byteBufferOrder.put((byte) (i12 >> 8));
                                byteBufferOrder.put((byte) (i12 >> 16));
                                byteBufferOrder.put((byte) (i12 >> 24));
                            } else if (i20 != 268435456) {
                                byteBufferOrder.put((byte) (i12 >> 24));
                                byteBufferOrder.put((byte) (i12 >> 16));
                            } else if (i20 != 1342177280) {
                                byteBufferOrder.put((byte) (i12 >> 24));
                                byteBufferOrder.put((byte) (i12 >> 16));
                                byteBufferOrder.put((byte) (i12 >> 8));
                            } else if (i20 != 1610612736) {
                                byteBufferOrder.put((byte) (i12 >> 24));
                                byteBufferOrder.put((byte) (i12 >> 16));
                                byteBufferOrder.put((byte) (i12 >> 8));
                                byteBufferOrder.put((byte) i12);
                            } else if (i20 != 1879048192) {
                                if (i20 != 1895825408) {
                                    if (i12 < 0) {
                                        f10 = (-i12) / (-2.1474836E9f);
                                    } else {
                                        f10 = i12 / 2.1474836E9f;
                                    }
                                    byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f10)));
                                } else {
                                    if (i20 == 1912602624) {
                                        throw new IllegalStateException();
                                    }
                                    if (i12 < 0) {
                                        d10 = (-i12) / (-2.147483648E9d);
                                    } else {
                                        d10 = ((double) i12) / 2.147483647E9d;
                                    }
                                    byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d10)));
                                }
                            } else if (i12 < 0) {
                                byteBufferOrder.putDouble((-i12) / (-2.147483648E9d));
                            } else {
                                byteBufferOrder.putDouble(((double) i12) / 2.147483647E9d);
                            }
                        } else if (i12 < 0) {
                            byteBufferOrder.putFloat((-i12) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i12 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + i21) {
                            i22++;
                            iPosition = byteBuffer.position();
                        }
                        j = j;
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.L = byteBuffer2;
        }
    }

    public final void i(long j) throws Exception {
        boolean z2;
        ta taVar = this.j;
        if (this.L == null) {
            return;
        }
        boolean z8 = false;
        if (((Exception) taVar.f13184c) != null) {
            synchronized (px1.f11765o) {
                z2 = px1.f11767q > 0;
            }
            if (z2 || SystemClock.elapsedRealtime() < taVar.f13183b) {
                return;
            }
        }
        int iRemaining = this.L.remaining();
        try {
            boolean zA = this.f15844r.a(this.K, this.L);
            this.V = SystemClock.elapsedRealtime();
            taVar.f13184c = null;
            taVar.f13182a = -9223372036854775807L;
            taVar.f13183b = -9223372036854775807L;
            this.f15844r.b();
            int iRemaining2 = iRemaining - this.L.remaining();
            if (this.f15840n.c()) {
                this.f15852z += (long) iRemaining2;
            }
            if (zA) {
                if (!this.f15840n.c()) {
                    iz.N(this.L == this.J);
                    this.A = ((((long) this.B) * ((long) this.K)) - this.D) + this.A;
                    this.D = 0L;
                }
                this.L = null;
                return;
            }
            if (this.f15840n.c() || iRemaining2 <= 0) {
                return;
            }
            iz.N(this.C > 0);
            long jW = zr0.w(this.C - this.L.remaining(), ((long) this.B) * ((long) this.K), this.C, RoundingMode.CEILING);
            this.A += jW - this.D;
            this.D = jW;
        } catch (xw1 e10) {
            boolean z10 = e10.f14656b;
            if (z10) {
                if (m() > 0) {
                    z8 = true;
                } else if (this.f15844r.b()) {
                    this.f15840n.getClass();
                    z8 = true;
                }
            }
            jx1 jx1Var = new jx1(e10.f14655a, (jy1) this.f15840n.f14346c, z8);
            fl0 fl0Var = this.f15838l;
            if (fl0Var != null) {
                fl0Var.k(jx1Var);
            }
            if (z10) {
                throw jx1Var;
            }
            taVar.a(jx1Var);
        }
    }

    public final void j() {
        if (this.f15840n != null) {
            wx1 wx1Var = this.f15839m;
            if (wx1Var != null) {
                this.f15840n = wx1Var;
                this.f15839m = null;
            }
            try {
                this.f15840n = this.f15840n.b(this.f15842p.b(n((jy1) this.f15840n.f14347d)));
            } catch (yw1 e10) {
                throw new IllegalStateException(new hx1(e10, (jy1) this.f15840n.f14346c));
            }
        }
        a();
    }

    public final void k(long j) {
        tb tbVar;
        boolean zC = this.f15840n.c();
        boolean z2 = false;
        ju0 ju0Var = this.Z;
        if (zC) {
            int i4 = ((jy1) this.f15840n.f14346c).K;
            tbVar = this.f15848v;
            d40 d40Var = (d40) ju0Var.f9496d;
            float f10 = tbVar.f13198a;
            d40Var.getClass();
            iz.l(f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (d40Var.f7127c != f10) {
                d40Var.f7127c = f10;
                d40Var.f7133i = true;
            }
            float f11 = tbVar.f13199b;
            iz.l(f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (d40Var.f7128d != f11) {
                d40Var.f7128d = f11;
                d40Var.f7133i = true;
            }
        } else {
            tbVar = tb.f13197d;
        }
        tb tbVar2 = tbVar;
        this.f15848v = tbVar2;
        if (this.f15840n.c()) {
            int i10 = ((jy1) this.f15840n.f14346c).K;
            z2 = this.f15849w;
            ((cy1) ju0Var.f9495c).j = z2;
        }
        this.f15849w = z2;
        this.f15834g.add(new yx1(tbVar2, Math.max(0L, j), zr0.v(((dx1) this.f15840n.f14348e).f7450b, m())));
        d(j);
        fl0 fl0Var = this.f15838l;
        if (fl0Var != null) {
            boolean z8 = this.f15849w;
            bc0 bc0Var = ((by1) fl0Var.f8039b).X0;
            Handler handler = (Handler) bc0Var.f6535b;
            if (handler != null) {
                handler.post(new bu(2, bc0Var, z8));
            }
        }
    }

    public final boolean l() {
        return this.f15844r != null;
    }

    public final long m() {
        if (!this.f15840n.c()) {
            return this.A;
        }
        long j = this.f15852z;
        long j10 = this.f15840n.f14345b;
        String str = zr0.f15760a;
        return ((j + j10) - 1) / j10;
    }

    public final zw1 n(jy1 jy1Var) {
        zw1 zw1Var = new zw1(jy1Var);
        zw1Var.f15811b = this.f15845s;
        zw1Var.f15812c = this.T;
        zw1Var.f15813d = this.Q;
        zw1Var.f15815f = -1;
        zw1Var.f15814e = this.U;
        return new zw1(zw1Var);
    }

    public final void o() {
        if (this.N) {
            return;
        }
        this.N = true;
        if (this.f15844r.b()) {
            this.O = false;
        }
        px1 px1Var = this.f15844r;
        if (px1Var.j) {
            return;
        }
        px1Var.j = true;
        sx1 sx1Var = px1Var.f11772e;
        long jD = px1Var.d();
        sx1Var.f12987w = sx1Var.c();
        sx1Var.f12967b.getClass();
        sx1Var.f12985u = zr0.u(SystemClock.elapsedRealtime());
        sx1Var.f12988x = jD;
        px1Var.f11768a.stop();
    }

    public final int p(jy1 jy1Var) {
        boolean z2;
        int i4 = jy1Var.K;
        if (!zr0.d(i4) || i4 == 2) {
            z2 = false;
        } else {
            nx1 nx1Var = new nx1(jy1Var);
            nx1Var.J = 2;
            jy1Var = new jy1(nx1Var);
            z2 = true;
        }
        int i10 = this.f15842p.a(n(jy1Var)).f6694d;
        if (i10 != 1) {
            if (i10 != 2) {
                return 0;
            }
            if (!z2) {
                return 2;
            }
        }
        return 1;
    }

    public final void q(gx1 gx1Var) {
        tz tzVar;
        int iF;
        int iF2;
        jy1 jy1Var;
        xx1 xx1Var = this.f15843q;
        rx1 rx1Var = this.f15842p;
        if (xx1Var == null && this.f15828a != null) {
            xx1 xx1Var2 = new xx1(this);
            this.f15843q = xx1Var2;
            rx1Var.e();
            if (rx1Var.f12556c == null) {
                rx1Var.f12556c = new zg0(Thread.currentThread());
            }
            rx1Var.f12556c.a(xx1Var2);
        }
        jy1 jy1Var2 = gx1Var.f8441a;
        String str = jy1Var2.f9560o;
        int i4 = jy1Var2.H;
        if ("audio/raw".equals(str)) {
            int i10 = jy1Var2.K;
            iz.l(zr0.d(i10));
            iF = zr0.f(i10) * i4;
            r61 r61Var = new r61(4);
            r61Var.b(this.f15833f);
            r61Var.a(this.f15831d);
            f20[] f20VarArr = (f20[]) this.Z.f9494b;
            r41.o(f20VarArr, 2);
            r61Var.e(2);
            System.arraycopy(f20VarArr, 0, r61Var.f11543a, r61Var.f11544b, 2);
            r61Var.f11544b += 2;
            tzVar = new tz(r61Var.f());
            if (tzVar.equals(this.f15841o)) {
                tzVar = this.f15841o;
            }
            int i11 = jy1Var2.L;
            int i12 = jy1Var2.M;
            ey1 ey1Var = this.f15830c;
            ey1Var.f7784i = i11;
            ey1Var.j = i12;
            this.f15829b.f13364i = gx1Var.f8442b;
            try {
                j00 j00VarA = tzVar.a(new j00(jy1Var2.J, i4, i10));
                nx1 nx1Var = new nx1(jy1Var2);
                int i13 = j00VarA.f9236c;
                nx1Var.J = i13;
                nx1Var.I = j00VarA.f9234a;
                int i14 = j00VarA.f9235b;
                nx1Var.G = i14;
                nx1Var.H = i14 == i4 ? jy1Var2.I : -1;
                jy1Var = new jy1(nx1Var);
                iF2 = zr0.f(i13) * i14;
            } catch (t10 e10) {
                throw new hx1(e10, jy1Var2);
            }
        } else {
            tzVar = new tz(r71.f12346e);
            iF = -1;
            iF2 = -1;
            jy1Var = jy1Var2;
        }
        tz tzVar2 = tzVar;
        zw1 zw1VarN = n(jy1Var);
        jy1 jy1Var3 = zw1VarN.f15810a;
        try {
            dx1 dx1VarB = rx1Var.b(zw1VarN);
            if (dx1VarB.f7449a == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 36);
                sb2.append("Invalid output encoding (isOffload=false)");
                throw new hx1(sb2.toString(), jy1Var3);
            }
            if (dx1VarB.f7451c == 0) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(false).length() + 42);
                sb3.append("Invalid output channel config (isOffload=false)");
                throw new hx1(sb3.toString(), jy1Var3);
            }
            oh ohVar = gx1Var.f8443c;
            vz1 vz1Var = gx1Var.f8444d;
            wx1 wx1Var = new wx1(jy1Var2, jy1Var, iF, iF2, dx1VarB, tzVar2, ohVar, vz1Var != null ? vz1Var.f14018a : null);
            if (l()) {
                this.f15839m = wx1Var;
            } else {
                this.f15840n = wx1Var;
            }
        } catch (yw1 e11) {
            throw new hx1(e11, jy1Var2);
        }
    }

    public final void r() {
        this.P = true;
        if (l()) {
            px1 px1Var = this.f15844r;
            sx1 sx1Var = px1Var.f11772e;
            if (sx1Var.f12985u != -9223372036854775807L) {
                sx1Var.f12967b.getClass();
                sx1Var.f12985u = zr0.u(SystemClock.elapsedRealtime());
            }
            sx1Var.j = zr0.v(sx1Var.f12970e, sx1Var.c());
            sx1Var.f12973h.a(0);
            if (!px1Var.j || px1Var.b()) {
                px1Var.f11768a.play();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019e A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01b7 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01ce A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01d9 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01f9 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x021b A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0232 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0251  */
    /* JADX WARN: Code duplicated, block: B:129:0x0262  */
    /* JADX WARN: Code duplicated, block: B:131:0x0273  */
    /* JADX WARN: Code duplicated, block: B:134:0x027a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0282  */
    /* JADX WARN: Code duplicated, block: B:137:0x0284  */
    /* JADX WARN: Code duplicated, block: B:141:0x028f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0297  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:155:0x02be  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x0301  */
    /* JADX WARN: Code duplicated, block: B:169:0x0336  */
    /* JADX WARN: Code duplicated, block: B:172:0x033e  */
    /* JADX WARN: Code duplicated, block: B:174:0x034e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0360  */
    /* JADX WARN: Code duplicated, block: B:180:0x036b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0384  */
    /* JADX WARN: Code duplicated, block: B:185:0x0391  */
    /* JADX WARN: Code duplicated, block: B:187:0x0397  */
    /* JADX WARN: Code duplicated, block: B:189:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:193:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:196:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 A[Catch: ix1 -> 0x00c2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0154 A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x015d A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:82:0x0169 A[Catch: ix1 -> 0x00c2, TRY_LEAVE, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x016e A[Catch: all -> 0x0183, TRY_LEAVE, TryCatch #0 {, blocks: (B:83:0x016a, B:85:0x016e, B:91:0x0182), top: B:196:0x016a, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017c A[Catch: ix1 -> 0x00c2, TRY_LEAVE, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0182 A[Catch: all -> 0x0183, TRY_ENTER, TryCatch #0 {, blocks: (B:83:0x016a, B:85:0x016e, B:91:0x0182), top: B:196:0x016a, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x018c A[Catch: ix1 -> 0x00c2, TryCatch #2 {ix1 -> 0x00c2, blocks: (B:28:0x0071, B:74:0x0136, B:76:0x0154, B:77:0x0159, B:79:0x015d, B:82:0x0169, B:86:0x0172, B:87:0x0173, B:89:0x017c, B:94:0x0185, B:95:0x0186, B:97:0x018c, B:98:0x0195, B:100:0x019e, B:101:0x01a5, B:103:0x01b7, B:105:0x01ce, B:107:0x01d9, B:109:0x01f9, B:110:0x0211, B:112:0x021b, B:114:0x0223, B:115:0x0226, B:117:0x0232, B:51:0x00a5, B:53:0x00b6, B:62:0x00e4, B:67:0x0108, B:69:0x0112, B:71:0x0117, B:119:0x023e, B:120:0x0244, B:121:0x0249, B:56:0x00c5, B:58:0x00cf, B:59:0x00d2, B:31:0x0078, B:32:0x007a, B:40:0x0086, B:124:0x024c, B:83:0x016a, B:85:0x016e, B:91:0x0182, B:47:0x0097, B:33:0x007b, B:37:0x0082, B:72:0x0129), top: B:199:0x0071, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02a9, code lost:
    
        if (r0 != 0) goto L149;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s(java.nio.ByteBuffer r22, long r23, int r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zx1.s(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean t() {
        if (!l()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.f15844r.b() && this.O) {
            return false;
        }
        long jM = m();
        long jC = this.f15844r.c();
        px1 px1Var = this.f15844r;
        px1Var.getClass();
        return jM > zr0.w(jC, (long) px1Var.f11768a.getSampleRate(), 1000000L, RoundingMode.UP);
    }
}

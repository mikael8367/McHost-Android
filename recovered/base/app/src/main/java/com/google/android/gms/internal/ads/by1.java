package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaFormat;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.github.ladysnake.pal.AbilitySource;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class by1 extends yy1 implements iv1 {
    public final Context W0;
    public final bc0 X0;
    public final zx1 Y0;
    public final u50 Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f6696a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f6697b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public jy1 f6698c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public jy1 f6699d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public long f6700e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f6701f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f6702g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f6703h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f6704i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public int f6705j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f6706k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public long f6707l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public long f6708m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public boolean f6709n1;

    /* JADX WARN: Illegal instructions before constructor call */
    public by1(Context context, cv cvVar, Handler handler, pu1 pu1Var, zx1 zx1Var) {
        qx1 qx1Var = qx1.f12190e;
        u50 u50Var = Build.VERSION.SDK_INT >= 35 ? new u50(27) : null;
        super(context.getApplicationContext(), 1, cvVar, qx1Var);
        this.W0 = context.getApplicationContext();
        this.Y0 = zx1Var;
        this.Z0 = u50Var;
        this.f6705j1 = AbilitySource.CONSUMABLE;
        this.X0 = new bc0(22, handler, pu1Var);
        this.f6707l1 = -9223372036854775807L;
        this.f6708m1 = -9223372036854775807L;
        this.f6709n1 = false;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean F() {
        boolean zZzc;
        if (this.Y0.t()) {
            this.f6708m1 = -9223372036854775807L;
            this.f6709n1 = true;
            return true;
        }
        if (!this.f6709n1 || !this.f6706k1) {
            return false;
        }
        if (p0()) {
            zZzc = this.J;
        } else {
            s02 s02Var = this.E;
            s02Var.getClass();
            zZzc = s02Var.zzc();
        }
        if (!zZzc || p0()) {
            return false;
        }
        this.C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.f6708m1;
        if (j != -9223372036854775807L) {
            return jElapsedRealtime - j < 100;
        }
        this.f6708m1 = jElapsedRealtime;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean G() {
        if (!this.K0) {
            return false;
        }
        zx1 zx1Var = this.Y0;
        if (zx1Var.l()) {
            return zx1Var.M && !zx1Var.t();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final int J(qx1 qx1Var, jy1 jy1Var) {
        int i4;
        r71 r71VarB;
        boolean z2;
        String str = jy1Var.f9560o;
        if (!ea.a(str)) {
            return 128;
        }
        int i10 = jy1Var.P;
        boolean z8 = i10 == 0;
        zx1 zx1Var = this.Y0;
        if (z8) {
            if (i10 != 0) {
                List listA = dz1.a("audio/raw", false, false);
                if ((listA.isEmpty() ? null : (uy1) listA.get(0)) == null) {
                    i4 = 0;
                }
            }
            zx1Var.getClass();
            bx1 bx1VarA = zx1Var.f15842p.a(zx1Var.n(jy1Var));
            g6 g6Var = new g6();
            g6Var.f8190a = bx1VarA.f6691a;
            g6Var.f8191b = bx1VarA.f6692b;
            g6Var.f8192c = bx1VarA.f6693c;
            ww1 ww1VarA = g6Var.a();
            if (ww1VarA.f14341a) {
                i4 = true != ww1VarA.f14342b ? 512 : 1536;
                if (ww1VarA.f14343c) {
                    i4 |= 2048;
                }
            } else {
                i4 = 0;
            }
            if (zx1Var.p(jy1Var) != 0) {
                return i4 | 172;
            }
        } else {
            i4 = 0;
        }
        if ("audio/raw".equals(str) && zx1Var.p(jy1Var) == 0) {
            return 129;
        }
        int i11 = jy1Var.H;
        int i12 = jy1Var.J;
        nx1 nx1Var = new nx1();
        nx1Var.e("audio/raw");
        nx1Var.G = i11;
        nx1Var.I = i12;
        nx1Var.J = 2;
        if (zx1Var.p(new jy1(nx1Var)) == 0) {
            return 129;
        }
        if (jy1Var.f9560o == null) {
            r71VarB = r71.f12346e;
        } else if (zx1Var.p(jy1Var) != 0) {
            List listA2 = dz1.a("audio/raw", false, false);
            uy1 uy1Var = listA2.isEmpty() ? null : (uy1) listA2.get(0);
            if (uy1Var != null) {
                r71VarB = v61.j(uy1Var);
            } else {
                r71VarB = dz1.b(qx1Var, jy1Var, false, false);
            }
        } else {
            r71VarB = dz1.b(qx1Var, jy1Var, false, false);
        }
        if (r71VarB.isEmpty()) {
            return 129;
        }
        if (!z8) {
            return 130;
        }
        uy1 uy1Var2 = (uy1) r71VarB.get(0);
        Context context = this.W0;
        boolean zB = uy1Var2.b(context, jy1Var);
        if (!zB) {
            int i13 = 1;
            while (true) {
                if (i13 >= r71VarB.f12348d) {
                    z2 = true;
                    break;
                }
                uy1 uy1Var3 = (uy1) r71VarB.get(i13);
                if (uy1Var3.b(context, jy1Var)) {
                    zB = true;
                    z2 = false;
                    uy1Var2 = uy1Var3;
                    break;
                }
                i13++;
            }
        } else {
            z2 = true;
            break;
        }
        int i14 = true != zB ? 3 : 4;
        int i15 = 8;
        if (zB && uy1Var2.c(jy1Var)) {
            i15 = 16;
        }
        return i14 | i15 | 32 | (true != uy1Var2.f13717g ? 0 : 64) | (true != z2 ? 0 : 128) | i4;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @Override // com.google.android.gms.internal.ads.yy1
    public final ArrayList L(qx1 qx1Var, jy1 jy1Var) {
        r71 r71VarB;
        if (jy1Var.f9560o == null) {
            r71VarB = r71.f12346e;
        } else if (this.Y0.p(jy1Var) != 0) {
            List listA = dz1.a("audio/raw", false, false);
            uy1 uy1Var = listA.isEmpty() ? null : (uy1) listA.get(0);
            if (uy1Var != null) {
                r71VarB = v61.j(uy1Var);
            } else {
                r71VarB = dz1.b(qx1Var, jy1Var, false, false);
            }
        } else {
            r71VarB = dz1.b(qx1Var, jy1Var, false, false);
        }
        HashMap map = dz1.f7480a;
        ArrayList arrayList = new ArrayList(r71VarB);
        Collections.sort(arrayList, new bz1(new bc0(24, this.W0, jy1Var)));
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean N(jy1 jy1Var) {
        i();
        return this.Y0.p(jy1Var) != 0;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final n8 O(uy1 uy1Var, jy1 jy1Var, float f10) {
        int iIntValue;
        Integer num;
        jy1[] jy1VarArr = this.F;
        jy1VarArr.getClass();
        int length = jy1VarArr.length;
        int iMax = jy1Var.f9561p;
        int i4 = 0;
        if (length != 1) {
            for (jy1 jy1Var2 : jy1VarArr) {
                if (uy1Var.d(jy1Var, jy1Var2).f8095d != 0) {
                    iMax = Math.max(iMax, jy1Var2.f9561p);
                }
            }
        }
        String str = uy1Var.f13711a;
        this.f6696a1 = iMax;
        HashSet hashSet = r5.f12318a;
        this.f6697b1 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str2 = uy1Var.f13713c;
        int i10 = this.f6696a1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str2);
        int i11 = jy1Var.H;
        mediaFormat.setInteger("channel-count", i11);
        int i12 = jy1Var.J;
        mediaFormat.setInteger("sample-rate", i12);
        s80.n(mediaFormat, jy1Var.f9563r);
        s80.x(mediaFormat, "max-input-size", i10);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        String str3 = jy1Var.f9560o;
        if ("audio/ac4".equals(str3)) {
            Pair pairC = eb0.c(jy1Var);
            if (pairC != null) {
                s80.x(mediaFormat, "profile", ((Integer) pairC.first).intValue());
                s80.x(mediaFormat, "level", ((Integer) pairC.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        nx1 nx1Var = new nx1();
        nx1Var.e("audio/raw");
        nx1Var.G = i11;
        nx1Var.I = i12;
        nx1Var.J = 4;
        jy1 jy1Var3 = new jy1(nx1Var);
        zx1 zx1Var = this.Y0;
        if (zx1Var.p(jy1Var3) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i13 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f6705j1));
        }
        jy1 jy1Var4 = null;
        if (Objects.equals(str3, "audio/iamf")) {
            rx1 rx1Var = zx1Var.f15842p;
            sw1 sw1Var = rx1Var != null ? rx1Var.f12558e : null;
            int i14 = 12;
            if (sw1Var == null) {
                yv0.A("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                b71 b71Var = ay1.f6381a;
                Iterator it = sw1Var.f12961d.iterator();
                do {
                    o51 o51Var = (o51) it;
                    if (!o51Var.hasNext()) {
                        iIntValue = 0;
                        break;
                    }
                    num = (Integer) o51Var.next();
                    iIntValue = num.intValue();
                } while (!ay1.f6381a.contains(num));
                if (iIntValue != 0) {
                    i14 = iIntValue;
                } else {
                    Iterator it2 = sw1Var.f12960c.iterator();
                    while (true) {
                        o51 o51Var2 = (o51) it2;
                        if (!o51Var2.hasNext()) {
                            break;
                        }
                        Integer num2 = (Integer) o51Var2.next();
                        int iIntValue2 = num2.intValue();
                        if (ay1.f6381a.contains(num2)) {
                            i4 = iIntValue2;
                            break;
                        }
                    }
                    if (i4 != 0) {
                        i14 = i4;
                    }
                }
                int iBitCount = Integer.bitCount(i14);
                mediaFormat.setInteger("channel-mask", i14);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        g0(mediaFormat);
        if ("audio/raw".equals(uy1Var.f13712b) && !"audio/raw".equals(str3)) {
            jy1Var4 = jy1Var;
        }
        this.f6699d1 = jy1Var4;
        return new n8(uy1Var, mediaFormat, jy1Var, null, this.Z0, 12);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final fu1 P(uy1 uy1Var, jy1 jy1Var, jy1 jy1Var2, boolean z2) {
        int i4;
        int i10;
        fu1 fu1VarD = uy1Var.d(jy1Var, jy1Var2);
        int i11 = fu1VarD.f8096e;
        if (this.f15446d0 == null && N(jy1Var2)) {
            i11 |= 32768;
        }
        String str = uy1Var.f13711a;
        if (jy1Var2.f9561p > this.f6696a1) {
            i11 |= 64;
        }
        if (i11 != 0) {
            i10 = 0;
            i4 = i11;
        } else {
            i4 = 0;
            i10 = fu1VarD.f8095d;
        }
        return new fu1(str, jy1Var, jy1Var2, i10, i4);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final long Q(long j) {
        long jW;
        zx1 zx1Var = this.Y0;
        boolean z2 = zx1Var.t() && this.f6707l1 != -9223372036854775807L;
        if (this.f6706k1) {
            if (!zx1Var.l()) {
                jW = -9223372036854775807L;
            } else if (zx1Var.f15840n.c()) {
                jW = zr0.v(((dx1) zx1Var.f15840n.f14348e).f7450b, zx1Var.f15844r.f11768a.getBufferSizeInFrames());
            } else {
                long bufferSizeInFrames = zx1Var.f15844r.f11768a.getBufferSizeInFrames();
                int iF = tt.F(((dx1) zx1Var.f15840n.f14348e).f7449a);
                iz.N(iF != -2147483647);
                jW = zr0.w(bufferSizeInFrames, 1000000L, iF, RoundingMode.DOWN);
            }
            if (this.f6704i1 && z2 && jW != -9223372036854775807L) {
                float fMin = Math.min(jW, this.f6707l1 - j);
                tb tbVar = zx1Var.f15848v;
                return Math.max(10000L, (long) ((fMin / (tbVar != null ? tbVar.f13198a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.K0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final float R(float f10, jy1 jy1Var, jy1[] jy1VarArr) {
        int integer = -1;
        for (jy1 jy1Var2 : jy1VarArr) {
            int i4 = jy1Var2.J;
            if (i4 != -1) {
                integer = Math.max(integer, i4);
            }
        }
        if (integer == -1) {
            MediaFormat mediaFormat = this.f15453k0;
            integer = (mediaFormat == null || !mediaFormat.containsKey("sample-rate")) ? -1 : mediaFormat.getInteger("sample-rate");
        }
        if (integer == -1) {
            return -1.0f;
        }
        return integer * f10;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void S(String str, long j, long j10) {
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new ex1(bc0Var, str, j, j10));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void T(String str) {
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new ex1(bc0Var, str, 4));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void U(Exception exc) {
        yv0.I("MediaCodecAudioRenderer", "Audio codec error", exc);
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new ex1(bc0Var, exc, 6));
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final fu1 V(u50 u50Var) {
        jy1 jy1Var = (jy1) u50Var.f13492c;
        jy1Var.getClass();
        this.f6698c1 = jy1Var;
        fu1 fu1VarV = super.V(u50Var);
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new s1(16, bc0Var, jy1Var, fu1VarV));
        }
        return fu1VarV;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void W(jy1 jy1Var, MediaFormat mediaFormat) throws ku1 {
        int iB;
        int integer;
        vz1 vz1Var;
        jy1 jy1Var2 = this.f6699d1;
        s81 s81Var = null;
        if (jy1Var2 != null) {
            jy1Var = jy1Var2;
        } else if (this.f15451i0 != null) {
            mediaFormat.getClass();
            if ("audio/raw".equals(jy1Var.f9560o)) {
                iB = jy1Var.K;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                iB = mediaFormat.getInteger("pcm-encoding");
            } else {
                iB = mediaFormat.containsKey("v-bits-per-sample") ? zr0.b(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            }
            int integer2 = mediaFormat.getInteger("channel-count");
            int i4 = jy1Var.I;
            if (i4 == -1 || jy1Var.H != integer2) {
                i4 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i4 = integer;
            }
            nx1 nx1Var = new nx1();
            nx1Var.e("audio/raw");
            nx1Var.J = iB;
            nx1Var.K = jy1Var.L;
            nx1Var.L = jy1Var.M;
            nx1Var.f11034k = jy1Var.f9557l;
            nx1Var.f11025a = jy1Var.f9547a;
            nx1Var.f11026b = jy1Var.f9548b;
            nx1Var.f11027c = v61.n(jy1Var.f9549c);
            nx1Var.f11028d = jy1Var.f9550d;
            nx1Var.f11029e = jy1Var.f9551e;
            nx1Var.f11030f = jy1Var.f9552f;
            nx1Var.G = integer2;
            nx1Var.H = i4;
            nx1Var.I = mediaFormat.getInteger("sample-rate");
            jy1Var = new jy1(nx1Var);
            if (this.f6697b1) {
                int i10 = jy1Var.H;
                if (i10 == 3) {
                    s81Var = n3.f10751a;
                } else if (i10 == 5) {
                    s81Var = n3.f10752b;
                } else if (i10 == 6) {
                    s81Var = n3.f10753c;
                } else if (i10 == 7) {
                    s81Var = n3.f10754d;
                } else if (i10 != 8) {
                    s81 s81Var2 = n3.f10751a;
                } else {
                    s81Var = n3.f10755e;
                }
            }
        }
        try {
            int i11 = Build.VERSION.SDK_INT;
            boolean z2 = true;
            if (i11 >= 29) {
                if (this.f15466x0) {
                    i();
                }
                iz.N(i11 >= 29);
            }
            zx1 zx1Var = this.Y0;
            qc1 qc1Var = new qc1(jy1Var);
            qc1Var.f11990c = s81Var;
            oh ohVar = this.L;
            qc1Var.f11991d = ohVar;
            qc1Var.f11992e = this.M;
            if (!ohVar.g() && (vz1Var = (vz1) qc1Var.f11992e) != null) {
                if (((oh) qc1Var.f11991d).e(vz1Var.f14018a) == -1) {
                    z2 = false;
                }
                iz.l(z2);
            }
            zx1Var.q(new gx1(qc1Var));
            h0(this.f15452j0);
        } catch (hx1 e10) {
            throw k(e10, e10.f8831a, false, 5001);
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void X() {
        this.Y0.E = true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final boolean Y(long j, long j10, ry1 ry1Var, ByteBuffer byteBuffer, int i4, int i10, int i11, long j11, boolean z2, boolean z8, jy1 jy1Var) throws ku1 {
        byteBuffer.getClass();
        this.f6707l1 = -9223372036854775807L;
        if (this.f6699d1 != null && (i10 & 2) != 0) {
            ry1Var.getClass();
            ry1Var.h(i4);
            return true;
        }
        zx1 zx1Var = this.Y0;
        if (z2) {
            if (ry1Var != null) {
                ry1Var.h(i4);
            }
            this.M0.f7734f += i11;
            zx1Var.E = true;
            return true;
        }
        try {
            if (!zx1Var.s(byteBuffer, j11, i11)) {
                this.f6707l1 = j11;
                return false;
            }
            if (ry1Var != null) {
                ry1Var.h(i4);
            }
            this.M0.f7733e += i11;
            return true;
        } catch (ix1 e10) {
            jy1 jy1Var2 = this.f6698c1;
            if (this.f15466x0) {
                i();
            }
            throw k(e10, jy1Var2, false, 5001);
        } catch (jx1 e11) {
            if (this.f15466x0) {
                i();
            }
            throw k(e11, jy1Var, e11.f9537b, 5002);
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void Z(du1 du1Var) {
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new yo0(14, bc0Var, du1Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public final void a(tb tbVar) {
        zx1 zx1Var = this.Y0;
        zx1Var.getClass();
        float f10 = tbVar.f13198a;
        String str = zr0.f15760a;
        tb tbVar2 = new tb(Math.max(0.1f, Math.min(f10, 8.0f)), Math.max(0.1f, Math.min(tbVar.f13199b, 8.0f)));
        zx1Var.f15848v = tbVar2;
        yx1 yx1Var = new yx1(tbVar2, -9223372036854775807L, -9223372036854775807L);
        if (zx1Var.l()) {
            zx1Var.f15846t = yx1Var;
        } else {
            zx1Var.f15847u = yx1Var;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void a0() throws ku1 {
        try {
            zx1 zx1Var = this.Y0;
            if (!zx1Var.M && zx1Var.l() && zx1Var.g()) {
                zx1Var.o();
                zx1Var.M = true;
            }
            long j = this.N0.f14673h;
            if (j != -9223372036854775807L) {
                this.f6707l1 = j;
            }
        } catch (jx1 e10) {
            throw k(e10, e10.f9538c, e10.f9537b, true != this.f15466x0 ? 5002 : 5003);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0047  */
    @Override // com.google.android.gms.internal.ads.vv1
    public final void b(int i4, Object obj) {
        u50 u50Var;
        zx1 zx1Var = this.Y0;
        if (i4 == 2) {
            obj.getClass();
            float fFloatValue = ((Float) obj).floatValue();
            if (zx1Var.I != fFloatValue) {
                zx1Var.I = fFloatValue;
                if (zx1Var.l()) {
                    zx1Var.f15844r.f11768a.setVolume(zx1Var.I);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 3) {
            a60 a60Var = (a60) obj;
            a60Var.getClass();
            if (zx1Var.f15845s.equals(a60Var)) {
                return;
            }
            zx1Var.f15845s = a60Var;
            zx1Var.j();
            return;
        }
        if (i4 == 6) {
            me0 me0Var = (me0) obj;
            me0Var.getClass();
            if (zx1Var.S.equals(me0Var)) {
                return;
            }
            if (zx1Var.f15844r != null) {
                zx1Var.S.getClass();
            }
            zx1Var.S = me0Var;
            return;
        }
        if (i4 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            zx1Var.T = audioDeviceInfo;
            px1 px1Var = zx1Var.f15844r;
            if (px1Var != null) {
                px1Var.f11768a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i4 == 16) {
            obj.getClass();
            this.f6705j1 = ((Integer) obj).intValue();
            ry1 ry1Var = this.f15451i0;
            if (ry1Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f6705j1));
            ry1Var.c(bundle);
            return;
        }
        if (i4 == 19) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            int i10 = zx1Var.U;
            if (iIntValue == 0 || iIntValue == -1) {
                iIntValue = -1;
            }
            if (i10 == iIntValue) {
                return;
            }
            zx1Var.U = iIntValue;
            zx1Var.j();
            return;
        }
        if (i4 == 9) {
            obj.getClass();
            zx1Var.f15849w = ((Boolean) obj).booleanValue();
            yx1 yx1Var = new yx1(zx1Var.f15848v, -9223372036854775807L, -9223372036854775807L);
            if (zx1Var.l()) {
                zx1Var.f15846t = yx1Var;
                return;
            } else {
                zx1Var.f15847u = yx1Var;
                return;
            }
        }
        if (i4 != 10) {
            if (i4 != 11) {
                return;
            }
            xu1 xu1Var = (xu1) obj;
            xu1Var.getClass();
            this.f15448e0 = xu1Var;
            return;
        }
        obj.getClass();
        int iIntValue2 = ((Integer) obj).intValue();
        if (zx1Var.R) {
            if (zx1Var.Q == iIntValue2) {
                zx1Var.R = false;
                if (zx1Var.Q != iIntValue2) {
                    zx1Var.Q = iIntValue2;
                    zx1Var.j();
                }
            }
        } else if (zx1Var.Q != iIntValue2) {
            zx1Var.Q = iIntValue2;
            zx1Var.j();
        }
        if (Build.VERSION.SDK_INT < 35 || (u50Var = this.Z0) == null) {
            return;
        }
        u50Var.s(iIntValue2);
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void b0(long j) {
        this.Y0.H = j;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void c(long j, boolean z2, boolean z8) {
        super.c(j, z2, z8);
        this.Y0.a();
        this.f6700e1 = j;
        this.f6707l1 = -9223372036854775807L;
        this.f6708m1 = -9223372036854775807L;
        this.f6709n1 = false;
        this.f6703h1 = false;
        this.f6704i1 = false;
        this.f6701f1 = true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void c0(cu1 cu1Var) {
        jy1 jy1Var;
        if (Build.VERSION.SDK_INT < 29 || (jy1Var = cu1Var.f7008c) == null || !Objects.equals(jy1Var.f9560o, "audio/opus") || !this.f15466x0) {
            return;
        }
        ByteBuffer byteBuffer = cu1Var.f7012g;
        byteBuffer.getClass();
        cu1Var.f7008c.getClass();
        if (byteBuffer.remaining() == 8) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong();
            px1 px1Var = this.Y0.f15844r;
            if (px1Var != null) {
                px1Var.b();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void d() {
        this.Y0.r();
        this.f6706k1 = true;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void e() {
        u0();
        this.f6706k1 = false;
        zx1 zx1Var = this.Y0;
        zx1Var.P = false;
        if (zx1Var.l()) {
            px1 px1Var = zx1Var.f15844r;
            sx1 sx1Var = px1Var.f11772e;
            sx1Var.f12975k = 0L;
            sx1Var.f12984t = 0;
            sx1Var.f12983s = 0;
            sx1Var.f12976l = 0L;
            sx1Var.f12989y = -9223372036854775807L;
            sx1Var.f12990z = -9223372036854775807L;
            if (sx1Var.f12985u == -9223372036854775807L) {
                sx1Var.f12973h.a(0);
            }
            sx1Var.f12987w = sx1Var.c();
            if (!px1Var.j || px1Var.b()) {
                px1Var.f11768a.pause();
            }
        }
        this.f6704i1 = false;
        this.f6708m1 = -9223372036854775807L;
        this.f6709n1 = false;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void f() {
        eu1 eu1Var;
        bc0 bc0Var = this.X0;
        this.f6702g1 = true;
        this.f6698c1 = null;
        this.f6707l1 = -9223372036854775807L;
        this.f6704i1 = false;
        try {
            try {
                this.Y0.a();
                super.f();
                eu1Var = this.M0;
                bc0Var.getClass();
                synchronized (eu1Var) {
                }
            } finally {
                super.f();
                eu1Var = this.M0;
                bc0Var.getClass();
                synchronized (eu1Var) {
                    Handler handler = (Handler) bc0Var.f6535b;
                    if (handler != null) {
                        handler.post(new cr0(10, bc0Var, eu1Var));
                    }
                }
            }
        } catch (Throwable th2) {
            eu1 eu1Var2 = this.M0;
            bc0Var.getClass();
            synchronized (eu1Var2) {
                Handler handler2 = (Handler) bc0Var.f6535b;
                if (handler2 != null) {
                    handler2.post(new cr0(10, bc0Var, eu1Var2));
                }
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void g() {
        zx1 zx1Var = this.Y0;
        this.f6703h1 = false;
        this.f6704i1 = false;
        this.f6707l1 = -9223372036854775807L;
        try {
            try {
                this.f15466x0 = false;
                d0();
                u();
                this.f15446d0 = null;
                if (this.f6702g1) {
                    this.f6702g1 = false;
                    zx1Var.b();
                }
            } catch (Throwable th2) {
                this.f15446d0 = null;
                throw th2;
            }
        } catch (Throwable th3) {
            if (this.f6702g1) {
                this.f6702g1 = false;
                zx1Var.b();
            }
            throw th3;
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void h() {
        u50 u50Var;
        com.google.android.gms.common.api.internal.z zVar;
        k0 k0Var;
        Handler handler;
        rx1 rx1Var = this.Y0.f15842p;
        zg0 zg0Var = rx1Var.f12556c;
        if (zg0Var != null) {
            zg0Var.e();
        }
        dv dvVar = rx1Var.f12559f;
        if (dvVar != null && dvVar.f7403b) {
            dvVar.E = null;
            Context context = dvVar.f7402a;
            iz.f(context).unregisterAudioDeviceCallback((tw1) dvVar.f7406e);
            if (Build.VERSION.SDK_INT >= 32 && (zVar = (com.google.android.gms.common.api.internal.z) dvVar.D) != null) {
                Spatializer spatializer = (Spatializer) zVar.f6057b;
                if (spatializer != null && (k0Var = (k0) zVar.f6059d) != null && (handler = (Handler) zVar.f6058c) != null) {
                    spatializer.removeOnSpatializerStateChangedListener(k0Var);
                    handler.removeCallbacksAndMessages(null);
                }
                dvVar.D = null;
            }
            context.unregisterReceiver((lg) dvVar.f7407f);
            uw1 uw1Var = (uw1) dvVar.C;
            if (uw1Var != null) {
                uw1Var.f13704a.unregisterContentObserver(uw1Var);
            }
            dvVar.f7403b = false;
        }
        if (Build.VERSION.SDK_INT < 35 || (u50Var = this.Z0) == null) {
            return;
        }
        ((HashSet) u50Var.f13491b).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) u50Var.f13492c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final String m() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final void s0(boolean z2, boolean z8) {
        eu1 eu1Var = new eu1();
        this.M0 = eu1Var;
        bc0 bc0Var = this.X0;
        Handler handler = (Handler) bc0Var.f6535b;
        if (handler != null) {
            handler.post(new ex1(bc0Var, eu1Var, 8));
        }
        i();
        qw1 qw1Var = this.f15449f;
        qw1Var.getClass();
        zx1 zx1Var = this.Y0;
        zx1Var.f15837k = qw1Var;
        bc1 bc1Var = this.C;
        bc1Var.getClass();
        zx1Var.f15842p.f12557d = bc1Var;
        zx1Var.f15838l = new fl0(this, 21);
    }

    public final void u0() {
        long j;
        long jMax;
        ArrayDeque arrayDeque;
        long j10;
        G();
        zx1 zx1Var = this.Y0;
        ju0 ju0Var = zx1Var.Z;
        if (!zx1Var.l() || zx1Var.F) {
            j = Long.MIN_VALUE;
            jMax = Long.MIN_VALUE;
        } else {
            long jMin = Math.min(zx1Var.f15844r.c(), zr0.v(((dx1) zx1Var.f15840n.f14348e).f7450b, zx1Var.m()));
            while (true) {
                arrayDeque = zx1Var.f15834g;
                if (arrayDeque.isEmpty() || jMin < ((yx1) arrayDeque.getFirst()).f15431c) {
                    break;
                } else {
                    zx1Var.f15847u = (yx1) arrayDeque.remove();
                }
            }
            yx1 yx1Var = zx1Var.f15847u;
            long jW = jMin - yx1Var.f15431c;
            long jY = zr0.y(yx1Var.f15429a.f13198a, jW);
            if (arrayDeque.isEmpty()) {
                d40 d40Var = (d40) ju0Var.f9496d;
                if (!d40Var.zzc()) {
                    j = Long.MIN_VALUE;
                } else if (d40Var.f7137n >= 1024) {
                    long j11 = d40Var.f7136m;
                    u30 u30Var = d40Var.j;
                    u30Var.getClass();
                    long jZza = j11 - ((long) (u30Var.f13461i.zza() * (u30Var.j * u30Var.f13454b)));
                    int i4 = d40Var.f7132h.f9234a;
                    int i10 = d40Var.f7131g.f9234a;
                    if (i4 == i10) {
                        jW = zr0.w(jW, jZza, d40Var.f7137n, RoundingMode.DOWN);
                        j = Long.MIN_VALUE;
                    } else {
                        j = Long.MIN_VALUE;
                        jW = zr0.w(jW, jZza * ((long) i4), d40Var.f7137n * ((long) i10), RoundingMode.DOWN);
                    }
                } else {
                    j = Long.MIN_VALUE;
                    jW = (long) (((double) d40Var.f7127c) * jW);
                }
                yx1 yx1Var2 = zx1Var.f15847u;
                j10 = yx1Var2.f15430b + jW;
                yx1Var2.f15432d = jW - jY;
            } else {
                j = Long.MIN_VALUE;
                yx1 yx1Var3 = zx1Var.f15847u;
                j10 = yx1Var3.f15430b + jY + yx1Var3.f15432d;
            }
            long j12 = ((cy1) ju0Var.f9495c).f7048l;
            jMax = zr0.v(((dx1) zx1Var.f15840n.f14348e).f7450b, j12) + j10;
            long j13 = zx1Var.W;
            if (j12 > j13) {
                long jV = zr0.v(((dx1) zx1Var.f15840n.f14348e).f7450b, j12 - j13);
                zx1Var.W = j12;
                zx1Var.X += jV;
                if (zx1Var.Y == null) {
                    zx1Var.Y = new Handler(Looper.myLooper());
                }
                zx1Var.Y.removeCallbacksAndMessages(null);
                zx1Var.Y.postDelayed(new wr0(zx1Var, 20), 100L);
            }
        }
        if (jMax != j) {
            if (!this.f6701f1) {
                jMax = Math.max(this.f6700e1, jMax);
            }
            this.f6700e1 = jMax;
            this.f6701f1 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public final long zzg() {
        if (this.D == 2) {
            u0();
        }
        return this.f6700e1;
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public final boolean zzh() {
        boolean z2 = this.f6703h1;
        this.f6703h1 = false;
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.iv1
    public final tb zzj() {
        return this.Y0.f15848v;
    }

    @Override // com.google.android.gms.internal.ads.yy1
    public final iv1 q0() {
        return this;
    }
}

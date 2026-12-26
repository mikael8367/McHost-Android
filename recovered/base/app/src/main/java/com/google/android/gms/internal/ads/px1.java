package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class px1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Object f11765o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ScheduledExecutorService f11766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f11767q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioTrack f11768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dx1 f11769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ps0 f11770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public qc1 f11771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sx1 f11772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ju0 f11775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zg0 f11776i = new zg0(Thread.currentThread());
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11777k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11778l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11779m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11780n;

    public px1(AudioTrack audioTrack, dx1 dx1Var, ps0 ps0Var, bc1 bc1Var) {
        this.f11768a = audioTrack;
        this.f11769b = dx1Var;
        this.f11770c = ps0Var;
        int i4 = dx1Var.f7449a;
        boolean zD = zr0.d(i4);
        this.f11773f = zD;
        if (zD) {
            this.f11774g = zr0.f(i4) * Integer.bitCount(dx1Var.f7451c);
        } else {
            this.f11774g = -1;
        }
        this.f11772e = new sx1(new sq0(this, 14), bc1Var, audioTrack, dx1Var.f7449a, this.f11774g, dx1Var.f7452d);
        if (ps0Var != null) {
            this.f11771d = new qc1(audioTrack, ps0Var);
        }
        this.f11775h = b() ? new ju0(this) : null;
    }

    public final boolean a(int i4, ByteBuffer byteBuffer) {
        ps0 ps0Var;
        rx1 rx1Var;
        dv dvVar;
        boolean z2 = this.f11773f;
        if (!z2 && this.f11779m == 0) {
            this.f11779m = zx1.c(this.f11769b.f7449a, byteBuffer);
        }
        zg0 zg0Var = this.f11776i;
        zg0Var.getClass();
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = zg0Var.f15667a;
        AudioTrack audioTrack = this.f11768a;
        if (threadCurrentThread == thread) {
            d();
            int underrunCount = audioTrack.getUnderrunCount();
            int i10 = this.f11780n;
            this.f11780n = underrunCount;
            if (underrunCount > i10) {
                zg0Var.c(-1, hw1.f8814c);
                zg0Var.d();
            }
        }
        int iRemaining = byteBuffer.remaining();
        boolean z8 = true;
        int iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        if (iWrite >= 0) {
            z8 = iWrite == iRemaining;
            if (z2) {
                this.f11777k += (long) iWrite;
                return z8;
            }
            if (z8) {
                this.f11778l = (((long) this.f11779m) * ((long) i4)) + this.f11778l;
            }
            return z8;
        }
        if (iWrite != -6 && iWrite != -32) {
            z8 = false;
        }
        if (z8 && (ps0Var = this.f11770c) != null && (dvVar = (rx1Var = (rx1) ps0Var.f11737b).f12559f) != null) {
            sw1 sw1Var = sw1.f12955f;
            rx1Var.f12558e = sw1Var;
            dvVar.k(sw1Var);
        }
        throw new xw1(iWrite, z8);
    }

    public final boolean b() {
        return Build.VERSION.SDK_INT >= 29 && this.f11768a.isOffloadedPlayback();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0355  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:79:0x02c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x02da  */
    /* JADX WARN: Code duplicated, block: B:87:0x0309  */
    /* JADX WARN: Code duplicated, block: B:8:0x003f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0318  */
    /* JADX WARN: Code duplicated, block: B:91:0x031d  */
    /* JADX WARN: Code duplicated, block: B:92:0x032a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0331  */
    /* JADX WARN: Code duplicated, block: B:95:0x0337  */
    /* JADX WARN: Code duplicated, block: B:97:0x0341  */
    /* JADX WARN: Code duplicated, block: B:98:0x034e  */
    public final long c() {
        long j;
        kx1 kx1Var;
        int i4;
        AudioTrack audioTrack;
        sx1 sx1Var;
        long jB;
        int i10;
        long j10;
        boolean z2;
        AudioTimestamp audioTimestamp;
        float f10;
        int i11;
        int i12;
        int i13;
        AudioTimestamp audioTimestamp2;
        long j11;
        long j12;
        long j13;
        int i14;
        Method method;
        Method method2;
        long jD = d();
        sx1 sx1Var2 = this.f11772e;
        kx1 kx1Var2 = sx1Var2.f12973h;
        int i15 = sx1Var2.f12970e;
        bc1 bc1Var = sx1Var2.f12967b;
        float f11 = sx1Var2.f12974i;
        AudioTrack audioTrack2 = sx1Var2.f12969d;
        if (audioTrack2.getPlayState() == 3) {
            bc1Var.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - sx1Var2.f12976l >= DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
                long jV = zr0.v(i15, sx1Var2.c());
                if (jV != 0) {
                    long[] jArr = sx1Var2.f12968c;
                    int i16 = sx1Var2.f12983s;
                    if (f11 != 1.0f) {
                        jV = Math.round(jV / ((double) f11));
                    }
                    jArr[i16] = jV - jNanoTime;
                    sx1Var2.f12983s = (sx1Var2.f12983s + 1) % 10;
                    int i17 = sx1Var2.f12984t;
                    if (i17 < 10) {
                        sx1Var2.f12984t = i17 + 1;
                    }
                    sx1Var2.f12976l = jNanoTime;
                    sx1Var2.f12975k = 0L;
                    int i18 = 0;
                    while (true) {
                        int i19 = sx1Var2.f12984t;
                        if (i18 >= i19) {
                            break;
                        }
                        sx1Var2.f12975k = (jArr[i18] / ((long) i19)) + sx1Var2.f12975k;
                        i18++;
                    }
                } else {
                    j = jD;
                    sx1Var2 = sx1Var2;
                    kx1Var = kx1Var2;
                    i4 = i15;
                    bc1Var = bc1Var;
                    audioTrack = audioTrack2;
                }
            }
            long j14 = sx1Var2.f12978n;
            if (!sx1Var2.f12972g || (method = sx1Var2.f12977m) == null) {
                audioTrack = audioTrack2;
                j10 = j14;
            } else {
                j10 = j14;
                if (jNanoTime - sx1Var2.f12979o >= 500000) {
                    try {
                        Integer num = (Integer) method.invoke(audioTrack2, null);
                        String str = zr0.f15760a;
                        audioTrack = audioTrack2;
                        try {
                            long jIntValue = (((long) num.intValue()) * 1000) - sx1Var2.f12971f;
                            sx1Var2.f12978n = jIntValue;
                            long jMax = Math.max(jIntValue, 0L);
                            sx1Var2.f12978n = jMax;
                            if (jMax > 10000000) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(jMax).length() + 41);
                                sb2.append("Ignoring impossibly large audio latency: ");
                                sb2.append(jMax);
                                yv0.A("AudioTrackAudioOutput", sb2.toString());
                                sx1Var2.f12978n = 0L;
                            }
                        } catch (Exception unused) {
                            method2 = null;
                            sx1Var2.f12977m = method2;
                        }
                    } catch (Exception unused2) {
                        audioTrack = audioTrack2;
                        method2 = null;
                    }
                    sx1Var2.f12979o = jNanoTime;
                } else {
                    audioTrack = audioTrack2;
                }
            }
            boolean z8 = j10 != sx1Var2.f12978n;
            long jB2 = sx1Var2.b(jNanoTime);
            sq0 sq0Var = kx1Var2.f9956c;
            int i20 = kx1Var2.f9955b;
            ua uaVar = kx1Var2.f9954a;
            j = jD;
            if (z8 || jNanoTime - kx1Var2.f9960g >= kx1Var2.f9959f) {
                kx1Var2.f9960g = jNanoTime;
                AudioTrack audioTrack3 = (AudioTrack) uaVar.f13535d;
                AudioTimestamp audioTimestamp3 = (AudioTimestamp) uaVar.f13536e;
                boolean timestamp = audioTrack3.getTimestamp(audioTimestamp3);
                if (timestamp) {
                    long j15 = audioTimestamp3.framePosition;
                    if (uaVar.f13533b > j15) {
                        uaVar.f13532a++;
                    }
                    uaVar.f13533b = j15;
                    uaVar.f13534c = j15 + (uaVar.f13532a << 32);
                }
                if (timestamp) {
                    long j16 = audioTimestamp3.nanoTime / 1000;
                    z2 = timestamp;
                    audioTimestamp = audioTimestamp3;
                    long jY = zr0.y(f11, jNanoTime - (((AudioTimestamp) uaVar.f13536e).nanoTime / 1000)) + zr0.v(i20, uaVar.f13534c);
                    if (Math.abs(j16 - jNanoTime) > 5000000) {
                        long j17 = uaVar.f13534c;
                        long jD2 = ((px1) sq0Var.f12909b).d();
                        i4 = i15;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(j17).length() + 52 + String.valueOf(j16).length() + 2 + String.valueOf(jNanoTime).length() + 2 + String.valueOf(jB2).length() + 2 + String.valueOf(jD2).length());
                        f10 = f11;
                        s.f0.x(sb3, "Spurious audio timestamp (system clock mismatch): ", j17, ", ");
                        sb3.append(j16);
                        s.f0.x(sb3, ", ", jNanoTime, ", ");
                        sb3.append(jB2);
                        sb3.append(", ");
                        sb3.append(jD2);
                        String string = sb3.toString();
                        HashSet hashSet = r5.f12318a;
                        yv0.A("AudioTrackAudioOutput", string);
                        kx1Var = kx1Var2;
                        kx1Var.a(4);
                        i11 = i20;
                    } else {
                        f10 = f11;
                        i4 = i15;
                        kx1Var = kx1Var2;
                        if (Math.abs(jY - jB2) > 5000000) {
                            long j18 = uaVar.f13534c;
                            long jD3 = ((px1) sq0Var.f12909b).d();
                            i11 = i20;
                            StringBuilder sb4 = new StringBuilder(String.valueOf(j18).length() + 54 + String.valueOf(j16).length() + 2 + String.valueOf(jNanoTime).length() + 2 + String.valueOf(jB2).length() + 2 + String.valueOf(jD3).length());
                            s.f0.x(sb4, "Spurious audio timestamp (frame position mismatch): ", j18, ", ");
                            sb4.append(j16);
                            s.f0.x(sb4, ", ", jNanoTime, ", ");
                            sb4.append(jB2);
                            sb4.append(", ");
                            sb4.append(jD3);
                            String string2 = sb4.toString();
                            HashSet hashSet2 = r5.f12318a;
                            yv0.A("AudioTrackAudioOutput", string2);
                            kx1Var.a(4);
                        } else {
                            i11 = i20;
                            if (kx1Var.f9957d == 4) {
                                i12 = 0;
                                kx1Var.a(0);
                            }
                            i13 = kx1Var.f9957d;
                            if (i13 != 0) {
                                audioTimestamp2 = audioTimestamp;
                                f11 = f10;
                                if (z2) {
                                    j11 = audioTimestamp2.nanoTime;
                                    if (j11 / 1000 >= kx1Var.f9958e) {
                                        kx1Var.f9961h = uaVar.f13534c;
                                        kx1Var.f9962i = j11 / 1000;
                                        kx1Var.a(1);
                                    }
                                } else if (jNanoTime - kx1Var.f9958e > 500000) {
                                    kx1Var.a(3);
                                }
                            } else if (i13 != 1) {
                                if (i13 != 2) {
                                    if (i13 == 3 && z2) {
                                        kx1Var.a(i12);
                                    }
                                } else if (!z2) {
                                    kx1Var.a(i12);
                                }
                                f11 = f10;
                            } else if (z2) {
                                j12 = uaVar.f13534c;
                                j13 = kx1Var.f9961h;
                                if (j12 <= j13) {
                                    f11 = f10;
                                } else {
                                    i14 = i11;
                                    f11 = f10;
                                    if (Math.abs((zr0.y(f11, jNanoTime - (((AudioTimestamp) uaVar.f13536e).nanoTime / 1000)) + zr0.v(i14, uaVar.f13534c)) - (zr0.y(f11, jNanoTime - kx1Var.f9962i) + zr0.v(i14, j13))) < 1000) {
                                        kx1Var.a(2);
                                    }
                                }
                                if (jNanoTime - kx1Var.f9958e > 2000000) {
                                    kx1Var.a(3);
                                } else {
                                    kx1Var.f9961h = uaVar.f13534c;
                                    kx1Var.f9962i = audioTimestamp.nanoTime / 1000;
                                }
                            } else {
                                f11 = f10;
                                kx1Var.a(0);
                            }
                        }
                    }
                } else {
                    z2 = timestamp;
                    audioTimestamp = audioTimestamp3;
                    f10 = f11;
                    i4 = i15;
                    i11 = i20;
                    kx1Var = kx1Var2;
                }
                i12 = 0;
                i13 = kx1Var.f9957d;
                if (i13 != 0) {
                    audioTimestamp2 = audioTimestamp;
                    f11 = f10;
                    if (z2) {
                        j11 = audioTimestamp2.nanoTime;
                        if (j11 / 1000 >= kx1Var.f9958e) {
                            kx1Var.f9961h = uaVar.f13534c;
                            kx1Var.f9962i = j11 / 1000;
                            kx1Var.a(1);
                        }
                    } else if (jNanoTime - kx1Var.f9958e > 500000) {
                        kx1Var.a(3);
                    }
                } else if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 == 3) {
                            kx1Var.a(i12);
                        }
                    } else if (!z2) {
                        kx1Var.a(i12);
                    }
                    f11 = f10;
                } else if (z2) {
                    j12 = uaVar.f13534c;
                    j13 = kx1Var.f9961h;
                    if (j12 <= j13) {
                        f11 = f10;
                    } else {
                        i14 = i11;
                        f11 = f10;
                        if (Math.abs((zr0.y(f11, jNanoTime - (((AudioTimestamp) uaVar.f13536e).nanoTime / 1000)) + zr0.v(i14, uaVar.f13534c)) - (zr0.y(f11, jNanoTime - kx1Var.f9962i) + zr0.v(i14, j13))) < 1000) {
                            kx1Var.a(2);
                        }
                    }
                    if (jNanoTime - kx1Var.f9958e > 2000000) {
                        kx1Var.a(3);
                    } else {
                        kx1Var.f9961h = uaVar.f13534c;
                        kx1Var.f9962i = audioTimestamp.nanoTime / 1000;
                    }
                } else {
                    f11 = f10;
                    kx1Var.a(0);
                }
            } else {
                sx1Var2 = sx1Var2;
                kx1Var = kx1Var2;
                i4 = i15;
                bc1Var = bc1Var;
            }
        } else {
            j = jD;
            sx1Var2 = sx1Var2;
            kx1Var = kx1Var2;
            i4 = i15;
            bc1Var = bc1Var;
            audioTrack = audioTrack2;
        }
        bc1Var.getClass();
        long jNanoTime2 = System.nanoTime() / 1000;
        boolean z10 = kx1Var.f9957d == 2;
        if (z10) {
            ua uaVar2 = kx1Var.f9954a;
            jB = zr0.y(f11, jNanoTime2 - (((AudioTimestamp) uaVar2.f13536e).nanoTime / 1000)) + zr0.v(kx1Var.f9955b, uaVar2.f13534c);
            sx1Var = sx1Var2;
        } else {
            sx1Var = sx1Var2;
            jB = sx1Var.b(jNanoTime2);
        }
        long jV2 = zr0.v(i4, j);
        if (jB >= jV2) {
            sx1Var.f12975k = 0L;
            sx1Var.f12984t = 0;
            sx1Var.f12983s = 0;
            sx1Var.f12976l = 0L;
            sx1Var.f12989y = -9223372036854775807L;
            sx1Var.f12990z = -9223372036854775807L;
            kx1Var.a(0);
            return jV2;
        }
        int playState = audioTrack.getPlayState();
        if (playState != 3) {
            if (playState != 1) {
                return jB;
            }
            sx1Var.a(jB);
            return jB;
        }
        if (z10 || ((i10 = kx1Var.f9957d) != 0 && i10 != 1)) {
            sx1Var.a(jB);
        }
        long j19 = sx1Var.f12990z;
        if (j19 != -9223372036854775807L) {
            long j20 = jB - sx1Var.f12989y;
            long jY2 = zr0.y(f11, jNanoTime2 - j19);
            long j21 = sx1Var.f12989y + jY2;
            long jAbs = Math.abs(j21 - jB);
            if (j20 != 0 && jAbs < 1000000) {
                long j22 = (jY2 * 10) / 100;
                jB = Math.max(j21 - j22, Math.min(jB, j21 + j22));
            }
        }
        sx1Var.f12990z = jNanoTime2;
        sx1Var.f12989y = jB;
        return jB;
    }

    public final long d() {
        if (!this.f11773f) {
            return this.f11778l;
        }
        long j = this.f11777k;
        String str = zr0.f15760a;
        long j10 = this.f11774g;
        return ((j + j10) - 1) / j10;
    }
}

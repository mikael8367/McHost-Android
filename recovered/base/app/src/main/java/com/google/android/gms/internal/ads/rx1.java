package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rx1 {
    public static final /* synthetic */ int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ps0 f12555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zg0 f12556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bc1 f12557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public sw1 f12558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dv f12559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Looper f12560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f12561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u50 f12562i;

    static {
        yv0.b(qx1.f12188c);
    }

    public /* synthetic */ rx1(ju0 ju0Var) {
        Context context = (Context) ju0Var.f9494b;
        this.f12554a = context;
        u50 u50Var = (u50) ju0Var.f9496d;
        u50Var.getClass();
        this.f12562i = u50Var;
        this.f12558e = (sw1) ju0Var.f9495c;
        this.f12555b = context == null ? null : new ps0(this, 14);
        this.f12557d = bc1.f6538c;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    public final bx1 a(zw1 zw1Var) {
        ww1 ww1VarA;
        int i4;
        boolean zBooleanValue;
        int i10;
        d(zw1Var);
        jy1 jy1Var = zw1Var.f15810a;
        a60 a60Var = zw1Var.f15811b;
        u50 u50Var = this.f12562i;
        u50Var.getClass();
        jy1Var.getClass();
        String str = jy1Var.f9560o;
        a60Var.getClass();
        int i11 = Build.VERSION.SDK_INT;
        int i12 = 2;
        if (i11 < 29 || (i4 = jy1Var.J) == -1) {
            ww1VarA = ww1.f14340d;
        } else {
            Context context = (Context) u50Var.f13491b;
            Boolean bool = (Boolean) u50Var.f13492c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                if (context != null) {
                    String parameters = iz.f(context).getParameters("offloadVariableRateSupported");
                    u50Var.f13492c = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                } else {
                    u50Var.f13492c = Boolean.FALSE;
                }
                zBooleanValue = ((Boolean) u50Var.f13492c).booleanValue();
            }
            str.getClass();
            int iG = ea.g(str, jy1Var.f9556k);
            if (iG != 0) {
                switch (iG) {
                    case 2:
                    case 3:
                        i10 = 3;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i10 = 21;
                        break;
                    case 7:
                    case 8:
                        i10 = 23;
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        i10 = 28;
                        break;
                    case 13:
                    case 19:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    default:
                        i10 = Integer.MAX_VALUE;
                        break;
                    case 14:
                        i10 = 25;
                        break;
                    case 20:
                        i10 = 30;
                        break;
                    case 21:
                    case 22:
                        i10 = 31;
                        break;
                    case 30:
                    case 31:
                        i10 = 34;
                        break;
                }
                if (i11 < i10) {
                    ww1VarA = ww1.f14340d;
                } else {
                    int iE = jy1Var.I;
                    if (iE == -1) {
                        iE = zr0.e(jy1Var.H);
                    }
                    if (iE != 0) {
                        try {
                            AudioFormat audioFormatBuild = new AudioFormat.Builder().setSampleRate(i4).setChannelMask(iE).setEncoding(iG).build();
                            if (i11 >= 33) {
                                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormatBuild, a60Var.a());
                                if ((directPlaybackSupport & 1) == 0) {
                                    ww1VarA = ww1.f14340d;
                                } else {
                                    boolean z2 = (directPlaybackSupport & 3) == 3;
                                    g6 g6Var = new g6();
                                    g6Var.f8190a = true;
                                    g6Var.f8191b = z2;
                                    g6Var.f8192c = zBooleanValue;
                                    ww1VarA = g6Var.a();
                                }
                            } else if (i11 >= 31) {
                                int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormatBuild, a60Var.a());
                                if (playbackOffloadSupport == 0) {
                                    ww1VarA = ww1.f14340d;
                                } else {
                                    g6 g6Var2 = new g6();
                                    boolean z8 = i11 > 32 && playbackOffloadSupport == 2;
                                    g6Var2.f8190a = true;
                                    g6Var2.f8191b = z8;
                                    g6Var2.f8192c = zBooleanValue;
                                    ww1VarA = g6Var2.a();
                                }
                            } else if (AudioManager.isOffloadedPlaybackSupported(audioFormatBuild, a60Var.a())) {
                                g6 g6Var3 = new g6();
                                g6Var3.f8190a = true;
                                g6Var3.f8192c = zBooleanValue;
                                ww1VarA = g6Var3.a();
                            } else {
                                ww1VarA = ww1.f14340d;
                            }
                        } catch (IllegalArgumentException unused) {
                            ww1VarA = ww1.f14340d;
                        }
                    } else {
                        ww1VarA = ww1.f14340d;
                    }
                }
            } else {
                ww1VarA = ww1.f14340d;
            }
        }
        ax1 ax1Var = new ax1();
        if (!Objects.equals(str, "audio/raw") ? this.f12558e.b(jy1Var, a60Var) == null : jy1Var.K != 2) {
            i12 = 0;
        }
        ax1Var.f6370d = i12;
        ax1Var.f6367a = ww1VarA.f14341a;
        ax1Var.f6368b = ww1VarA.f14342b;
        ax1Var.f6369c = ww1VarA.f14343c;
        return ax1Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    public final dx1 b(zw1 zw1Var) throws yw1 {
        int iIntValue;
        int i4;
        char c10;
        int iF;
        int iG;
        int i10;
        int i11;
        int iF2;
        boolean z2;
        d(zw1Var);
        jy1 jy1Var = zw1Var.f15810a;
        a60 a60Var = zw1Var.f15811b;
        String str = jy1Var.f9560o;
        int i12 = jy1Var.H;
        int i13 = jy1Var.J;
        if (Objects.equals(str, "audio/raw")) {
            i4 = jy1Var.K;
            iz.l(zr0.d(i4));
            iIntValue = jy1Var.I;
            if (iIntValue == -1) {
                iIntValue = zr0.e(i12);
            }
            iF = zr0.f(i4) * i12;
            c10 = 0;
        } else {
            ww1 ww1Var = ww1.f14340d;
            Pair pairB = this.f12558e.b(jy1Var, a60Var);
            if (pairB == null) {
                throw new yw1("Unable to configure passthrough for: ".concat(String.valueOf(jy1Var)));
            }
            int iIntValue2 = ((Integer) pairB.first).intValue();
            iIntValue = ((Integer) pairB.second).intValue();
            i4 = iIntValue2;
            c10 = 2;
            iF = -1;
        }
        int i14 = jy1Var.j;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i14 == -1) {
            i14 = 768000;
        }
        int iMax = zw1Var.f15815f;
        if (iMax == -1) {
            int minBufferSize = AudioTrack.getMinBufferSize(i13, iIntValue, i4);
            iz.N(minBufferSize != -2);
            if (iF == -1) {
                iF = 1;
            }
            if (c10 == 0) {
                iG = bp1.g(((((long) i13) * 500000) * ((long) iF)) / 1000000);
            } else if (c10 != 1) {
                if (i4 == 5) {
                    i10 = 500000;
                } else {
                    if (i4 == 8) {
                        i10 = 1000000;
                        i11 = 8;
                    } else {
                        i10 = 250000;
                    }
                    if (i14 != -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        iF2 = yv0.q(i14, 8);
                    } else {
                        iF2 = tt.F(i11);
                        if (iF2 != -2147483647) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        iz.N(z2);
                    }
                    iG = bp1.g((((long) i10) * ((long) iF2)) / 1000000);
                }
                i11 = i4;
                if (i14 != -1) {
                    RoundingMode roundingMode2 = RoundingMode.CEILING;
                    iF2 = yv0.q(i14, 8);
                } else {
                    iF2 = tt.F(i11);
                    if (iF2 != -2147483647) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iz.N(z2);
                }
                iG = bp1.g((((long) i10) * ((long) iF2)) / 1000000);
            } else {
                int iF3 = tt.F(i4);
                iz.N(iF3 != -2147483647);
                iG = bp1.g((((long) iF3) * 50000000) / 1000000);
            }
            iMax = (((Math.max(minBufferSize, iG) + iF) - 1) / iF) * iF;
        }
        a3 a3Var = new a3();
        a60 a60Var2 = a60.f6143b;
        a3Var.f6111b = i13;
        a3Var.f6112c = iIntValue;
        a3Var.f6110a = i4;
        a3Var.f6113d = iMax;
        a3Var.f6114e = zw1Var.f15813d;
        a3Var.f6116g = a60Var;
        a3Var.f6115f = zw1Var.f15814e;
        return new dx1(a3Var);
    }

    public final px1 c(dx1 dx1Var) throws cx1 {
        Context context;
        try {
            int i4 = dx1Var.f7454f;
            int i10 = dx1Var.f7455g;
            Context context2 = null;
            if (i10 != -1 && (context = this.f12554a) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.f12561h;
                if (context3 == null || context3.getDeviceId() != i10) {
                    this.f12561h = context.createDeviceContext(i10);
                }
                context2 = this.f12561h;
                i4 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(dx1Var.f7453e.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(dx1Var.f7450b).setChannelMask(dx1Var.f7451c).setEncoding(dx1Var.f7449a).build()).setTransferMode(1).setBufferSizeInBytes(dx1Var.f7452d).setSessionId(i4);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i11 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new px1(audioTrackBuild, dx1Var, this.f12555b, this.f12557d);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new cx1();
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new cx1(e);
        } catch (UnsupportedOperationException e11) {
            e = e11;
            throw new cx1(e);
        }
    }

    public final void d(zw1 zw1Var) {
        Context context;
        sw1 sw1VarA;
        AudioDeviceInfo audioDeviceInfo = zw1Var.f15812c;
        a60 a60Var = zw1Var.f15811b;
        e();
        dv dvVar = this.f12559f;
        if (dvVar == null && (context = this.f12554a) != null) {
            dv dvVar2 = new dv(context, new tk0(this, 18), a60Var, audioDeviceInfo);
            this.f12559f = dvVar2;
            if (dvVar2.f7403b) {
                sw1VarA = (sw1) dvVar2.E;
                sw1VarA.getClass();
            } else {
                dvVar2.f7403b = true;
                uw1 uw1Var = (uw1) dvVar2.C;
                if (uw1Var != null) {
                    uw1Var.f13704a.registerContentObserver(uw1Var.f13705b, false, uw1Var);
                }
                tw1 tw1Var = (tw1) dvVar2.f7406e;
                Handler handler = (Handler) dvVar2.f7405d;
                Context context2 = dvVar2.f7402a;
                iz.f(context2).registerAudioDeviceCallback(tw1Var, handler);
                if (Build.VERSION.SDK_INT >= 32 && ((com.google.android.gms.common.api.internal.z) dvVar2.D) == null) {
                    dvVar2.D = new com.google.android.gms.common.api.internal.z(context2, new wr0(dvVar2, 19), Boolean.valueOf(zr0.j(context2)));
                }
                sw1VarA = sw1.a(context2, context2.registerReceiver((lg) dvVar2.f7407f, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), (a60) dvVar2.G, (AudioDeviceInfo) dvVar2.F, dvVar2.j());
                dvVar2.E = sw1VarA;
            }
            this.f12558e = sw1VarA;
        } else if (dvVar != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals((AudioDeviceInfo) dvVar.F)) {
                dvVar.F = audioDeviceInfo;
                Context context3 = dvVar.f7402a;
                a60 a60Var2 = (a60) dvVar.G;
                List listJ = dvVar.j();
                r71 r71Var = sw1.f12954e;
                dvVar.k(sw1.a(context3, context3.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a60Var2, audioDeviceInfo, listJ));
            }
            dv dvVar3 = this.f12559f;
            if (!Objects.equals(a60Var, (a60) dvVar3.G)) {
                dvVar3.G = a60Var;
                Context context4 = dvVar3.f7402a;
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) dvVar3.F;
                List listJ2 = dvVar3.j();
                r71 r71Var2 = sw1.f12954e;
                dvVar3.k(sw1.a(context4, context4.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), a60Var, audioDeviceInfo2, listJ2));
            }
        }
        this.f12558e.getClass();
    }

    public final void e() {
        if (this.f12554a == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f12560g;
        boolean z2 = true;
        if (looper != null && looper != looperMyLooper) {
            z2 = false;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null";
        if (!z2) {
            throw new IllegalStateException(s80.L("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
        this.f12560g = looperMyLooper;
    }
}

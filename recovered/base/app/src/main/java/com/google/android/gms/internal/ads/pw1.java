package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pw1 implements gw1 {
    public String F;
    public PlaybackMetrics.Builder G;
    public ku1 J;
    public u50 K;
    public u50 L;
    public u50 M;
    public jy1 N;
    public jy1 O;
    public jy1 P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11758a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mw1 f11760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PlaybackSession f11761d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f11759b = s80.j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zg f11763f = new zg();
    public final og C = new og();
    public final HashMap E = new HashMap();
    public final HashMap D = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11762e = SystemClock.elapsedRealtime();
    public int H = 0;
    public int I = 0;

    public pw1(Context context, PlaybackSession playbackSession) {
        this.f11758a = context.getApplicationContext();
        this.f11761d = playbackSession;
        mw1 mw1Var = new mw1();
        this.f11760c = mw1Var;
        mw1Var.f10707d = this;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void c(eu1 eu1Var) {
        this.S += eu1Var.f7735g;
        this.T += eu1Var.f7733e;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void d(int i4) {
        if (i4 == 1) {
            this.Q = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void e(fw1 fw1Var, int i4, long j) {
        vz1 vz1Var = fw1Var.f8108d;
        if (vz1Var != null) {
            String strA = this.f11760c.a(fw1Var.f8106b, vz1Var);
            HashMap map = this.E;
            Long l10 = (Long) map.get(strA);
            HashMap map2 = this.D;
            Long l11 = (Long) map2.get(strA);
            map.put(strA, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j));
            map2.put(strA, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i4)));
        }
    }

    public final void f(int i4, long j, jy1 jy1Var, int i10) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = ow1.q(i4).setTimeSinceCreatedMillis(j - this.f11762e);
        if (jy1Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i10 != 1 ? 1 : 2);
            String str = jy1Var.f9559n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = jy1Var.f9560o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = jy1Var.f9556k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i11 = jy1Var.j;
            if (i11 != -1) {
                timeSinceCreatedMillis.setBitrate(i11);
            }
            int i12 = jy1Var.f9567v;
            if (i12 != -1) {
                timeSinceCreatedMillis.setWidth(i12);
            }
            int i13 = jy1Var.f9568w;
            if (i13 != -1) {
                timeSinceCreatedMillis.setHeight(i13);
            }
            int i14 = jy1Var.H;
            if (i14 != -1) {
                timeSinceCreatedMillis.setChannelCount(i14);
            }
            int i15 = jy1Var.J;
            if (i15 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i15);
            }
            String str4 = jy1Var.f9550d;
            if (str4 != null) {
                String str5 = zr0.f15760a;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = jy1Var.f9571z;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        this.f11759b.execute(new cr0(8, this, timeSinceCreatedMillis.build()));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    public final void g(oh ohVar, vz1 vz1Var) {
        int iE;
        Matcher matcher;
        String strGroup;
        int i4;
        PlaybackMetrics.Builder builder = this.G;
        if (vz1Var == null || (iE = ohVar.e(vz1Var.f14018a)) == -1) {
            return;
        }
        og ogVar = this.C;
        int i10 = 0;
        ohVar.d(iE, ogVar, false);
        int i11 = ogVar.f11311c;
        zg zgVar = this.f11763f;
        ohVar.b(i11, zgVar, 0L);
        i2 i2Var = zgVar.f15657b.f14424b;
        if (i2Var != null) {
            Uri uri = i2Var.f8879a;
            String str = zr0.f15760a;
            String scheme = uri.getScheme();
            if (scheme == null || !(r41.J(scheme, "rtsp") || r41.J(scheme, "rtspt"))) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (iLastIndexOf >= 0) {
                        switch (r41.i(lastPathSegment.substring(iLastIndexOf + 1))) {
                            case "ism":
                                i4 = 1;
                                break;
                            case "mpd":
                                i4 = 0;
                                break;
                            case "isml":
                                i4 = 1;
                                break;
                            case "m3u8":
                                i4 = 2;
                                break;
                            default:
                                i4 = 4;
                                break;
                        }
                        if (i4 == 4) {
                            Pattern pattern = zr0.f15762c;
                            String path = uri.getPath();
                            path.getClass();
                            matcher = pattern.matcher(path);
                            if (matcher.matches()) {
                                strGroup = matcher.group(2);
                                if (strGroup == null) {
                                    i10 = 1;
                                } else if (!strGroup.contains("format=mpd-time-csf")) {
                                    if (strGroup.contains("format=m3u8-aapl")) {
                                        i10 = 2;
                                    } else {
                                        i10 = 1;
                                    }
                                }
                            } else {
                                i10 = 4;
                            }
                        } else {
                            i10 = i4;
                        }
                    } else {
                        Pattern pattern2 = zr0.f15762c;
                        String path2 = uri.getPath();
                        path2.getClass();
                        matcher = pattern2.matcher(path2);
                        if (matcher.matches()) {
                            strGroup = matcher.group(2);
                            if (strGroup == null) {
                                i10 = 1;
                            } else if (!strGroup.contains("format=mpd-time-csf")) {
                                if (strGroup.contains("format=m3u8-aapl")) {
                                    i10 = 2;
                                } else {
                                    i10 = 1;
                                }
                            }
                        } else {
                            i10 = 4;
                        }
                    }
                } else {
                    i10 = 4;
                }
            } else {
                i10 = 3;
            }
            if (i10 == 0) {
                i10 = 3;
            } else if (i10 != 1) {
                i10 = i10 != 2 ? 1 : 4;
            } else {
                i10 = 5;
            }
        }
        builder.setStreamType(i10);
        long j = zgVar.j;
        if (j != -9223372036854775807L && !zgVar.f15664i && !zgVar.f15662g && !zgVar.b()) {
            builder.setMediaDurationMillis(zr0.t(j));
        }
        builder.setPlaybackType(true != zgVar.b() ? 1 : 2);
        this.V = true;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void h(ku1 ku1Var) {
        this.J = ku1Var;
    }

    public final void i() {
        PlaybackMetrics.Builder builder = this.G;
        if (builder != null && this.V) {
            builder.setAudioUnderrunCount(this.U);
            this.G.setVideoFramesDropped(this.S);
            this.G.setVideoFramesPlayed(this.T);
            Long l10 = (Long) this.D.get(this.F);
            this.G.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = (Long) this.E.get(this.F);
            this.G.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.G.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            this.f11759b.execute(new yo0(13, this, this.G.build()));
        }
        this.G = null;
        this.F = null;
        this.U = 0;
        this.S = 0;
        this.T = 0;
        this.N = null;
        this.O = null;
        this.P = null;
        this.V = false;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void j(sr srVar) {
        u50 u50Var = this.K;
        if (u50Var != null) {
            jy1 jy1Var = (jy1) u50Var.f13491b;
            if (jy1Var.f9568w == -1) {
                nx1 nx1Var = new nx1(jy1Var);
                nx1Var.f11044u = srVar.f12911a;
                nx1Var.f11045v = srVar.f12912b;
                this.K = new u50(25, (Object) new jy1(nx1Var), u50Var.f13492c, false);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void l(fw1 fw1Var, sz1 sz1Var) {
        vz1 vz1Var = fw1Var.f8108d;
        if (vz1Var == null) {
            return;
        }
        jy1 jy1Var = (jy1) sz1Var.f13007d;
        jy1Var.getClass();
        u50 u50Var = new u50(25, (Object) jy1Var, (Object) this.f11760c.a(fw1Var.f8106b, vz1Var), false);
        int i4 = sz1Var.f13004a;
        if (i4 != 0) {
            if (i4 == 1) {
                this.L = u50Var;
                return;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    return;
                }
                this.M = u50Var;
                return;
            }
        }
        this.K = u50Var;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x01f5 A[PHI: r6
      0x01f5: PHI (r6v36 int) = 
      (r6v22 int)
      (r6v23 int)
      (r6v26 int)
      (r6v28 int)
      (r6v29 int)
      (r6v29 int)
      (r6v30 int)
      (r6v45 int)
      (r6v46 int)
      (r6v48 int)
      (r6v50 int)
      (r6v55 int)
      (r6v56 int)
      (r6v57 int)
      (r6v58 int)
      (r6v60 int)
     binds: [B:197:0x02dc, B:210:0x0306, B:201:0x02e4, B:186:0x02b7, B:181:0x02ad, B:182:0x02af, B:152:0x0245, B:167:0x0282, B:164:0x0275, B:163:0x0273, B:162:0x0270, B:153:0x0248, B:149:0x023e, B:146:0x0237, B:143:0x0230, B:128:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0218 A[PHI: r5
      0x0218: PHI (r5v40 int) = (r5v31 int), (r5v63 int) binds: [B:208:0x0301, B:135:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:137:0x021c A[PHI: r5
      0x021c: PHI (r5v39 int) = (r5v31 int), (r5v63 int) binds: [B:208:0x0301, B:135:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x0220 A[PHI: r5
      0x0220: PHI (r5v38 int) = (r5v31 int), (r5v63 int) binds: [B:208:0x0301, B:135:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0224 A[PHI: r5
      0x0224: PHI (r5v37 int) = (r5v31 int), (r5v63 int) binds: [B:208:0x0301, B:135:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x0228 A[PHI: r5
      0x0228: PHI (r5v36 int) = (r5v31 int), (r5v63 int) binds: [B:208:0x0301, B:135:0x0215] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x0245  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:187:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x02bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:196:0x02da  */
    /* JADX WARN: Code duplicated, block: B:199:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:205:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:210:0x0306  */
    /* JADX WARN: Code duplicated, block: B:219:0x0353  */
    /* JADX WARN: Code duplicated, block: B:238:0x0383  */
    /* JADX WARN: Code duplicated, block: B:239:0x0385  */
    /* JADX WARN: Code duplicated, block: B:247:0x039b  */
    /* JADX WARN: Code duplicated, block: B:248:0x039d  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.android.gms.internal.ads.u50, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // com.google.android.gms.internal.ads.gw1
    public final void n(dw1 dw1Var, bc0 bc0Var) {
        ?? r10;
        int i4;
        int i10;
        int i11;
        boolean z2;
        pw1 pw1Var;
        boolean z8;
        jy1 jy1Var;
        int i12;
        int i13;
        int i14;
        int errorCode;
        kw1 kw1Var;
        int i15;
        int i16;
        if (((fx1) bc0Var.f6535b).f8123a.size() == 0) {
            return;
        }
        for (int i17 = 0; i17 < ((fx1) bc0Var.f6535b).f8123a.size(); i17++) {
            SparseBooleanArray sparseBooleanArray = ((fx1) bc0Var.f6535b).f8123a;
            iz.U(i17, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i17);
            fw1 fw1Var = (fw1) ((SparseArray) bc0Var.f6536c).get(iKeyAt);
            fw1Var.getClass();
            if (iKeyAt == 0) {
                mw1 mw1Var = this.f11760c;
                synchronized (mw1Var) {
                    try {
                        if (mw1Var.f10707d == null) {
                            throw null;
                        }
                        oh ohVar = mw1Var.f10708e;
                        mw1Var.f10708e = fw1Var.f8106b;
                        Iterator it = mw1Var.f10706c.values().iterator();
                        while (it.hasNext()) {
                            lw1 lw1Var = (lw1) it.next();
                            if (!lw1Var.a(ohVar, mw1Var.f10708e) || lw1Var.b(fw1Var)) {
                                it.remove();
                                if (lw1Var.f10366a.equals(mw1Var.f10709f)) {
                                    mw1Var.d(lw1Var);
                                }
                                if (lw1Var.f10370e) {
                                    mw1Var.f10707d.p(fw1Var, lw1Var.f10366a);
                                }
                            }
                        }
                        mw1Var.c(fw1Var);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else if (iKeyAt == 11) {
                mw1 mw1Var2 = this.f11760c;
                synchronized (mw1Var2) {
                    try {
                        if (mw1Var2.f10707d == null) {
                            throw null;
                        }
                        Iterator it2 = mw1Var2.f10706c.values().iterator();
                        while (it2.hasNext()) {
                            lw1 lw1Var2 = (lw1) it2.next();
                            if (lw1Var2.b(fw1Var)) {
                                it2.remove();
                                if (lw1Var2.f10366a.equals(mw1Var2.f10709f)) {
                                    mw1Var2.d(lw1Var2);
                                }
                                if (lw1Var2.f10370e) {
                                    mw1Var2.f10707d.p(fw1Var, lw1Var2.f10366a);
                                }
                            }
                        }
                        mw1Var2.c(fw1Var);
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } else {
                this.f11760c.b(fw1Var);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bc0Var.t(0)) {
            fw1 fw1Var2 = (fw1) ((SparseArray) bc0Var.f6536c).get(0);
            fw1Var2.getClass();
            if (this.G != null) {
                g(fw1Var2.f8106b, fw1Var2.f8108d);
            }
        }
        if (bc0Var.t(2) && this.G != null) {
            v61 v61Var = dw1Var.A1().f6625a;
            int size = v61Var.size();
            int i18 = 0;
            loop3: while (true) {
                if (i18 >= size) {
                    kw1Var = null;
                    break;
                }
                kn knVar = (kn) v61Var.get(i18);
                int i19 = 0;
                while (true) {
                    i16 = i18 + 1;
                    if (i19 < knVar.f9867a) {
                        if (knVar.f9871e[i19] && (kw1Var = knVar.f9868b.f9064d[i19].f9564s) != null) {
                            break loop3;
                        } else {
                            i19++;
                        }
                    }
                }
                i18 = i16;
            }
            if (kw1Var != null) {
                PlaybackMetrics.Builder builder = this.G;
                String str = zr0.f15760a;
                PlaybackMetrics.Builder builderB = nw1.b(builder);
                int i20 = 0;
                while (true) {
                    if (i20 >= kw1Var.f9944d) {
                        i15 = 1;
                        break;
                    }
                    UUID uuid = kw1Var.f9941a[i20].f9191b;
                    if (uuid.equals(lw0.f10364d)) {
                        i15 = 3;
                        break;
                    } else if (uuid.equals(lw0.f10365e)) {
                        i15 = 2;
                        break;
                    } else {
                        if (uuid.equals(lw0.f10363c)) {
                            i15 = 6;
                            break;
                        }
                        i20++;
                    }
                }
                builderB.setDrmType(i15);
            }
        }
        if (bc0Var.t(1011)) {
            this.U++;
        }
        ku1 ku1Var = this.J;
        int i21 = 9;
        if (ku1Var != null) {
            Context context = this.f11758a;
            int i22 = ku1Var.f9919a;
            if (i22 == 1001) {
                i14 = 20;
                errorCode = 0;
            } else {
                boolean z10 = ku1Var.f9921c == 1;
                int i23 = ku1Var.C;
                Throwable cause = ku1Var.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof ls1) {
                        errorCode = ((ls1) cause).f10311c;
                        i14 = 5;
                    } else if (cause instanceof ra) {
                        errorCode = 0;
                        i14 = 11;
                    } else {
                        boolean z11 = cause instanceof kr1;
                        if (z11 || (cause instanceof xt1)) {
                            if (wk0.a(context).b() == 1) {
                                i14 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    errorCode = 0;
                                    i14 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    errorCode = 0;
                                    i14 = 7;
                                } else if (z11 && ((kr1) cause).f9912b == 1) {
                                    errorCode = 0;
                                    i14 = 4;
                                } else {
                                    errorCode = 0;
                                    i14 = 8;
                                }
                            }
                        } else if (i22 == 1002) {
                            i14 = 21;
                        } else if (cause instanceof fy1) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zr0.k(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                switch (zr0.g(errorCode)) {
                                    case 6002:
                                        i14 = 24;
                                        break;
                                    case 6003:
                                        i14 = 28;
                                        break;
                                    case 6004:
                                        i14 = 25;
                                        break;
                                    case 6005:
                                        i14 = 26;
                                        break;
                                    default:
                                        i14 = 27;
                                        break;
                                }
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i14 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i14 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i14 = 29;
                            } else if (cause3 instanceof iy1) {
                                i14 = 23;
                            } else {
                                i14 = 30;
                            }
                        } else if ((cause instanceof up1) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            i14 = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? 32 : 31;
                        } else {
                            i14 = 9;
                        }
                        errorCode = 0;
                    }
                } else if (z10) {
                    i14 = 35;
                    if (i23 == 0 || i23 == 1) {
                        errorCode = 0;
                    } else {
                        if (!z10 && i23 == 3) {
                            i14 = 15;
                        } else if (!z10 && i23 == 2) {
                            i14 = 23;
                        } else if (cause instanceof wy1) {
                            errorCode = zr0.k(((wy1) cause).f14359c);
                            i14 = 13;
                        } else {
                            i14 = 14;
                            if (cause instanceof ty1) {
                                errorCode = ((ty1) cause).f13377a;
                            } else if (cause instanceof OutOfMemoryError) {
                                if (cause instanceof ix1) {
                                    i14 = 17;
                                } else if (cause instanceof jx1) {
                                    errorCode = ((jx1) cause).f9536a;
                                    i14 = 18;
                                } else if (cause instanceof MediaCodec.CryptoException) {
                                    errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                    switch (zr0.g(errorCode)) {
                                        case 6002:
                                            i14 = 24;
                                            break;
                                        case 6003:
                                            i14 = 28;
                                            break;
                                        case 6004:
                                            i14 = 25;
                                            break;
                                        case 6005:
                                            i14 = 26;
                                            break;
                                        default:
                                            i14 = 27;
                                            break;
                                    }
                                } else {
                                    i14 = 22;
                                }
                            }
                        }
                        errorCode = 0;
                    }
                } else if (!z10) {
                    if (!z10) {
                    }
                    if (cause instanceof wy1) {
                        errorCode = zr0.k(((wy1) cause).f14359c);
                        i14 = 13;
                    } else {
                        i14 = 14;
                        if (cause instanceof ty1) {
                            errorCode = ((ty1) cause).f13377a;
                        } else if (cause instanceof OutOfMemoryError) {
                            errorCode = 0;
                        } else {
                            if (cause instanceof ix1) {
                                i14 = 17;
                            } else if (cause instanceof jx1) {
                                errorCode = ((jx1) cause).f9536a;
                                i14 = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (zr0.g(errorCode)) {
                                    case 6002:
                                        i14 = 24;
                                        break;
                                    case 6003:
                                        i14 = 28;
                                        break;
                                    case 6004:
                                        i14 = 25;
                                        break;
                                    case 6005:
                                        i14 = 26;
                                        break;
                                    default:
                                        i14 = 27;
                                        break;
                                }
                            } else {
                                i14 = 22;
                            }
                            errorCode = 0;
                        }
                    }
                } else {
                    if (!z10) {
                    }
                    if (cause instanceof wy1) {
                        errorCode = zr0.k(((wy1) cause).f14359c);
                        i14 = 13;
                    } else {
                        i14 = 14;
                        if (cause instanceof ty1) {
                            errorCode = ((ty1) cause).f13377a;
                        } else if (cause instanceof OutOfMemoryError) {
                            if (cause instanceof ix1) {
                                i14 = 17;
                            } else if (cause instanceof jx1) {
                                errorCode = ((jx1) cause).f9536a;
                                i14 = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                switch (zr0.g(errorCode)) {
                                    case 6002:
                                        i14 = 24;
                                        break;
                                    case 6003:
                                        i14 = 28;
                                        break;
                                    case 6004:
                                        i14 = 25;
                                        break;
                                    case 6005:
                                        i14 = 26;
                                        break;
                                    default:
                                        i14 = 27;
                                        break;
                                }
                            } else {
                                i14 = 22;
                            }
                            errorCode = 0;
                        } else {
                            errorCode = 0;
                        }
                    }
                }
            }
            this.f11759b.execute(new cr0(i21, this, ow1.k().setTimeSinceCreatedMillis(jElapsedRealtime - this.f11762e).setErrorCode(i14).setSubErrorCode(errorCode).setException(ku1Var).build()));
            this.V = true;
            this.J = null;
        }
        if (bc0Var.t(2)) {
            bo boVarA1 = dw1Var.A1();
            boolean zA = boVarA1.a(2);
            boolean zA2 = boVarA1.a(1);
            boolean zA3 = boVarA1.a(3);
            if (zA || zA2) {
                z8 = zA3;
            } else if (zA3) {
                z8 = true;
            } else {
                r10 = 0;
                i4 = 4;
            }
            if (zA) {
                jy1Var = null;
            } else {
                jy1Var = null;
                if (!Objects.equals(this.N, null)) {
                    int i24 = this.N == null ? 1 : 0;
                    this.N = null;
                    i4 = 4;
                    f(1, jElapsedRealtime, null, i24);
                }
                if (!zA2 && !Objects.equals(this.O, jy1Var)) {
                    if (this.O == null) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    this.O = jy1Var;
                    f(0, jElapsedRealtime, jy1Var, i13);
                }
                if (!z8 && !Objects.equals(this.P, jy1Var)) {
                    if (this.P == null) {
                        i12 = 1;
                    } else {
                        i12 = 0;
                    }
                    this.P = jy1Var;
                    f(2, jElapsedRealtime, jy1Var, i12);
                }
                r10 = jy1Var;
            }
            i4 = 4;
            if (!zA2) {
                if (this.O == null) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                this.O = jy1Var;
                f(0, jElapsedRealtime, jy1Var, i13);
            }
            if (!z8) {
                if (this.P == null) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                this.P = jy1Var;
                f(2, jElapsedRealtime, jy1Var, i12);
            }
            r10 = jy1Var;
        } else {
            r10 = 0;
            i4 = 4;
        }
        if (q(this.K)) {
            jy1 jy1Var2 = (jy1) this.K.f13491b;
            if (jy1Var2.f9568w != -1) {
                if (!Objects.equals(this.N, jy1Var2)) {
                    int i25 = this.N == null ? 1 : 0;
                    this.N = jy1Var2;
                    f(1, jElapsedRealtime, jy1Var2, i25);
                }
                this.K = r10;
            }
        }
        if (q(this.L)) {
            jy1 jy1Var3 = (jy1) this.L.f13491b;
            if (!Objects.equals(this.O, jy1Var3)) {
                int i26 = this.O == null ? 1 : 0;
                this.O = jy1Var3;
                f(0, jElapsedRealtime, jy1Var3, i26);
            }
            this.L = r10;
        }
        if (q(this.M)) {
            jy1 jy1Var4 = (jy1) this.M.f13491b;
            if (!Objects.equals(this.P, jy1Var4)) {
                int i27 = this.P == null ? 1 : 0;
                this.P = jy1Var4;
                f(2, jElapsedRealtime, jy1Var4, i27);
            }
            this.M = r10;
        }
        switch (wk0.a(this.f11758a).b()) {
            case 0:
                i10 = 0;
                break;
            case 1:
                i10 = 9;
                break;
            case 2:
                i10 = 2;
                break;
            case 3:
                i10 = i4;
                break;
            case 4:
                i10 = 5;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
            case 8:
            default:
                i10 = 1;
                break;
            case 7:
                i10 = 3;
                break;
            case 9:
                i10 = 8;
                break;
            case 10:
                i10 = 7;
                break;
        }
        if (i10 != this.I) {
            this.I = i10;
            NetworkEvent networkEventBuild = ow1.h().setNetworkType(i10).setTimeSinceCreatedMillis(jElapsedRealtime - this.f11762e).build();
            i11 = 7;
            this.f11759b.execute(new cr0(i11, this, networkEventBuild));
        } else {
            i11 = 7;
        }
        if (dw1Var.d1() != 2) {
            z2 = false;
            this.Q = false;
        } else {
            z2 = false;
        }
        dw1Var.f7445c.b();
        wu1 wu1Var = dw1Var.f7444b;
        wu1Var.Q1();
        if (wu1Var.f14324s0.f13344f == null) {
            this.R = z2;
        } else if (bc0Var.t(10)) {
            this.R = true;
        }
        int iD1 = dw1Var.d1();
        int i28 = 12;
        if (this.Q) {
            i21 = 5;
        } else if (this.R) {
            i21 = 13;
        } else if (iD1 == i4) {
            i21 = 11;
        } else if (iD1 == 2) {
            int i29 = this.H;
            if (i29 == 0 || i29 == 2 || i29 == 12) {
                i21 = 2;
            } else if (dw1Var.k1()) {
                i21 = dw1Var.f1() != 0 ? 10 : 6;
            } else {
                i21 = i11;
            }
        } else if (iD1 != 3) {
            i21 = (iD1 != 1 || this.H == 0) ? this.H : 12;
        } else if (!dw1Var.k1()) {
            i21 = i4;
        } else if (dw1Var.f1() == 0) {
            i21 = 3;
        }
        if (this.H != i21) {
            this.H = i21;
            this.V = true;
            this.f11759b.execute(new yo0(i28, this, ow1.p().setState(this.H).setTimeSinceCreatedMillis(jElapsedRealtime - this.f11762e).build()));
        }
        if (bc0Var.t(1028)) {
            mw1 mw1Var3 = this.f11760c;
            fw1 fw1Var3 = (fw1) ((SparseArray) bc0Var.f6536c).get(1028);
            fw1Var3.getClass();
            synchronized (mw1Var3) {
                try {
                    String str2 = mw1Var3.f10709f;
                    if (str2 != null) {
                        lw1 lw1Var3 = (lw1) mw1Var3.f10706c.get(str2);
                        if (lw1Var3 == null) {
                            throw r10;
                        }
                        mw1Var3.d(lw1Var3);
                    }
                    Iterator it3 = mw1Var3.f10706c.values().iterator();
                    while (it3.hasNext()) {
                        lw1 lw1Var4 = (lw1) it3.next();
                        it3.remove();
                        if (lw1Var4.f10370e && (pw1Var = mw1Var3.f10707d) != null) {
                            pw1Var.p(fw1Var3, lw1Var4.f10366a);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    public final void p(fw1 fw1Var, String str) {
        vz1 vz1Var = fw1Var.f8108d;
        if ((vz1Var == null || !vz1Var.b()) && str.equals(this.F)) {
            i();
        }
        this.D.remove(str);
        this.E.remove(str);
    }

    public final boolean q(u50 u50Var) {
        String str;
        if (u50Var == null) {
            return false;
        }
        mw1 mw1Var = this.f11760c;
        String str2 = (String) u50Var.f13492c;
        synchronized (mw1Var) {
            str = mw1Var.f10709f;
        }
        return str2.equals(str);
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void o(IOException iOException) {
    }
}

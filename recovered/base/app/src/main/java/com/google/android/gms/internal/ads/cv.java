package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.core.device.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv implements j51, f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7014a;

    public /* synthetic */ cv(Context context) {
        this.f7014a = context;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0130  */
    public ry1 a(n8 n8Var) throws Exception {
        String str;
        MediaCodec mediaCodecCreateByCodecName;
        int i4;
        sy1 ny1Var;
        Context context;
        int i10 = Build.VERSION.SDK_INT;
        ky1 ky1Var = null;
        mediaCodec = null;
        MediaCodec mediaCodec = null;
        ky1Var = null;
        int i11 = 0;
        if (i10 < 31 && ((context = this.f7014a) == null || i10 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            try {
                uy1 uy1Var = (uy1) n8Var.f10801b;
                String str2 = uy1Var.f13711a;
                Trace.beginSection("createCodec:".concat(str2));
                MediaCodec mediaCodecCreateByCodecName2 = MediaCodec.createByCodecName(str2);
                Trace.endSection();
                try {
                    Trace.beginSection("configureCodec");
                    Surface surface = (Surface) n8Var.f10804e;
                    if (surface == null && uy1Var.f13718h && i10 >= 35) {
                        i11 = 8;
                    }
                    mediaCodecCreateByCodecName2.configure((MediaFormat) n8Var.f10802c, surface, (MediaCrypto) null, i11);
                    Trace.endSection();
                    Trace.beginSection("startCodec");
                    mediaCodecCreateByCodecName2.start();
                    Trace.endSection();
                    return new u50(mediaCodecCreateByCodecName2, (u50) n8Var.f10805f);
                } catch (IOException e10) {
                    e = e10;
                    mediaCodec = mediaCodecCreateByCodecName2;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e11) {
                    e = e11;
                    mediaCodec = mediaCodecCreateByCodecName2;
                    if (mediaCodec != null) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (RuntimeException e13) {
                e = e13;
            }
        } else {
            int iF = ea.f(((jy1) n8Var.f10803d).f9560o);
            switch (iF) {
                case -2:
                    str = "none";
                    break;
                case -1:
                    str = "unknown";
                    break;
                case 0:
                    str = BuildConfig.FLAVOR;
                    break;
                case 1:
                    str = MimeTypes.BASE_TYPE_AUDIO;
                    break;
                case 2:
                    str = MimeTypes.BASE_TYPE_VIDEO;
                    break;
                case 3:
                    str = "text";
                    break;
                case 4:
                    str = "image";
                    break;
                case 5:
                    str = "metadata";
                    break;
                default:
                    str = "camera motion";
                    break;
            }
            yv0.y("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(str));
            uy1 uy1Var2 = (uy1) n8Var.f10801b;
            String str3 = uy1Var2.f13711a;
            try {
                StringBuilder sb2 = new StringBuilder(str3.length() + 12);
                sb2.append("createCodec:");
                sb2.append(str3);
                Trace.beginSection(sb2.toString());
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str3);
                try {
                    if (i10 >= 36) {
                        ny1Var = new fl0(mediaCodecCreateByCodecName, 22);
                        i4 = 4;
                    } else {
                        i4 = 0;
                        ny1Var = new ny1(mediaCodecCreateByCodecName, new HandlerThread(ky1.g(iF, "ExoPlayer:MediaCodecQueueingThread:")), new dc0());
                    }
                    ky1 ky1Var2 = new ky1(mediaCodecCreateByCodecName, new HandlerThread(ky1.g(iF, "ExoPlayer:MediaCodecAsyncAdapter:")), ny1Var, (u50) n8Var.f10805f);
                    try {
                        Trace.endSection();
                        Surface surface2 = (Surface) n8Var.f10804e;
                        if (surface2 == null && uy1Var2.f13718h && i10 >= 35) {
                            i4 |= 8;
                        }
                        ky1Var2.f((MediaFormat) n8Var.f10802c, surface2, i4);
                        return ky1Var2;
                    } catch (Exception e14) {
                        e = e14;
                        ky1Var = ky1Var2;
                        if (ky1Var != null) {
                            ky1Var.zzl();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            } catch (Exception e16) {
                e = e16;
                mediaCodecCreateByCodecName = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        return iz.f(this.f7014a);
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((u70) obj).b(this.f7014a);
    }
}

package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f7480a = new HashMap();

    /* JADX WARN: Code duplicated, block: B:102:0x018b A[Catch: all -> 0x0059, Exception -> 0x0153, TRY_LEAVE, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[EDGE_INSN: B:44:0x00a8->B:68:0x0100 BREAK  A[LOOP:1: B:29:0x0071->B:33:0x007f]] */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0155 A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x015b  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0168 A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x016c A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x017c A[Catch: all -> 0x0059, Exception -> 0x0153, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0009, B:8:0x001a, B:15:0x002f, B:17:0x0041, B:19:0x0049, B:26:0x005f, B:28:0x0069, B:30:0x0073, B:69:0x0102, B:76:0x0126, B:84:0x0146, B:86:0x014e, B:93:0x015f, B:95:0x0168, B:102:0x018b, B:96:0x016c, B:98:0x017c, B:100:0x0184, B:89:0x0155, B:104:0x0193, B:105:0x01c1, B:33:0x007f, B:34:0x0082, B:36:0x008b, B:39:0x0097, B:41:0x009f, B:46:0x00ad, B:48:0x00b5, B:50:0x00bd, B:53:0x00c8, B:55:0x00d0, B:58:0x00db, B:60:0x00e3, B:63:0x00ee, B:65:0x00f6, B:110:0x01d4, B:111:0x01d7, B:113:0x01df, B:114:0x01e9, B:116:0x01ef, B:118:0x01f7, B:120:0x0208, B:121:0x0211, B:124:0x021a, B:125:0x0221), top: B:130:0x0009, inners: #0 }] */
    public static synchronized List a(String str, boolean z2, boolean z8) {
        String str2;
        MediaCodecInfo[] mediaCodecInfoArr;
        boolean zIsFeatureSupported;
        boolean z10;
        boolean z11;
        int i4;
        int i10;
        int i11;
        boolean zIsHardwareAccelerated;
        String strI;
        try {
            zy1 zy1Var = new zy1(str, z2, z8);
            HashMap map = f7480a;
            List list = (List) map.get(zy1Var);
            if (list != null) {
                return list;
            }
            int i12 = (z2 || z8 || str.equals("video/mv-hevc")) ? 1 : 0;
            try {
                ArrayList arrayList = new ArrayList();
                MediaCodecInfo[] codecInfos = new MediaCodecList(i12).getCodecInfos();
                int length = codecInfos.length;
                int i13 = 0;
                while (i13 < length) {
                    MediaCodecInfo mediaCodecInfo = codecInfos[i13];
                    if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias()) {
                        String name = mediaCodecInfo.getName();
                        if (mediaCodecInfo.isEncoder()) {
                            mediaCodecInfoArr = codecInfos;
                            i4 = length;
                            i11 = i13;
                        } else {
                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                            int length2 = supportedTypes.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length2) {
                                    if (!str.equals("video/dolby-vision")) {
                                        if (!str.equals("video/mv-hevc")) {
                                            if (!str.equals("audio/alac") || !"OMX.lge.alac.decoder".equals(name)) {
                                                if (!str.equals("audio/flac") || !"OMX.lge.flac.decoder".equals(name)) {
                                                    if (!str.equals("audio/ac3") || !"OMX.lge.ac3.decoder".equals(name)) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = "audio/lg-ac3";
                                                    break;
                                                }
                                                str2 = "audio/x-lg-flac";
                                                break;
                                            }
                                            str2 = "audio/x-lg-alac";
                                            break;
                                        }
                                        if (!"c2.qti.mvhevc.decoder".equals(name) && !"c2.qti.mvhevc.decoder.secure".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/x-mvhevc";
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if (!"OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/dv_hevc";
                                        break;
                                    }
                                    str2 = "video/hevcdv";
                                    break;
                                }
                                int i15 = i14;
                                str2 = supportedTypes[i15];
                                if (str2.equalsIgnoreCase(str)) {
                                    break;
                                }
                                i14 = i15 + 1;
                            }
                            if (str2 != null) {
                                try {
                                    MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str2);
                                    boolean zIsFeatureSupported2 = capabilitiesForType.isFeatureSupported("tunneled-playback");
                                    mediaCodecInfoArr = codecInfos;
                                    boolean zIsFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                                    if (zy1Var.f15866c) {
                                        if (zIsFeatureSupported2) {
                                            zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                            boolean zIsFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                                            z10 = zy1Var.f15865b;
                                            if (z10) {
                                                if (!z10) {
                                                    z11 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z11 = true;
                                                }
                                                i4 = length;
                                                i10 = Build.VERSION.SDK_INT;
                                                i11 = i13;
                                                if (i10 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                                } else if (e(mediaCodecInfo, str)) {
                                                    zIsHardwareAccelerated = false;
                                                } else {
                                                    zIsHardwareAccelerated = true;
                                                }
                                                e(mediaCodecInfo, str);
                                                if (i10 >= 29) {
                                                    mediaCodecInfo.isVendor();
                                                } else {
                                                    strI = r41.i(mediaCodecInfo.getName());
                                                    if (!strI.startsWith("omx.google.")) {
                                                        strI.startsWith("c2.google.");
                                                    }
                                                }
                                                if (z10 == z11) {
                                                    arrayList.add(uy1.a(name, str, str2, capabilitiesForType, zIsHardwareAccelerated));
                                                }
                                            } else {
                                                if (!z10) {
                                                    z11 = zIsFeatureSupported;
                                                } else if (zIsFeatureSupported) {
                                                    z11 = true;
                                                }
                                                i4 = length;
                                                i10 = Build.VERSION.SDK_INT;
                                                i11 = i13;
                                                if (i10 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                                } else if (e(mediaCodecInfo, str)) {
                                                    zIsHardwareAccelerated = true;
                                                } else {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                e(mediaCodecInfo, str);
                                                if (i10 >= 29) {
                                                    mediaCodecInfo.isVendor();
                                                } else {
                                                    strI = r41.i(mediaCodecInfo.getName());
                                                    if (!strI.startsWith("omx.google.")) {
                                                        strI.startsWith("c2.google.");
                                                    }
                                                }
                                                if (z10 == z11) {
                                                    arrayList.add(uy1.a(name, str, str2, capabilitiesForType, zIsHardwareAccelerated));
                                                }
                                            }
                                        }
                                    } else if (!zIsFeatureRequired) {
                                        zIsFeatureSupported = capabilitiesForType.isFeatureSupported("secure-playback");
                                        boolean zIsFeatureRequired3 = capabilitiesForType.isFeatureRequired("secure-playback");
                                        z10 = zy1Var.f15865b;
                                        if (z10 || !zIsFeatureRequired3) {
                                            if (!z10) {
                                                z11 = zIsFeatureSupported;
                                            } else if (zIsFeatureSupported) {
                                                z11 = true;
                                            }
                                            i4 = length;
                                            i10 = Build.VERSION.SDK_INT;
                                            i11 = i13;
                                            if (i10 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                            } else if (e(mediaCodecInfo, str)) {
                                                zIsHardwareAccelerated = true;
                                            } else {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfo, str);
                                            if (i10 >= 29) {
                                                mediaCodecInfo.isVendor();
                                            } else {
                                                strI = r41.i(mediaCodecInfo.getName());
                                                if (!strI.startsWith("omx.google.") && !strI.startsWith("c2.android.")) {
                                                    strI.startsWith("c2.google.");
                                                }
                                            }
                                            if (z10 == z11) {
                                                arrayList.add(uy1.a(name, str, str2, capabilitiesForType, zIsHardwareAccelerated));
                                            }
                                        }
                                    }
                                } catch (Exception e10) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 24 + str2.length() + 1);
                                    sb2.append("Failed to query codec ");
                                    sb2.append(name);
                                    sb2.append(" (");
                                    sb2.append(str2);
                                    sb2.append(")");
                                    yv0.H("MediaCodecUtil", sb2.toString());
                                    throw e10;
                                }
                            } else {
                                mediaCodecInfoArr = codecInfos;
                            }
                            i4 = length;
                            i11 = i13;
                        }
                    } else {
                        mediaCodecInfoArr = codecInfos;
                        i4 = length;
                        i11 = i13;
                    }
                    i13 = i11 + 1;
                    codecInfos = mediaCodecInfoArr;
                    length = i4;
                }
                if (z2) {
                    arrayList.isEmpty();
                }
                if ("audio/raw".equals(str)) {
                    Collections.sort(arrayList, new bz1(qx1.f12191f));
                }
                if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((uy1) arrayList.get(0)).f13711a)) {
                    arrayList.add((uy1) arrayList.remove(0));
                }
                v61 v61VarN = v61.n(arrayList);
                map.put(zy1Var, v61VarN);
                return v61VarN;
            } catch (Exception e11) {
                throw new az1("Failed to query underlying media codecs", e11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static r71 b(qx1 qx1Var, jy1 jy1Var, boolean z2, boolean z8) {
        Iterable iterableA;
        String str = jy1Var.f9560o;
        qx1Var.getClass();
        List listA = a(str, z2, z8);
        String strD = d(jy1Var);
        if (strD == null) {
            iterableA = r71.f12346e;
        } else {
            qx1Var.getClass();
            iterableA = a(strD, z2, z8);
        }
        s61 s61Var = v61.f13811b;
        r61 r61Var = new r61(4);
        r61Var.b(listA);
        r61Var.b(iterableA);
        return r61Var.f();
    }

    public static MediaCodecInfo.CodecProfileLevel c(int i4, int i10) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i4;
        codecProfileLevel.level = i10;
        return codecProfileLevel;
    }

    public static String d(jy1 jy1Var) {
        va0 va0VarD;
        boolean z2;
        String str = jy1Var.f9560o;
        if ("audio/eac3-joc".equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return "audio/eac3";
        }
        if ("audio/vnd.dts.hd".equals(str) || "audio/vnd.dts.uhd;profile=p2".equals(str)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(str) && (va0VarD = eb0.d(jy1Var)) != null && (z2 = va0VarD.f13835b)) {
            iz.N(z2);
            int i4 = va0VarD.f13834a;
            if (i4 == 16 || i4 == 256) {
                return MimeTypes.VIDEO_H265;
            }
            if (i4 == 512) {
                return MimeTypes.VIDEO_H264;
            }
            if (i4 == 1024) {
                bm1 bm1Var = jy1Var.F;
                if (bm1Var != null && bm1Var.f6599c == 6 && bm1Var.f6598b == 1) {
                    return null;
                }
                return MimeTypes.VIDEO_AV1;
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return MimeTypes.VIDEO_H265;
        }
        return null;
    }

    public static boolean e(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (ea.a(str)) {
            return true;
        }
        String strI = r41.i(mediaCodecInfo.getName());
        if (strI.startsWith("arc.")) {
            return false;
        }
        if (strI.startsWith("omx.google.") || strI.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strI.startsWith("omx.sec.") && strI.contains(".sw.")) || strI.equals("omx.qcom.video.decoder.hevcswvdec") || strI.startsWith("c2.android.") || strI.startsWith("c2.google.")) {
            return true;
        }
        return (strI.startsWith("omx.") || strI.startsWith("c2.")) ? false : true;
    }
}

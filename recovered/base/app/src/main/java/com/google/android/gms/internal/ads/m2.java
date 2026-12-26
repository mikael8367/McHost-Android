package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m2 implements s2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f10437c = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oa0 f10438d = new oa0(bc1.F);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oa0 f10439e = new oa0(bc1.E);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r71 f10440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc1 f10441b = new bc1(17);

    public final void a(int i4, ArrayList arrayList) {
        bc1 bc1Var = this.f10441b;
        switch (i4) {
            case 0:
                arrayList.add(new z8());
                break;
            case 1:
                arrayList.add(new b9());
                break;
            case 2:
                arrayList.add(new c9());
                break;
            case 3:
                arrayList.add(new o3());
                break;
            case 4:
                p2 p2VarX = f10438d.x(0);
                if (p2VarX == null) {
                    arrayList.add(new c4());
                } else {
                    arrayList.add(p2VarX);
                }
                break;
            case 5:
                arrayList.add(new e4());
                break;
            case 6:
                arrayList.add(new s5(new m5(), 0, bc1Var));
                break;
            case 7:
                arrayList.add(new w5());
                break;
            case 8:
                arrayList.add(new o6(bc1Var, 704, r71.f12346e));
                arrayList.add(new s6(bc1Var, 160));
                break;
            case 9:
                arrayList.add(new e7());
                break;
            case 10:
                arrayList.add(new z9());
                break;
            case 11:
                if (this.f10440a == null) {
                    s61 s61Var = v61.f13811b;
                    this.f10440a = r71.f12346e;
                }
                xq0 xq0Var = new xq0();
                r71 r71Var = this.f10440a;
                e9 e9Var = new e9();
                e9Var.f7592a = r71Var;
                arrayList.add(new da(bc1Var, xq0Var, e9Var));
                break;
            case 12:
                la laVar = new la();
                laVar.f10077c = 0;
                laVar.f10078d = -1L;
                laVar.f10080f = -1;
                laVar.f10081g = -1L;
                arrayList.add(laVar);
                break;
            case 14:
                arrayList.add(new j4(1));
                break;
            case 15:
                p2 p2VarX2 = f10439e.x(new Object[0]);
                if (p2VarX2 != null) {
                    arrayList.add(p2VarX2);
                }
                break;
            case 16:
                arrayList.add(new r3(bc1Var));
                break;
            case 17:
                arrayList.add(new z3(1));
                break;
            case 18:
                arrayList.add(new y3(1));
                break;
            case 19:
                arrayList.add(new z3(0));
                break;
            case 20:
                arrayList.add(new j4(0));
                break;
            case 21:
                arrayList.add(new y3(0));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d6 A[PHI: r18
      0x01d6: PHI (r18v2 int) = (r18v0 int), (r18v1 int), (r18v1 int) binds: [B:125:0x01d4, B:128:0x01e2, B:131:0x01ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.s2
    public final synchronized p2[] d(Uri uri, Map map) {
        ArrayList arrayList;
        int i4;
        try {
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = null;
            if (list != null && !list.isEmpty()) {
                str = (String) list.get(0);
            }
            int i10 = 6;
            int i11 = 1;
            if (str != null) {
                String strH = ea.h(str);
                switch (strH.hashCode()) {
                    case -2123537834:
                        if (strH.equals("audio/eac3-joc")) {
                            i4 = 0;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1662384011:
                        if (strH.equals("video/mp2p")) {
                            i4 = 10;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1662384007:
                        if (strH.equals("video/mp2t")) {
                            i4 = 11;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1662095187:
                        if (strH.equals(MimeTypes.VIDEO_WEBM)) {
                            i4 = 6;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1606874997:
                        if (strH.equals("audio/amr-wb")) {
                            i4 = 3;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1487656890:
                        if (strH.equals("image/avif")) {
                            i4 = 21;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1487464693:
                        if (strH.equals("image/heic")) {
                            i4 = 20;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1487464690:
                        if (strH.equals("image/heif")) {
                            i4 = 20;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1487394660:
                        if (strH.equals("image/jpeg")) {
                            i4 = 14;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1487018032:
                        if (strH.equals("image/webp")) {
                            i4 = 18;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1248337486:
                        if (strH.equals("application/mp4")) {
                            i4 = 8;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1079884372:
                        if (strH.equals("video/x-msvideo")) {
                            i4 = 16;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -1004728940:
                        if (strH.equals("text/vtt")) {
                            i4 = 13;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -879272239:
                        if (strH.equals("image/bmp")) {
                            i4 = 19;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -879258763:
                        if (strH.equals("image/png")) {
                            i4 = 17;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -387023398:
                        if (strH.equals("audio/x-matroska")) {
                            i4 = 6;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case -43467528:
                        if (strH.equals("application/webm")) {
                            i4 = 6;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 13915911:
                        if (strH.equals("video/x-flv")) {
                            i4 = 5;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187078296:
                        if (strH.equals("audio/ac3")) {
                            i4 = 0;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187078297:
                        if (strH.equals("audio/ac4")) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187078669:
                        if (strH.equals("audio/amr")) {
                            i4 = 3;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187090232:
                        if (strH.equals("audio/mp4")) {
                            i4 = 8;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187091926:
                        if (strH.equals("audio/ogg")) {
                            i4 = 9;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 187099443:
                        if (strH.equals("audio/wav")) {
                            i4 = 12;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1331848029:
                        if (strH.equals("video/mp4")) {
                            i4 = 8;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1503095341:
                        if (strH.equals("audio/3gpp")) {
                            i4 = 3;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1504578661:
                        if (strH.equals("audio/eac3")) {
                            i4 = 0;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1504619009:
                        if (strH.equals("audio/flac")) {
                            i4 = 4;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1504824762:
                        if (strH.equals("audio/midi")) {
                            i4 = 15;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1504831518:
                        if (strH.equals("audio/mpeg")) {
                            i4 = 7;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 1505118770:
                        if (strH.equals("audio/webm")) {
                            i4 = 6;
                        } else {
                            i4 = -1;
                        }
                        break;
                    case 2039520277:
                        if (strH.equals("video/x-matroska")) {
                            i4 = 6;
                        } else {
                            i4 = -1;
                        }
                        break;
                    default:
                        i4 = -1;
                        break;
                }
            } else {
                i4 = -1;
            }
            if (i4 != -1) {
                a(i4, arrayList);
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                i10 = -1;
            } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                i10 = 0;
            } else if (lastPathSegment.endsWith(".ac4")) {
                i10 = i11;
            } else {
                i11 = 2;
                if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                    i10 = i11;
                } else if (lastPathSegment.endsWith(".amr")) {
                    i10 = 3;
                } else if (lastPathSegment.endsWith(".flac")) {
                    i10 = 4;
                } else if (lastPathSegment.endsWith(".flv")) {
                    i10 = 5;
                } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                    i10 = 15;
                } else if (!lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) && !lastPathSegment.endsWith(".webm")) {
                    if (lastPathSegment.endsWith(".mp3")) {
                        i10 = 7;
                    } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                        i10 = 8;
                    } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                        i10 = 9;
                    } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                        i10 = 10;
                    } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                        i10 = 11;
                    } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                        i10 = 12;
                    } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                        i10 = 13;
                    } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                        i10 = 14;
                    } else if (lastPathSegment.endsWith(".avi")) {
                        i10 = 16;
                    } else if (lastPathSegment.endsWith(".png")) {
                        i10 = 17;
                    } else if (lastPathSegment.endsWith(".webp")) {
                        i10 = 18;
                    } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                        i10 = 19;
                    } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                        i10 = 20;
                    } else if (lastPathSegment.endsWith(".avif")) {
                        i10 = 21;
                    } else {
                        i10 = -1;
                    }
                }
            }
            if (i10 != -1 && i10 != i4) {
                a(i10, arrayList);
            }
            int[] iArr = f10437c;
            for (int i12 = 0; i12 < 21; i12++) {
                int i13 = iArr[i12];
                if (i13 != i4 && i13 != i10) {
                    a(i13, arrayList);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (p2[]) arrayList.toArray(new p2[0]);
    }

    @Override // com.google.android.gms.internal.ads.s2
    /* JADX INFO: renamed from: zza */
    public final synchronized p2[] mo40zza() {
        return d(Uri.EMPTY, new HashMap());
    }
}

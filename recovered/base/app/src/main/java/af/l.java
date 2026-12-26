package af;

import android.content.Context;
import cf.be;
import cf.hj;
import cf.n5;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.ads.metadata.MediationMetaData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f658a;

    public /* synthetic */ l(int i4) {
        this.f658a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:262:0x0599  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        String str;
        Object objI;
        String str2;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object obj2 = null;
        switch (this.f658a) {
            case 0:
                Byte b10 = (Byte) obj;
                b10.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b10}, 1));
            case 1:
                File it = (File) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return Boolean.valueOf(it.isFile());
            case 2:
                k it2 = (k) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return new vf.g(it2.f636a, Long.valueOf(it2.f637b / ((long) 60000)));
            case 3:
                return Boolean.valueOf(((File) obj).isFile());
            case 4:
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_7fff36cec6);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Local overworld map. Drag to pan, pinch to zoom, or hold to mark a place.";
                    }
                    break;
                } else {
                    str = "Local overworld map. Drag to pan, pinch to zoom, or hold to mark a place.";
                }
                y1.s.d(semantics, str);
                return vf.r.f34459a;
            case 5:
                f1.d Canvas = (f1.d) obj;
                kotlin.jvm.internal.m.f(Canvas, "$this$Canvas");
                long jE0 = Canvas.e0();
                float fW = Canvas.W(9);
                long j = d1.u.f19344b;
                float f10 = 4;
                Canvas.C(d1.u.c(0.8f, j), d9.a.a(c1.c.d(jE0) - fW, c1.c.e(jE0)), d9.a.a(c1.c.d(jE0) + fW, c1.c.e(jE0)), Canvas.W(f10), (496 & 16) != 0 ? 0 : 1);
                Canvas.C(d1.u.c(0.8f, j), d9.a.a(c1.c.d(jE0), c1.c.e(jE0) - fW), d9.a.a(c1.c.d(jE0), c1.c.e(jE0) + fW), Canvas.W(f10), (496 & 16) != 0 ? 0 : 1);
                long j10 = d1.u.f19345c;
                float f11 = 2;
                Canvas.C(j10, d9.a.a(c1.c.d(jE0) - fW, c1.c.e(jE0)), d9.a.a(c1.c.d(jE0) + fW, c1.c.e(jE0)), Canvas.W(f11), (496 & 16) != 0 ? 0 : 1);
                Canvas.C(j10, d9.a.a(c1.c.d(jE0), c1.c.e(jE0) - fW), d9.a.a(c1.c.d(jE0), c1.c.e(jE0) + fW), Canvas.W(f11), (496 & 16) != 0 ? 0 : 1);
                return vf.r.f34459a;
            case 6:
                o3 it3 = (o3) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                return it3.f731a;
            case 7:
                a3 it4 = (a3) obj;
                kotlin.jvm.internal.m.f(it4, "it");
                return "grave-" + it4.f415a;
            case 8:
                c3 it5 = (c3) obj;
                kotlin.jvm.internal.m.f(it5, "it");
                return it5.f484a;
            case 9:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 10:
                g5.c cVarJ0 = ((g5.a) obj).j0("SELECT * FROM map_sources");
                try {
                    int iM = pj.m(cVarJ0, "id");
                    int iM2 = pj.m(cVarJ0, MediationMetaData.KEY_NAME);
                    int iM3 = pj.m(cVarJ0, "enabled");
                    int iM4 = pj.m(cVarJ0, "dimension");
                    int iM5 = pj.m(cVarJ0, "bridgeVersion");
                    int iM6 = pj.m(cVarJ0, "bridgeState");
                    int iM7 = pj.m(cVarJ0, "centerX");
                    int iM8 = pj.m(cVarJ0, "centerZ");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.c0()) {
                        arrayList.add(new p3(cVarJ0.isNull(iM) ? obj2 : cVarJ0.S(iM), cVarJ0.isNull(iM2) ? obj2 : cVarJ0.S(iM2), ((int) cVarJ0.getLong(iM3)) != 0, cVarJ0.isNull(iM4) ? null : cVarJ0.S(iM4), cVarJ0.isNull(iM5) ? null : cVarJ0.S(iM5), cVarJ0.isNull(iM6) ? null : cVarJ0.S(iM6), cVarJ0.getDouble(iM7), cVarJ0.getDouble(iM8)));
                        obj2 = null;
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            case 11:
                g5.c it6 = (g5.c) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                return Boolean.valueOf(it6.c0());
            case 12:
                g5.c statement = (g5.c) obj;
                kotlin.jvm.internal.m.f(statement, "statement");
                xf.g gVar = new xf.g();
                while (statement.c0()) {
                    gVar.add(Integer.valueOf((int) statement.getLong(0)));
                }
                return hj.c(gVar);
            case 13:
                sg.g it7 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                return l.c.n(new StringBuilder(), (String) ((sg.f) it7.a()).get(1), "<redacted>");
            case 14:
                bf.g2 it8 = (bf.g2) obj;
                kotlin.jvm.internal.m.f(it8, "it");
                int iOrdinal = it8.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        Context context2 = qf.c.f30553c;
                        if (context2 != null) {
                            try {
                                objI3 = context2.getString(R.string.t_8f1e7c92cd);
                            } catch (Throwable th3) {
                                objI3 = n5.i(th3);
                            }
                            String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                            if (str3 != null) {
                                return str3;
                            }
                        }
                        str2 = "Stop server";
                    } else if (iOrdinal == 2) {
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI4 = context3.getString(R.string.t_8bf26d7cde);
                            } catch (Throwable th4) {
                                objI4 = n5.i(th4);
                            }
                            String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                            if (str4 != null) {
                                return str4;
                            }
                        }
                        str2 = "Restart server";
                    } else {
                        if (iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                throw new bb.m(false);
                            }
                            Context context4 = qf.c.f30553c;
                            if (context4 != null) {
                                try {
                                    objI6 = context4.getString(R.string.t_458bd873e1);
                                } catch (Throwable th5) {
                                    objI6 = n5.i(th5);
                                }
                                String str5 = (String) (objI6 instanceof vf.h ? null : objI6);
                                if (str5 != null) {
                                    return str5;
                                }
                                break;
                            }
                            return "Send console commands";
                        }
                        Context context5 = qf.c.f30553c;
                        if (context5 != null) {
                            try {
                                objI5 = context5.getString(R.string.t_4256fdb964);
                            } catch (Throwable th6) {
                                objI5 = n5.i(th6);
                            }
                            String str6 = (String) (objI5 instanceof vf.h ? null : objI5);
                            if (str6 != null) {
                                return str6;
                            }
                        }
                        str2 = "View console";
                    }
                    break;
                } else {
                    Context context6 = qf.c.f30553c;
                    if (context6 != null) {
                        try {
                            objI2 = context6.getString(R.string.t_201c97dfd5);
                        } catch (Throwable th7) {
                            objI2 = n5.i(th7);
                        }
                        String str7 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str7 != null) {
                            return str7;
                        }
                    }
                    str2 = "Start server";
                    break;
                }
                return str2;
            case 15:
                g5.c cVarJ1 = ((g5.a) obj).j0("SELECT * FROM remote_bindings");
                try {
                    int iM9 = pj.m(cVarJ1, "localId");
                    int iM10 = pj.m(cVarJ1, "remoteId");
                    int iM11 = pj.m(cVarJ1, "owner");
                    int iM12 = pj.m(cVarJ1, "enabled");
                    int iM13 = pj.m(cVarJ1, "generation");
                    int iM14 = pj.m(cVarJ1, "deleted");
                    ArrayList arrayList2 = new ArrayList();
                    while (cVarJ1.c0()) {
                        arrayList2.add(new bf.r0(cVarJ1.isNull(iM9) ? null : cVarJ1.S(iM9), cVarJ1.isNull(iM10) ? null : cVarJ1.S(iM10), cVarJ1.isNull(iM11) ? null : cVarJ1.S(iM11), ((int) cVarJ1.getLong(iM12)) != 0, cVarJ1.getLong(iM13), ((int) cVarJ1.getLong(iM14)) != 0));
                        break;
                    }
                    return arrayList2;
                } finally {
                    cVarJ1.close();
                }
            case 16:
                g5.c cVarJ2 = ((g5.a) obj).j0("SELECT * FROM remote_bindings");
                try {
                    int iM15 = pj.m(cVarJ2, "localId");
                    int iM16 = pj.m(cVarJ2, "remoteId");
                    int iM17 = pj.m(cVarJ2, "owner");
                    int iM18 = pj.m(cVarJ2, "enabled");
                    int iM19 = pj.m(cVarJ2, "generation");
                    int iM20 = pj.m(cVarJ2, "deleted");
                    ArrayList arrayList3 = new ArrayList();
                    while (cVarJ2.c0()) {
                        arrayList3.add(new bf.r0(cVarJ2.isNull(iM15) ? null : cVarJ2.S(iM15), cVarJ2.isNull(iM16) ? null : cVarJ2.S(iM16), cVarJ2.isNull(iM17) ? null : cVarJ2.S(iM17), ((int) cVarJ2.getLong(iM18)) != 0, cVarJ2.getLong(iM19), ((int) cVarJ2.getLong(iM20)) != 0));
                        break;
                    }
                    return arrayList3;
                } finally {
                    cVarJ2.close();
                }
            case 17:
                xe.g it9 = (xe.g) obj;
                kotlin.jvm.internal.m.f(it9, "it");
                return "local:" + it9.f35954a;
            case 18:
                bf.g3 it10 = (bf.g3) obj;
                kotlin.jvm.internal.m.f(it10, "it");
                return it10.f2455a;
            case 19:
                bf.c1 it11 = (bf.c1) obj;
                kotlin.jvm.internal.m.f(it11, "it");
                return it11.f2363a;
            case 20:
                bf.d it12 = (bf.d) obj;
                kotlin.jvm.internal.m.f(it12, "it");
                return it12.f2389a;
            case 21:
                File it13 = (File) obj;
                kotlin.jvm.internal.m.f(it13, "it");
                return Boolean.valueOf(it13.isFile());
            case 22:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 23:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 24:
                sg.g it14 = (sg.g) obj;
                kotlin.jvm.internal.m.f(it14, "it");
                return it14.c();
            case 25:
                String line = (String) obj;
                kotlin.jvm.internal.m.f(line, "line");
                Pattern patternCompile = Pattern.compile("^(\\s+)auth-type:\\s*online\\s*$");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(line).replaceAll("$1auth-type: floodgate");
                kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
                Pattern patternCompile2 = Pattern.compile("^(\\s+)transport:\\s*raknet\\s*$");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("$1transport: both");
                kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
                Pattern patternCompile3 = Pattern.compile("^(\\s+)webrtc-port:\\s*0\\s*$");
                kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
                String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("$1webrtc-port: 19133");
                kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
                return strReplaceAll3;
            case 26:
                Byte b14 = (Byte) obj;
                b14.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b14}, 1));
            case 27:
                vf.g gVar2 = (vf.g) obj;
                kotlin.jvm.internal.m.f(gVar2, "<destruct>");
                cf.j jVar = (cf.j) gVar2.f34445a;
                cf.i iVar = (cf.i) gVar2.f34446b;
                StringBuilder sb2 = new StringBuilder();
                cf.q qVar = cf.q.f4643a;
                sb2.append(cf.q.g(jVar));
                sb2.append(' ');
                sb2.append(iVar.f3943b);
                sb2.append(" (build ");
                return com.google.android.recaptcha.internal.a.n(sb2, iVar.f3944c, ')');
            case 28:
                Response r7 = (Response) obj;
                kotlin.jvm.internal.m.f(r7, "r");
                ResponseBody responseBody = r7.C;
                if (responseBody == null) {
                    throw new be("Empty GeyserMC response.", null);
                }
                InputStream inputStreamK = responseBody.k();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        int i4 = inputStreamK.read(bArr);
                        if (i4 < 0) {
                            inputStreamK.close();
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            kotlin.jvm.internal.m.e(byteArray, "toByteArray(...)");
                            return new String(byteArray, sg.a.f32172a);
                        }
                        if (byteArrayOutputStream.size() + i4 > 262144) {
                            throw new be("GeyserMC response is too large.", null);
                        }
                        byteArrayOutputStream.write(bArr, 0, i4);
                    } catch (Throwable th8) {
                        try {
                            throw th8;
                        } catch (Throwable th9) {
                            v6.a.e(inputStreamK, th8);
                            throw th9;
                        }
                    }
                }
                break;
            default:
                Byte b15 = (Byte) obj;
                b15.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b15}, 1));
        }
    }
}

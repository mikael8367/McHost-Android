package androidx.room;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import cf.be;
import cf.hj;
import cf.l3;
import cf.n5;
import cf.oj;
import cf.p7;
import cf.pi;
import cf.q7;
import cf.th;
import cf.v5;
import cf.w3;
import cf.x5;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f1722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f1723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f1724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f1725d;

    public static final m2.d a(Context context) {
        n2.a aVarA;
        float f10 = context.getResources().getConfiguration().fontScale;
        if (((Boolean) m2.h.f28109a.getValue()).booleanValue() || (aVarA = n2.b.a(f10)) == null) {
            aVarA = new m2.m(f10);
        }
        return new m2.d(context.getResources().getDisplayMetrics().density, f10, aVarA);
    }

    public static void b(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static final r4.a0 c(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        r4.a0 a0Var = new r4.a0(context);
        r4.k0 k0Var = a0Var.f31292v;
        k0Var.a(new s4.g(k0Var));
        a0Var.f31292v.a(new s4.i());
        a0Var.f31292v.a(new s4.l());
        return a0Var;
    }

    public static final x0.o d(x0.o oVar, d1.m0 m0Var) {
        return androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m0Var, true, 124927);
    }

    public static final x0.o e(x0.o oVar) {
        return androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, true, 126975);
    }

    public static final int g(int i4, f2.s sVar) {
        boolean z2 = sVar.compareTo(f2.s.f21563d) >= 0;
        boolean z8 = i4 == 1;
        if (z8 && z2) {
            return 3;
        }
        if (z2) {
            return 1;
        }
        return z8 ? 2 : 0;
    }

    public static final h1.f h() {
        h1.f fVar = f1724c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Map", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(20.5f, 3.0f);
        gVar.i(-0.16f, 0.03f);
        gVar.h(15.0f, 5.1f);
        gVar.h(9.0f, 3.0f);
        gVar.h(3.36f, 4.9f);
        gVar.e(-0.21f, 0.07f, -0.36f, 0.25f, -0.36f, 0.48f);
        gVar.n(20.5f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        gVar.i(0.16f, -0.03f);
        gVar.h(9.0f, 18.9f);
        gVar.i(6.0f, 2.1f);
        gVar.i(5.64f, -1.9f);
        gVar.e(0.21f, -0.07f, 0.36f, -0.25f, 0.36f, -0.48f);
        gVar.n(3.5f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        gVar.c();
        gVar.j(15.0f, 19.0f);
        gVar.i(-6.0f, -2.11f);
        gVar.n(5.0f);
        gVar.i(6.0f, 2.11f);
        gVar.n(19.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f1724c = fVarB;
        return fVarB;
    }

    public static final rg.j j(BufferedReader bufferedReader) {
        return new rg.a(new hg.n(bufferedReader, 0));
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0298  */
    public static boolean k(v5 v5Var, w3 w3Var) {
        Object objI;
        Object obj;
        boolean z2;
        Enumeration enumerationK = v5Var.k();
        h hVar = new h(1, v5Var, v5.class, "getInputStream", "getInputStream(Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;", 0, 1);
        try {
            List<ZipEntry> listK = rg.l.K(rg.l.C(rg.l.B(new h1.g0(enumerationK)), new af.i(wf.l.W(new String[]{"META-INF/mods.toml", "META-INF/neoforge.mods.toml"}), 6)));
            if (!listK.isEmpty()) {
                ArrayList arrayList = new ArrayList(wf.n.T(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ZipEntry) it.next()).getName());
                }
                if (wf.m.f0(arrayList).size() == listK.size()) {
                    if (!wf.l.W(new String[]{"*", "server"}).contains(w3Var.f5152c) || w3Var.f5153d == null) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    for (ZipEntry zipEntry : listK) {
                        if (!zipEntry.isDirectory()) {
                            long size = zipEntry.getSize();
                            if (1 <= size && size < 65537) {
                                Closeable closeable = (Closeable) hVar.invoke(zipEntry);
                                try {
                                    InputStream inputStream = (InputStream) closeable;
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                    while (true) {
                                        int i4 = inputStream.read(bArr);
                                        z2 = false;
                                        if (i4 >= 0) {
                                            if (byteArrayOutputStream.size() + i4 > 65536) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i4);
                                        }
                                        objI = n5.i(th);
                                        obj = Boolean.FALSE;
                                        if (objI instanceof vf.h) {
                                            objI = obj;
                                        }
                                        return ((Boolean) objI).booleanValue();
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    closeable.close();
                                    if (byteArray.length == zipEntry.getSize()) {
                                        CRC32 crc32 = new CRC32();
                                        crc32.update(byteArray);
                                        if (crc32.getValue() == zipEntry.getCrc()) {
                                            mi.q qVarB = mi.t.b(new String(byteArray, sg.a.f32172a));
                                            if (qVarB.h() || !kotlin.jvm.internal.m.a(qVarB.g("modLoader"), "javafml")) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            mi.y yVarE = qVarB.e("properties");
                                            if (!(yVarE != null ? kotlin.jvm.internal.m.a(yVarE.a(th.E("connector:placeholder")), Boolean.TRUE) : false)) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            mi.u uVarF = qVarB.f(x5.l("mods"));
                                            if (uVarF == null) {
                                                throw new IllegalStateException("Missing placeholder identity");
                                            }
                                            if (!(uVarF.size() == 1)) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            String strG = uVarF.a(0).g("modId");
                                            if (strG == null) {
                                                throw new IllegalStateException("Missing ID");
                                            }
                                            if (!(strG.equals(sg.r.U(w3Var.f5150a, '-', '_')) && kotlin.jvm.internal.m.a(uVarF.a(0).g("version"), w3Var.f5151b))) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            mi.y yVarE2 = qVarB.e("dependencies");
                                            if (yVarE2 == null) {
                                                throw new IllegalStateException("Missing Connector dependency");
                                            }
                                            if (!kotlin.jvm.internal.m.a(yVarE2.keySet(), hj.r(strG))) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            mi.u uVarF2 = yVarE2.f(th.E(strG));
                                            if (uVarF2 == null) {
                                                throw new IllegalStateException("Missing owner dependencies");
                                            }
                                            int size2 = uVarF2.size();
                                            if (!(1 <= size2 && size2 < 129)) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                            Iterable iterableL = l3.L(0, uVarF2.size());
                                            if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                                                pg.f it2 = iterableL.iterator();
                                                while (it2.f29952c) {
                                                    mi.y yVarA = uVarF2.a(it2.nextInt());
                                                    if (wf.m.e0(wf.l.W(new String[]{"connector", "connectormod"}), yVarA.g("modId")) && kotlin.jvm.internal.m.a(yVarA.a(x5.l("mandatory")), Boolean.TRUE) && kotlin.jvm.internal.m.a(yVarA.g("side"), "BOTH")) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (!z2) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                        }
                                    }
                                    throw new IllegalArgumentException("Failed requirement.");
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(closeable, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    objI = Boolean.TRUE;
                    obj = Boolean.FALSE;
                    if (objI instanceof vf.h) {
                        objI = obj;
                    }
                    return ((Boolean) objI).booleanValue();
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        } catch (Throwable th4) {
            objI = n5.i(th4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0357  */
    /* JADX WARN: Code duplicated, block: B:171:0x0361  */
    /* JADX WARN: Code duplicated, block: B:174:0x036f  */
    /* JADX WARN: Code duplicated, block: B:177:0x037c  */
    /* JADX WARN: Code duplicated, block: B:181:0x038e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0394 A[EDGE_INSN: B:184:0x0394->B:185:0x0396 BREAK  A[LOOP:6: B:175:0x0376->B:261:0x0376]] */
    /* JADX WARN: Code duplicated, block: B:187:0x039c  */
    /* JADX WARN: Code duplicated, block: B:190:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:194:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:205:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:209:0x040d  */
    /* JADX WARN: Code duplicated, block: B:213:0x041c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0444  */
    /* JADX WARN: Code duplicated, block: B:221:0x0447  */
    /* JADX WARN: Code duplicated, block: B:224:0x044f  */
    /* JADX WARN: Code duplicated, block: B:226:0x045a  */
    /* JADX WARN: Code duplicated, block: B:227:0x045d  */
    /* JADX WARN: Code duplicated, block: B:231:0x0466  */
    /* JADX WARN: Code duplicated, block: B:242:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:? A[LOOP:0: B:26:0x007a->B:243:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x02d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[LOOP:5: B:169:0x035b->B:257:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:260:0x0396 A[EDGE_INSN: B:260:0x0396->B:185:0x0396 BREAK  A[LOOP:6: B:175:0x0376->B:261:0x0376], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[Catch: all -> 0x00f5, TRY_ENTER, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa A[Catch: all -> 0x00f5, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f8 A[Catch: all -> 0x00f5, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0102 A[Catch: all -> 0x00f5, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010c A[LOOP:1: B:52:0x00fc->B:56:0x010c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x015c A[Catch: all -> 0x00f5, TRY_ENTER, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0166 A[Catch: all -> 0x00f5, TryCatch #1 {all -> 0x00f5, blocks: (B:31:0x008e, B:34:0x00a4, B:36:0x00aa, B:40:0x00bb, B:42:0x00d1, B:44:0x00d9, B:46:0x00eb, B:51:0x00f8, B:52:0x00fc, B:54:0x0102, B:57:0x010d, B:58:0x0112, B:63:0x0117, B:64:0x011a, B:65:0x011b, B:66:0x0120, B:67:0x0121, B:69:0x0130, B:71:0x013b, B:73:0x0141, B:75:0x0149, B:79:0x015c, B:80:0x0160, B:82:0x0166, B:85:0x017f, B:87:0x018a, B:89:0x01a0, B:115:0x02af, B:127:0x02cf, B:128:0x02d2, B:129:0x02d3, B:130:0x02d8, B:131:0x02d9, B:132:0x02de, B:43:0x00d6, B:61:0x0115, B:90:0x01a5, B:91:0x01e5, B:93:0x01eb, B:98:0x0220, B:99:0x0227, B:103:0x022e, B:105:0x023d, B:109:0x0249, B:111:0x025f, B:113:0x0272, B:117:0x02b3, B:118:0x02b8, B:119:0x02b9, B:120:0x02be, B:121:0x02bf, B:122:0x02c4, B:123:0x02c5, B:124:0x02cc, B:125:0x02cd), top: B:236:0x008e, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x017e A[LOOP:2: B:80:0x0160->B:84:0x017e, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:231:0x0466, please report this as an issue */
    public static List l(File root, pi profile, File file, List list) {
        Iterator it;
        boolean z2;
        Object obj;
        String str;
        ArrayList arrayList;
        String str2;
        String strJ;
        File file2;
        File file3;
        String str3;
        long length;
        long length2;
        int i4;
        String strM;
        String str4;
        String strM2;
        String str5;
        Object next;
        Iterator it2;
        Object objI;
        File file4;
        Properties properties;
        String property;
        List listG0;
        File file5;
        Iterator it3;
        long length3;
        FileInputStream fileInputStream;
        Set set;
        Iterator it4;
        Iterator it5;
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(profile, "profile");
        List list2 = profile.f4625e;
        String str6 = profile.f4632m;
        q7 q7Var = profile.f4631l;
        q7 q7Var2 = q7.f4674c;
        wf.t tVar = wf.t.f35060a;
        boolean z8 = false;
        Object obj2 = null;
        obj2 = null;
        if (q7Var == q7Var2) {
            List list3 = df.x.f20266a;
            if (q7Var == q7Var2 && kotlin.jvm.internal.m.a(str6, "prepared-fabric-v1") && profile.f4628h == p7.f4570a && kotlin.jvm.internal.m.a(profile.f4629i, "fabric-server-launch.jar")) {
                if (list2 != null && list2.isEmpty()) {
                    if (!list.isEmpty()) {
                        it5 = list.iterator();
                        while (it5.hasNext()) {
                            if (sg.r.Y((String) it5.next(), "-Djna.boot.library.", false)) {
                            }
                        }
                    }
                    file4 = new File(root, "fabric-server-launcher.properties");
                    properties = new Properties();
                    if (file4.exists()) {
                        if (file4.isFile()) {
                            length3 = file4.length();
                            if (0 <= length3) {
                                fileInputStream = new FileInputStream(file4);
                                properties.load(fileInputStream);
                                fileInputStream.close();
                                Set setKeySet = properties.keySet();
                                kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                                set = setKeySet;
                                if (set instanceof Collection) {
                                    it4 = set.iterator();
                                    while (it4.hasNext()) {
                                        if (!kotlin.jvm.internal.m.a(it4.next(), "serverJar")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                    }
                                } else {
                                    it4 = set.iterator();
                                    while (it4.hasNext()) {
                                        if (!kotlin.jvm.internal.m.a(it4.next(), "serverJar")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    property = properties.getProperty("serverJar", "server.jar");
                    kotlin.jvm.internal.m.c(property);
                    if (!sg.k.s0(property)) {
                        listG0 = sg.k.G0(property, new char[]{'/'}, 6);
                        if (!listG0.isEmpty()) {
                            it3 = listG0.iterator();
                            while (it3.hasNext()) {
                                if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it3.next())) {
                                }
                            }
                        }
                        file5 = new File(root, property);
                        if (file5.isFile()) {
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Iterator it6 = list2.iterator();
                while (it6.hasNext()) {
                    if (sg.r.Y((String) it6.next(), "-Djna.", false)) {
                    }
                }
                if (!list.isEmpty()) {
                    it5 = list.iterator();
                    while (it5.hasNext()) {
                        if (sg.r.Y((String) it5.next(), "-Djna.boot.library.", false)) {
                        }
                    }
                }
                try {
                    file4 = new File(root, "fabric-server-launcher.properties");
                    properties = new Properties();
                    if (file4.exists()) {
                        if (file4.isFile()) {
                            length3 = file4.length();
                            if (0 <= length3 && length3 < 65537 && file4.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                                fileInputStream = new FileInputStream(file4);
                                try {
                                    properties.load(fileInputStream);
                                    fileInputStream.close();
                                    Set setKeySet2 = properties.keySet();
                                    kotlin.jvm.internal.m.e(setKeySet2, "<get-keys>(...)");
                                    set = setKeySet2;
                                    if ((set instanceof Collection) || !set.isEmpty()) {
                                        it4 = set.iterator();
                                        while (it4.hasNext()) {
                                            if (!kotlin.jvm.internal.m.a(it4.next(), "serverJar")) {
                                                throw new IllegalArgumentException("Failed requirement.");
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(fileInputStream, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    property = properties.getProperty("serverJar", "server.jar");
                    kotlin.jvm.internal.m.c(property);
                    if (!sg.k.s0(property) && !new File(property).isAbsolute() && !sg.k.f0(property, ':') && !sg.k.f0(property, '\\')) {
                        listG0 = sg.k.G0(property, new char[]{'/'}, 6);
                        if (!listG0.isEmpty()) {
                            it3 = listG0.iterator();
                            while (it3.hasNext()) {
                                if (!wf.l.W(new String[]{"", ".", ".."}).contains((String) it3.next())) {
                                }
                            }
                        }
                        file5 = new File(root, property);
                        if (file5.isFile() || !file5.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        ZipFile zipFile = new ZipFile(file5);
                        try {
                            List listK = rg.l.K(rg.l.C(rg.l.G(rg.l.C(sg.k.w0(new String(df.x.a(zipFile, "META-INF/libraries.list", 262144), sg.a.f32172a)), new oj(10)), new oj(11)), new oj(12)));
                            Object obj3 = null;
                            for (Object obj4 : df.x.f20266a) {
                                df.w wVar = (df.w) obj4;
                                if (listK.equals(th.E(th.F(wVar.f20245b, "net.java.dev.jna:jna:" + wVar.f20244a, wVar.a())))) {
                                    if (z8) {
                                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                                    }
                                    obj3 = obj4;
                                    z8 = true;
                                }
                            }
                            if (!z8) {
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            df.w wVar2 = (df.w) obj3;
                            File file6 = new File(file, wVar2.f20247d);
                            if (file6.isFile()) {
                                long length4 = file6.length();
                                if (1 <= length4 && length4 < 2097153 && file6.getCanonicalFile().toPath().startsWith(file.getCanonicalFile().toPath())) {
                                    if (!kotlin.jvm.internal.m.a(cf.d.m(file6, "SHA-256", new af.w0(8)), wVar2.f20246c)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(df.x.a(zipFile, "META-INF/libraries/" + wVar2.a(), 4194304));
                                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                    if (!kotlin.jvm.internal.m.a(wf.l.N(bArrDigest, "", new oj(13), 30), wVar2.f20245b)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    zipFile.close();
                                    objI = wVar2;
                                }
                            }
                            throw new IllegalArgumentException("Failed requirement.");
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                v6.a.e(zipFile, th4);
                                throw th5;
                            }
                        }
                        df.w wVar3 = (df.w) (objI instanceof vf.h ? null : objI);
                        if (wVar3 == null) {
                            return tVar;
                        }
                        return th.F("-Djna.boot.library.path=" + file.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-".concat(wVar3.f20244a));
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Throwable th6) {
                    objI = n5.i(th6);
                }
            }
        } else {
            q7 q7Var3 = q7.f4672a;
            boolean z10 = q7Var == q7Var3 && kotlin.jvm.internal.m.a(str6, "prepared-neoforge-v1");
            if (z10 || q7Var == q7.f4673b || (q7Var == q7Var3 && kotlin.jvm.internal.m.a(str6, "prepared-neoforge47-v1"))) {
                if (list2 == null || !list2.isEmpty()) {
                    Iterator it7 = list2.iterator();
                    while (it7.hasNext()) {
                        if (sg.r.Y((String) it7.next(), "-Djna.", false)) {
                        }
                    }
                    if (list.isEmpty()) {
                        it = list2.iterator();
                        z2 = false;
                        obj = null;
                        while (true) {
                            if (it.hasNext()) {
                                if (z2) {
                                    break;
                                }
                                obj2 = obj;
                                break;
                            }
                            next = it.next();
                            if (!sg.r.Y((String) next, "-DlegacyClassPath=", false)) {
                                if (z2) {
                                    break;
                                }
                                obj = next;
                                z2 = true;
                            }
                        }
                        str = (String) obj2;
                        if (str != null) {
                            List listG1 = sg.k.G0(sg.k.K0('=', str, str), new char[]{':'}, 6);
                            arrayList = new ArrayList();
                            for (Object obj5 : listG1) {
                                if (sg.r.Y((String) obj5, "libraries/net/java/dev/jna/jna/", false)) {
                                    arrayList.add(obj5);
                                }
                            }
                            if (z10) {
                                str2 = "5.14.0";
                            } else {
                                str2 = "5.12.1";
                            }
                            strJ = l.c.j("libraries/net/java/dev/jna/jna/", str2, "/jna-", str2, ".jar");
                            if (arrayList.equals(th.E(strJ))) {
                                file2 = new File(root, strJ);
                                if (z10) {
                                    str3 = "libmchost-jna-5.14.0.so";
                                } else {
                                    str3 = "libmchost-jna-5.12.1.so";
                                }
                                file3 = new File(file, str3);
                                if (file2.isFile() && file3.isFile()) {
                                    length = file2.length();
                                    if (1 <= length && length < 16777217) {
                                        length2 = file3.length();
                                        if (1 <= length2 && length2 < 2097153 && file2.getCanonicalFile().toPath().startsWith(root.getCanonicalFile().toPath())) {
                                            i4 = 8;
                                            strM = cf.d.m(file2, "SHA-256", new af.w0(i4));
                                            if (z10) {
                                                str4 = "34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6";
                                            } else {
                                                str4 = "91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3";
                                            }
                                            if (kotlin.jvm.internal.m.a(strM, str4)) {
                                                strM2 = cf.d.m(file3, "SHA-256", new af.w0(i4));
                                                if (z10) {
                                                    str5 = "e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f";
                                                } else {
                                                    str5 = "db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4";
                                                }
                                                if (kotlin.jvm.internal.m.a(strM2, str5)) {
                                                    return th.F("-Djna.boot.library.path=" + file.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-".concat(str2));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (sg.r.Y((String) it2.next(), "-Djna.boot.library.", false)) {
                            }
                        }
                        it = list2.iterator();
                        z2 = false;
                        obj = null;
                        while (true) {
                            if (it.hasNext()) {
                                if (z2) {
                                    break;
                                }
                                obj2 = obj;
                                break;
                            }
                            next = it.next();
                            if (!sg.r.Y((String) next, "-DlegacyClassPath=", false)) {
                                if (z2) {
                                    break;
                                    break;
                                }
                                obj = next;
                                z2 = true;
                            }
                        }
                        str = (String) obj2;
                        if (str != null) {
                            List listG2 = sg.k.G0(sg.k.K0('=', str, str), new char[]{':'}, 6);
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (sg.r.Y((String) obj5, "libraries/net/java/dev/jna/jna/", false)) {
                                    arrayList.add(obj5);
                                }
                            }
                            if (z10) {
                                str2 = "5.14.0";
                            } else {
                                str2 = "5.12.1";
                            }
                            strJ = l.c.j("libraries/net/java/dev/jna/jna/", str2, "/jna-", str2, ".jar");
                            if (arrayList.equals(th.E(strJ))) {
                                file2 = new File(root, strJ);
                                if (z10) {
                                    str3 = "libmchost-jna-5.14.0.so";
                                } else {
                                    str3 = "libmchost-jna-5.12.1.so";
                                }
                                file3 = new File(file, str3);
                                if (file2.isFile()) {
                                    length = file2.length();
                                    if (1 <= length) {
                                        length2 = file3.length();
                                        if (1 <= length2) {
                                            i4 = 8;
                                            strM = cf.d.m(file2, "SHA-256", new af.w0(i4));
                                            if (z10) {
                                                str4 = "34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6";
                                            } else {
                                                str4 = "91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3";
                                            }
                                            if (kotlin.jvm.internal.m.a(strM, str4)) {
                                                strM2 = cf.d.m(file3, "SHA-256", new af.w0(i4));
                                                if (z10) {
                                                    str5 = "e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f";
                                                } else {
                                                    str5 = "db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4";
                                                }
                                                if (kotlin.jvm.internal.m.a(strM2, str5)) {
                                                    return th.F("-Djna.boot.library.path=" + file.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-".concat(str2));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (list.isEmpty()) {
                    it = list2.iterator();
                    z2 = false;
                    obj = null;
                    while (true) {
                        if (it.hasNext()) {
                            if (z2) {
                                break;
                            }
                            obj2 = obj;
                            break;
                        }
                        next = it.next();
                        if (!sg.r.Y((String) next, "-DlegacyClassPath=", false)) {
                            if (z2) {
                                break;
                                break;
                            }
                            obj = next;
                            z2 = true;
                        }
                    }
                    str = (String) obj2;
                    if (str != null) {
                        List listG3 = sg.k.G0(sg.k.K0('=', str, str), new char[]{':'}, 6);
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (sg.r.Y((String) obj5, "libraries/net/java/dev/jna/jna/", false)) {
                                arrayList.add(obj5);
                            }
                        }
                        if (z10) {
                            str2 = "5.14.0";
                        } else {
                            str2 = "5.12.1";
                        }
                        strJ = l.c.j("libraries/net/java/dev/jna/jna/", str2, "/jna-", str2, ".jar");
                        if (arrayList.equals(th.E(strJ))) {
                            file2 = new File(root, strJ);
                            if (z10) {
                                str3 = "libmchost-jna-5.14.0.so";
                            } else {
                                str3 = "libmchost-jna-5.12.1.so";
                            }
                            file3 = new File(file, str3);
                            if (file2.isFile()) {
                                length = file2.length();
                                if (1 <= length) {
                                    length2 = file3.length();
                                    if (1 <= length2) {
                                        i4 = 8;
                                        strM = cf.d.m(file2, "SHA-256", new af.w0(i4));
                                        if (z10) {
                                            str4 = "34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6";
                                        } else {
                                            str4 = "91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3";
                                        }
                                        if (kotlin.jvm.internal.m.a(strM, str4)) {
                                            strM2 = cf.d.m(file3, "SHA-256", new af.w0(i4));
                                            if (z10) {
                                                str5 = "e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f";
                                            } else {
                                                str5 = "db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4";
                                            }
                                            if (kotlin.jvm.internal.m.a(strM2, str5)) {
                                                return th.F("-Djna.boot.library.path=" + file.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-".concat(str2));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (sg.r.Y((String) it2.next(), "-Djna.boot.library.", false)) {
                        }
                    }
                    it = list2.iterator();
                    z2 = false;
                    obj = null;
                    while (true) {
                        if (it.hasNext()) {
                            if (z2) {
                                break;
                            }
                            obj2 = obj;
                            break;
                        }
                        next = it.next();
                        if (!sg.r.Y((String) next, "-DlegacyClassPath=", false)) {
                            if (z2) {
                                break;
                                break;
                            }
                            obj = next;
                            z2 = true;
                        }
                    }
                    str = (String) obj2;
                    if (str != null) {
                        List listG4 = sg.k.G0(sg.k.K0('=', str, str), new char[]{':'}, 6);
                        arrayList = new ArrayList();
                        while (r1.hasNext()) {
                            if (sg.r.Y((String) obj5, "libraries/net/java/dev/jna/jna/", false)) {
                                arrayList.add(obj5);
                            }
                        }
                        if (z10) {
                            str2 = "5.14.0";
                        } else {
                            str2 = "5.12.1";
                        }
                        strJ = l.c.j("libraries/net/java/dev/jna/jna/", str2, "/jna-", str2, ".jar");
                        if (arrayList.equals(th.E(strJ))) {
                            file2 = new File(root, strJ);
                            if (z10) {
                                str3 = "libmchost-jna-5.14.0.so";
                            } else {
                                str3 = "libmchost-jna-5.12.1.so";
                            }
                            file3 = new File(file, str3);
                            if (file2.isFile()) {
                                length = file2.length();
                                if (1 <= length) {
                                    length2 = file3.length();
                                    if (1 <= length2) {
                                        i4 = 8;
                                        strM = cf.d.m(file2, "SHA-256", new af.w0(i4));
                                        if (z10) {
                                            str4 = "34ed1e1f27fa896bca50dbc4e99cf3732967cec387a7a0d5e3486c09673fe8c6";
                                        } else {
                                            str4 = "91a814ac4f40d60dee91d842e1a8ad874c62197984403d0e3c30d39e55cf53b3";
                                        }
                                        if (kotlin.jvm.internal.m.a(strM, str4)) {
                                            strM2 = cf.d.m(file3, "SHA-256", new af.w0(i4));
                                            if (z10) {
                                                str5 = "e60927343ec3212ab222c5d4f343a0ad0c419917a041c5aaa87b704e68cafa1f";
                                            } else {
                                                str5 = "db11b92ac259f6b434520226aa4da61e95c057a836cd0656adc927769e004ce4";
                                            }
                                            if (kotlin.jvm.internal.m.a(strM2, str5)) {
                                                return th.F("-Djna.boot.library.path=" + file.getAbsolutePath(), "-Djna.boot.library.name=mchost-jna-".concat(str2));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return tVar;
    }

    public static final ArrayList m(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        try {
            for (String it : (rg.a) j(bufferedReader)) {
                kotlin.jvm.internal.m.f(it, "it");
                arrayList.add(it);
            }
            bufferedReader.close();
            return arrayList;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(bufferedReader, th2);
                throw th3;
            }
        }
    }

    public static final String n(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i4 = reader.read(cArr);
        while (i4 >= 0) {
            stringWriter.write(cArr, 0, i4);
            i4 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public static File o(File file, File root, String id2, boolean z2) throws be {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(id2, "id");
        if (!kotlin.jvm.internal.m.a(root.getCanonicalFile(), new File(file.getCanonicalFile(), id2))) {
            throw new be("Unsafe server directory.", null);
        }
        File file2 = new File(root, "plugins");
        if (!kotlin.jvm.internal.m.a(file2.getCanonicalFile(), new File(root.getCanonicalFile(), "plugins")) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), root.getCanonicalFile())) {
            throw new be("Unsafe plugins directory.", null);
        }
        if (!z2 || file2.exists() || file2.mkdirs()) {
            return file2;
        }
        throw new be("Cannot create the plugins folder. Free up some storage and try again.", null);
    }

    public static final String p(int i4, l0.o oVar) {
        oVar.l(t1.n0.f32616a);
        return ((Context) oVar.l(t1.n0.f32617b)).getResources().getString(i4);
    }

    public static String q(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i4 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i4 >= length || (iIndexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i10, iIndexOf);
            sb2.append(r(objArr[i4]));
            i10 = iIndexOf + 2;
            i4++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i4 < length) {
            String str2 = " [";
            while (i4 < objArr.length) {
                sb2.append(str2);
                sb2.append(r(objArr[i4]));
                i4++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String r(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strJ = a4.a.j(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strJ), (Throwable) e10);
            String name2 = e10.getClass().getName();
            StringBuilder sb2 = new StringBuilder(strJ.length() + 8 + name2.length() + 1);
            a4.a.u(sb2, "<", strJ, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    public abstract boolean f(Object obj, Object obj2);

    public abstract int i(Object obj);
}

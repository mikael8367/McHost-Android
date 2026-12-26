package cf;

import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f3647e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3648a;

    public /* synthetic */ f0(int i4) {
        this.f3648a = i4;
    }

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = m2.f.f28103c;
        return jFloatToRawIntBits;
    }

    public static final long b(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = m2.g.f28107d;
        return jFloatToRawIntBits;
    }

    public static f2.x c(int i4, f2.s sVar) {
        return new f2.x(i4, sVar, new f2.r(new f2.q[0]));
    }

    public static a2.b d(String str, a2.b0 b0Var, long j, m2.b bVar, f2.h hVar, int i4, int i10) {
        wf.t tVar = wf.t.f35060a;
        return new a2.b(new i2.c(str, b0Var, tVar, tVar, hVar, bVar), i4, false, j);
    }

    public static e0 e(File file, String minecraft, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int i10;
        boolean z2;
        boolean z8;
        int i11;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (q7Var != q7.f4674c || !minecraft.equals("1.20.1") || i4 != 17 || !str.equals("0.18.2")) {
            return null;
        }
        Map mapP0 = wf.z.p0(new vf.g(6269848L, "9718343c680975276d6336e81d8e0da2e48baa7c3a327d504a77272489426cabd976f0630cb9e6523ab61630b2442bd26c4d4c6c5a4c249549750828456d6e3a"), new vf.g(32189889L, "6edaddb93bc87bf8204376d3ceddd3e3dfec1d716556a5925802f2ade59ce5a660ded50088fa94188842ff83fc29445363dfa5d423e425b1574092833b6fa896"));
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        File file2 = new File(file, "mods");
        if (!file2.isDirectory() || Files.isSymbolicLink(file2.toPath()) || !kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) || (fileArrListFiles = file2.listFiles()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file3 : fileArrListFiles) {
            if (a4.a.w(file3, file3, "jar")) {
                arrayList.add(file3);
            }
        }
        int size = arrayList.size();
        if (1 > size || size >= 513) {
            return null;
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                File file4 = (File) obj;
                if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                    return null;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj2 = arrayList.get(i13);
            i13++;
            if (mapP0.keySet().contains(Long.valueOf(((File) obj2).length()))) {
                arrayList2.add(obj2);
            }
        }
        int iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
        int size4 = arrayList2.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj3 = arrayList2.get(i14);
            i14++;
            File file5 = (File) obj3;
            a4.a.p(file5, file5, "SHA-512", linkedHashMap, obj3);
        }
        if (mapP0.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it = mapP0.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            String str2 = (String) entry.getValue();
            if (linkedHashMap.isEmpty()) {
                i10 = 0;
            } else {
                i10 = 0;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    File file6 = (File) entry2.getKey();
                    String str3 = (String) entry2.getValue();
                    if (file6.length() == jLongValue && kotlin.jvm.internal.m.a(str3, str2)) {
                        i10++;
                    }
                }
            }
            if (i10 != 1) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            return null;
        }
        File file7 = new File(file2, "McHostCbcServerVisual.jar");
        if (file7.exists() || Files.isSymbolicLink(file7.toPath())) {
            return null;
        }
        int iJ1 = wf.a0.j0(wf.n.T(arrayList, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iJ1 >= 16 ? iJ1 : 16);
        int size5 = arrayList.size();
        int i15 = 0;
        while (i15 < size5) {
            Object obj4 = arrayList.get(i15);
            i15++;
            File file8 = (File) obj4;
            a4.a.p(file8, file8, "SHA-256", linkedHashMap2, obj4);
        }
        InputStream resourceAsStream = f0.class.getResourceAsStream("/mchost-compat/cbc-server-visual-510.jar");
        if (resourceAsStream == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        try {
            byte[] bArr = new byte[65537];
            int i16 = 0;
            while (i16 < 65537 && (i11 = resourceAsStream.read(bArr, i16, 65537 - i16)) >= 0) {
                if (!(i11 > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                i16 += i11;
            }
            if (!(1 <= i16 && i16 < 65537)) {
                throw new IllegalStateException("Check failed.");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
            if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.B(resourceAsStream, "SHA-256", bArrCopyOf, "digest(...)"), "", new r(2), 30), "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab")) {
                throw new IllegalStateException("Check failed.");
            }
            if (!file7.createNewFile()) {
                throw new IllegalStateException("Check failed.");
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file7);
            try {
                fileOutputStream.write(bArrCopyOf);
                fileOutputStream.getFD().sync();
                if (!a4.a.A(fileOutputStream, file7, "SHA-256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab")) {
                    throw new IllegalStateException("Check failed.");
                }
                if (linkedHashMap2.isEmpty()) {
                    z8 = true;
                    break;
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z8 = true;
                        break;
                    }
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    File file9 = (File) entry3.getKey();
                    if (!a4.a.x(file9, file9, "SHA-256", (String) entry3.getValue())) {
                        z8 = false;
                        break;
                    }
                }
                if (!z8) {
                    throw new IllegalStateException("Check failed.");
                }
                File[] fileArrListFiles2 = file2.listFiles();
                kotlin.jvm.internal.m.c(fileArrListFiles2);
                int i17 = 0;
                for (File file10 : fileArrListFiles2) {
                    if (a4.a.w(file10, file10, "jar")) {
                        i17++;
                    }
                }
                if (i17 == arrayList.size() + 1) {
                    return new e0(arrayList.size());
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(resourceAsStream, th4);
                throw th5;
            }
        }
    }

    public static List f(File file, List list) throws Throwable {
        File[] fileArrListFiles;
        boolean z2;
        boolean z8;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        char c10;
        File file2 = new File(file, "mods");
        if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file2.isDirectory() && !Files.isSymbolicLink(file2.toPath()) && kotlin.jvm.internal.m.a(file2.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file2.listFiles()) != null) {
            ArrayList arrayList = new ArrayList();
            for (File file3 : fileArrListFiles) {
                if (a4.a.w(file3, file3, "jar")) {
                    arrayList.add(file3);
                }
            }
            int size = arrayList.size();
            int i4 = 1;
            if (1 <= size && size < 513) {
                if (!arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        File file4 = (File) obj;
                        if (!file4.isFile() || Files.isSymbolicLink(file4.toPath()) || !kotlin.jvm.internal.m.a(file4.getCanonicalFile().getParentFile(), file2.getCanonicalFile())) {
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    yf yfVar = (yf) it.next();
                    ArrayList arrayList3 = new ArrayList();
                    int size3 = arrayList.size();
                    int i11 = 0;
                    while (true) {
                        int i12 = 8;
                        if (i11 >= size3) {
                            break;
                        }
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        File file5 = (File) obj2;
                        Iterator it2 = it;
                        if (file5.length() == yfVar.f5364b && kotlin.jvm.internal.m.a(d.m(file5, "SHA-256", new af.w0(i12)), yfVar.f5365c)) {
                            arrayList3.add(obj2);
                        }
                        it = it2;
                    }
                    it = it;
                    if (arrayList3.size() == i4) {
                        File file6 = (File) wf.m.E0(arrayList3);
                        kotlin.jvm.internal.m.c(file6);
                        LinkedHashMap linkedHashMapM = m(file6);
                        List<xf> list2 = yfVar.f5366d;
                        boolean z10 = yfVar.f5370h;
                        String str = yfVar.f5363a;
                        boolean z11 = yfVar.f5369g;
                        boolean z12 = yfVar.f5368f;
                        String str2 = "SHA-256";
                        long j = yfVar.f5364b;
                        Integer num = yfVar.f5367e;
                        String str3 = yfVar.f5365c;
                        File file7 = file2;
                        ArrayList arrayList4 = new ArrayList(wf.n.T(list2, 10));
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((xf) it3.next()).f5292a);
                        }
                        if (wf.m.S0(arrayList4).size() != list2.size()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (z12) {
                            xf xfVar = (xf) wf.m.F0(list2);
                            if (num != null && num.intValue() == 0 && xfVar != null) {
                                String str4 = xfVar.f5294c;
                                String str5 = xfVar.f5293b;
                                z2 = z11;
                                String str6 = xfVar.f5292a;
                                if (!z2) {
                                    z8 = z12;
                                    if (kotlin.jvm.internal.m.a(str, "reviewed-scoreboard-scheduler-108")) {
                                        if (j != 10759430 || !str3.equals("1e3efdb38ca357593435ab5bf4108f527fbe1cc8fa5921b285a7ff95bb66af50")) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (!str6.equals("org/mods/gd656killicon/server/events/ServerEventHandler.class")) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (!str5.equals("fe3654de51fe63ad953f8ff0e164b82b9315d70a0ca75a0a04a1ba310f173b12") || !str4.equals("2f7f09bd43fcaecd0dafbe77fb87a84749630b65231cf9523be19fb25857f396")) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    } else {
                                        if (!kotlin.jvm.internal.m.a(str, "reviewed-datapack-server-validator-27b4")) {
                                            throw new IllegalStateException("Unreviewed method-reference correction");
                                        }
                                        if (j != 22113 || !str3.equals("7cc0cd8d7063fb444c8453b7377d77a2fcd8d4d5bc7183d17fe862bdeabe4e3d")) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (!str6.equals("com/bizcub/simpleDatapacks/mixin/PackRepositoryMixin.class")) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (!str5.equals("881ba3abba49bbfc68c4f15b300d8109d88bdb852312b67cc33515b979d20a9c") || !str4.equals("595628f5f3d4de70dd5eaa9b5ecbaa476d130c3b8dc6593747cfe8381f0c447d") || xfVar.f5295d != 3869) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    }
                                }
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        z2 = z11;
                        z8 = z12;
                        if (z2) {
                            if (!kotlin.jvm.internal.m.a(str, "reviewed-levelz-wthit-client-role-v1") || !str3.equals("efed6d564e44cd0cb71f9d69478962dae6b60ced1112a3a2d6dd4bf6965d9e14")) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (num == null || num.intValue() != 0 || z8 || list2.size() != 1) {
                                throw new IllegalStateException("Check failed.");
                            }
                            xf xfVar2 = (xf) wf.m.E0(list2);
                            if (!xfVar2.f5292a.equals("fabric.mod.json") || !xfVar2.f5293b.equals("51bb410129a8a12ce94a1518d75fd2a6b11804586127815fa228e85b4b02be93") || !xfVar2.f5294c.equals("19b5afc012e576af14be1aa9b58d2e488940a7e048fd08d4e10f026b8568f0db")) {
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                        if (z10) {
                            if (num != null && num.intValue() == 1 && !z8 && !z2) {
                                List list3 = yfVar.f5366d;
                                ArrayList arrayList5 = new ArrayList(wf.n.T(list3, 10));
                                for (Iterator it4 = list3.iterator(); it4.hasNext(); it4 = it4) {
                                    xf xfVar3 = (xf) it4.next();
                                    arrayList5.add(th.F(xfVar3.f5292a, xfVar3.f5293b, xfVar3.f5294c, Integer.valueOf(xfVar3.f5295d)));
                                }
                                int iHashCode = str.hashCode();
                                if (iHashCode != -944475779) {
                                    if (iHashCode != -631346305) {
                                        if (iHashCode != -467532312 || !str.equals("reviewed-neo-client-entrypoint-continuity") || j != 1172399 || !str3.equals("324b943f53b7843c225426ea0f4313f6bba8d4218f0dd76b872d55bcf22aa227") || !arrayList5.equals(th.E(th.F("me/pepperbell/continuity/client/ContinuityClient.class", "1e44a580d2aced08640e58f2946eec8e474b3669deb24cee3c4cb60ed00e5590", "9c94b99a7f8042b4083b8bf274340c51ff93665f26dfd3e4920743945ed92df7", 18969)))) {
                                        }
                                    } else if (!str.equals("reviewed-neo-client-entrypoint-mace3d") || j != 188719 || !str3.equals("69e1a8a7dca89c0b3d7f2abf4e922096a89bc755223541bb6ca5e5456724a9db") || !arrayList5.equals(th.F(th.F("dev/foxgirl/mace3d/Mace3D.class", "c2be6fe7fa620ab137ac58cbc02fa83df7e412d76a7693734571ff0e6d6e39e6", "6457bcffd23f10dd8322a7b85550a01846411dd78e8d73d1ebcac701a1450ce9", 1519), th.F("mace3d.mixins.json", "37b43e0248eb498c900193b837326fb6929b6424efd48c4098e0e131d8e944a7", "f6f29bb436afc8a27ac1f4ca21ef9112262d317d951d1596f545bebe9b9626bb", 302)))) {
                                    }
                                } else if (!str.equals("reviewed-neo-client-entrypoint-holdmyitems") || j != 35771 || !str3.equals("06730c32c42e00d527b4b8db246f94da3ae4e2cfa949a78d3c3d461941ea73fc") || !arrayList5.equals(th.E(th.F("com/leclowndu93150/holdmyitems/HoldMyItems.class", "d1d424b7a5f7ba6a1320a9bad42165b9137e4878afe4646c5aaf8297332b4ded", "60bb45c74b55ce9cf368f7fae85f0b9d171cd4f7c6434af6a89a6b14a69e6c53", 3126)))) {
                                }
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        if ((!z10 || num == null || num.intValue() != 1) && num != null) {
                            if (num != null && num.intValue() == 0) {
                                if (!list2.isEmpty()) {
                                    for (xf xfVar4 : list2) {
                                        if (z8 || z2 || xfVar4.f5292a.equals("META-INF/mods.toml") || x8.b.f("[A-Za-z0-9_./-]+\\.mixins\\.json", "compile(...)", xfVar4.f5292a)) {
                                        }
                                    }
                                }
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        int iJ0 = wf.a0.j0(wf.n.T(list2, 10));
                        if (iJ0 < 16) {
                            iJ0 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                        Iterator it5 = list2.iterator();
                        while (it5.hasNext()) {
                            xf xfVar5 = (xf) it5.next();
                            String str7 = xfVar5.f5292a;
                            String str8 = xfVar5.f5292a;
                            if (!kotlin.jvm.internal.m.a(linkedHashMapM.get(str7), xfVar5.f5293b)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            ZipFile zipFile = new ZipFile(file6);
                            try {
                                ZipEntry entry = zipFile.getEntry(str8);
                                if (entry == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                long size4 = entry.getSize();
                                if (1 > size4 || size4 >= 2097153) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                InputStream inputStream = zipFile.getInputStream(entry);
                                Iterator it6 = it5;
                                ArrayList arrayList6 = arrayList2;
                                try {
                                    int size5 = ((int) entry.getSize()) + 1;
                                    byte[] bArr = new byte[size5];
                                    LinkedHashMap linkedHashMap2 = linkedHashMapM;
                                    int i13 = 0;
                                    while (i13 < size5) {
                                        int i14 = size5;
                                        int i15 = inputStream.read(bArr, i13, i14 - i13);
                                        if (i15 < 0) {
                                            break;
                                        }
                                        if (i15 <= 0) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        i13 += i15;
                                        size5 = i14;
                                    }
                                    yf yfVar2 = yfVar;
                                    List list4 = list2;
                                    if (i13 != entry.getSize()) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i13);
                                    kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(...)");
                                    v6.a.e(inputStream, null);
                                    zipFile.close();
                                    byte[] bArr2 = (byte[]) xfVar5.f5296e.invoke(bArrCopyOf);
                                    if (bArr2.length != xfVar5.f5295d) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    String str9 = str2;
                                    if (!kotlin.jvm.internal.m.a(wf.l.N(a4.a.C(str9, "digest(...)", bArr2), "", new of(1), 30), xfVar5.f5294c)) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    linkedHashMap.put(str8, bArr2);
                                    str2 = str9;
                                    arrayList2 = arrayList6;
                                    linkedHashMapM = linkedHashMap2;
                                    list2 = list4;
                                    yfVar = yfVar2;
                                    it5 = it6;
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        v6.a.e(inputStream, th5);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    v6.a.e(zipFile, th7);
                                    throw th8;
                                }
                            }
                        }
                        ArrayList arrayList7 = arrayList2;
                        LinkedHashMap linkedHashMap3 = linkedHashMapM;
                        yf yfVar3 = yfVar;
                        List<xf> list5 = list2;
                        String str10 = str2;
                        File file8 = new File(file, ".mchost-compat-backups");
                        if (Files.isSymbolicLink(file8.toPath()) || !kotlin.jvm.internal.m.a(file8.getCanonicalFile().getParentFile(), file.getCanonicalFile())) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (!file8.isDirectory() && !file8.mkdir()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        File file9 = new File(file8, str3.concat(".jar.original"));
                        if (Files.isSymbolicLink(file9.toPath())) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (!file9.exists()) {
                            if (!file9.createNewFile()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            FileOutputStream fileOutputStream = new FileOutputStream(file9);
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file6);
                                try {
                                    s5.r.g(fileInputStream, fileOutputStream, 8192);
                                    fileInputStream.close();
                                    fileOutputStream.getFD().sync();
                                    fileOutputStream.close();
                                } catch (Throwable th9) {
                                    try {
                                        throw th9;
                                    } catch (Throwable th10) {
                                        v6.a.e(fileInputStream, th9);
                                        throw th10;
                                    }
                                }
                            } catch (Throwable th11) {
                                try {
                                    throw th11;
                                } catch (Throwable th12) {
                                    v6.a.e(fileOutputStream, th11);
                                    throw th12;
                                }
                            }
                        }
                        if (!file9.isFile() || file9.length() != j || !a4.a.y(file9, str10, str3)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        ArrayList arrayList8 = new ArrayList();
                        int size6 = arrayList.size();
                        int i16 = 0;
                        while (i16 < size6) {
                            Object obj3 = arrayList.get(i16);
                            i16++;
                            if (!kotlin.jvm.internal.m.a((File) obj3, file6)) {
                                arrayList8.add(obj3);
                            }
                        }
                        int iJ1 = wf.a0.j0(wf.n.T(arrayList8, 10));
                        if (iJ1 < 16) {
                            iJ1 = 16;
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iJ1);
                        int size7 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size7) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            File file10 = (File) obj4;
                            a4.a.p(file10, file10, str10, linkedHashMap4, obj4);
                        }
                        File file11 = Files.createTempFile(file7.toPath(), "mchost-common-field-", ".tmp", new FileAttribute[0]).toFile();
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file11);
                            try {
                                ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream2);
                                try {
                                    ZipFile zipFile2 = new ZipFile(file6);
                                    try {
                                        zipOutputStream.setComment(zipFile2.getComment());
                                        Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                                        while (enumerationEntries.hasMoreElements()) {
                                            try {
                                                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                                                yf yfVar4 = yfVar3;
                                                ArrayList arrayList9 = arrayList;
                                                ZipEntry zipEntry = new ZipEntry(zipEntryNextElement.getName());
                                                File file12 = file11;
                                                try {
                                                    zipEntry.setTime(zipEntryNextElement.getTime());
                                                    zipEntry.setComment(zipEntryNextElement.getComment());
                                                    zipEntry.setExtra(zipEntryNextElement.getExtra());
                                                    zipOutputStream.putNextEntry(zipEntry);
                                                    byte[] bArr3 = (byte[]) linkedHashMap.get(zipEntryNextElement.getName());
                                                    if (bArr3 != null) {
                                                        zipOutputStream.write(bArr3);
                                                        c10 = 8192;
                                                    } else {
                                                        InputStream inputStream2 = zipFile2.getInputStream(zipEntryNextElement);
                                                        try {
                                                            kotlin.jvm.internal.m.c(inputStream2);
                                                            c10 = 8192;
                                                            s5.r.g(inputStream2, zipOutputStream, 8192);
                                                            inputStream2.close();
                                                        } catch (Throwable th13) {
                                                            try {
                                                                throw th13;
                                                            } catch (Throwable th14) {
                                                                v6.a.e(inputStream2, th13);
                                                                throw th14;
                                                            }
                                                        }
                                                    }
                                                    zipOutputStream.closeEntry();
                                                    yfVar3 = yfVar4;
                                                    arrayList = arrayList9;
                                                    file11 = file12;
                                                } catch (Throwable th15) {
                                                    th4 = th15;
                                                    file11 = file12;
                                                    try {
                                                        throw th4;
                                                    } catch (Throwable th16) {
                                                        v6.a.e(zipFile2, th4);
                                                        throw th16;
                                                    }
                                                }
                                            } catch (Throwable th17) {
                                                th = th17;
                                                th4 = th;
                                                throw th4;
                                            }
                                        }
                                        yf yfVar5 = yfVar3;
                                        File file13 = file11;
                                        ArrayList arrayList10 = arrayList;
                                        try {
                                            zipFile2.close();
                                            zipOutputStream.finish();
                                            fileOutputStream2.getFD().sync();
                                            try {
                                                zipOutputStream.close();
                                                try {
                                                    fileOutputStream2.close();
                                                    LinkedHashMap linkedHashMapZ0 = wf.z.z0(linkedHashMap3);
                                                    for (xf xfVar6 : list5) {
                                                        linkedHashMapZ0.put(xfVar6.f5292a, xfVar6.f5294c);
                                                    }
                                                    kotlin.jvm.internal.m.c(file13);
                                                    if (!m(file13).equals(linkedHashMapZ0)) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    if (file6.length() != j || !kotlin.jvm.internal.m.a(d.m(file6, str10, new af.w0(8)), str3)) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    if (!linkedHashMap4.isEmpty()) {
                                                        for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                                                            File file14 = (File) entry2.getKey();
                                                            String str11 = (String) entry2.getValue();
                                                            kotlin.jvm.internal.m.c(file14);
                                                            if (!kotlin.jvm.internal.m.a(d.m(file14, str10, new af.w0(8)), str11)) {
                                                                throw new IllegalStateException("Check failed.");
                                                            }
                                                        }
                                                    }
                                                    String strM = d.m(file13, str10, new af.w0(8));
                                                    Files.move(file13.toPath(), file6.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                                    if (!kotlin.jvm.internal.m.a(d.m(file6, str10, new af.w0(8)), strM)) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    if (!linkedHashMap4.isEmpty()) {
                                                        for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
                                                            File file15 = (File) entry3.getKey();
                                                            String str12 = (String) entry3.getValue();
                                                            kotlin.jvm.internal.m.c(file15);
                                                            if (!kotlin.jvm.internal.m.a(d.m(file15, str10, new af.w0(8)), str12)) {
                                                                throw new IllegalStateException("Check failed.");
                                                            }
                                                        }
                                                    }
                                                    String str13 = yfVar5.f5363a;
                                                    String str14 = yfVar5.f5365c;
                                                    String strW = hg.l.w(hg.l.B(file9, file));
                                                    ArrayList arrayList11 = new ArrayList(wf.n.T(list5, 10));
                                                    for (xf xfVar7 : list5) {
                                                        arrayList11.add(new vf(xfVar7.f5292a, xfVar7.f5293b, xfVar7.f5294c));
                                                    }
                                                    Integer num2 = yfVar5.f5367e;
                                                    arrayList7.add(new wf(str13, str14, strM, strW, arrayList11, true, num2 != null ? num2.intValue() : list5.size(), yfVar5.f5368f));
                                                    if (file13.exists() && !file13.delete()) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    arrayList2 = arrayList7;
                                                    i4 = 1;
                                                    file2 = file7;
                                                    arrayList = arrayList10;
                                                } catch (Throwable th18) {
                                                    th = th18;
                                                    file11 = file13;
                                                    if (file11.exists() || file11.delete()) {
                                                        throw th;
                                                    }
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                            } catch (Throwable th19) {
                                                th = th19;
                                                file11 = file13;
                                                th2 = th;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th20) {
                                                    v6.a.e(fileOutputStream2, th2);
                                                    throw th20;
                                                }
                                            }
                                        } catch (Throwable th21) {
                                            th = th21;
                                            file11 = file13;
                                            th3 = th;
                                            try {
                                                throw th3;
                                            } catch (Throwable th22) {
                                                v6.a.e(zipOutputStream, th3);
                                                throw th22;
                                            }
                                        }
                                    } catch (Throwable th23) {
                                        th = th23;
                                    }
                                } catch (Throwable th24) {
                                    th = th24;
                                    th3 = th;
                                    throw th3;
                                }
                            } catch (Throwable th25) {
                                th = th25;
                                th2 = th;
                                throw th2;
                            }
                        } catch (Throwable th26) {
                            th = th26;
                            if (file11.exists()) {
                            }
                            throw th;
                        }
                    }
                }
                return arrayList2;
            }
        }
        return wf.t.f35060a;
    }

    public static void g(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(5);
            }
        } catch (Throwable th2) {
            n5.i(th2);
        }
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static boolean j(File file, Resources resources, int i4) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i4);
            try {
                boolean zK = k(file, inputStreamOpenRawResource);
                h(inputStreamOpenRawResource);
                return zK;
            } catch (Throwable th2) {
                th = th2;
                h(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenRawResource = null;
        }
    }

    public static boolean k(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 == -1) {
                            h(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i4);
                    }
                } catch (IOException e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    h(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    h(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static LinkedHashMap m(File file) throws IOException {
        ZipFile zipFile = new ZipFile(file);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            long j = 0;
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (linkedHashMap.size() >= 30000 || zipEntryNextElement.getName().length() > 1024 || linkedHashMap.containsKey(zipEntryNextElement.getName())) {
                    throw new IllegalStateException("Check failed.");
                }
                String name = zipEntryNextElement.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                String upperCase = name.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                if (sg.r.Y(upperCase, "META-INF/", false)) {
                    List listF = th.F(".SF", ".RSA", ".DSA", ".EC");
                    if (!listF.isEmpty()) {
                        Iterator it = listF.iterator();
                        while (it.hasNext()) {
                            if (sg.r.P(upperCase, (String) it.next(), false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                    }
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                try {
                    byte[] bArr = new byte[16384];
                    long j10 = 0;
                    while (true) {
                        int i4 = inputStream.read(bArr);
                        if (i4 >= 0) {
                            if (i4 <= 0) {
                                throw new IllegalStateException("Check failed.");
                            }
                            long j11 = i4;
                            j10 += j11;
                            j += j11;
                            if (j10 > 134217728 || j > 536870912) {
                                throw new IllegalStateException("Check failed.");
                            }
                            messageDigest.update(bArr, 0, i4);
                        }
                    }
                    inputStream.close();
                    if (zipEntryNextElement.getSize() != j10) {
                        throw new IllegalStateException("Check failed.");
                    }
                    String name2 = zipEntryNextElement.getName();
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                    linkedHashMap.put(name2, wf.l.N(bArrDigest, "", new of(1), 30));
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(inputStream, th2);
                        throw th3;
                    }
                }
            }
            zipFile.close();
            return linkedHashMap;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(zipFile, th4);
                throw th5;
            }
        }
    }

    public static final h1.f n() {
        h1.f fVar = f3644b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Block", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
        gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
        gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
        gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
        gVarG.c();
        gVarG.j(4.0f, 12.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        gVarG.e(1.85f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.55f, 0.63f, 4.9f, 1.69f);
        gVarG.h(5.69f, 16.9f);
        gVarG.d(4.63f, 15.55f, 4.0f, 13.85f, 4.0f, 12.0f);
        gVarG.c();
        gVarG.j(12.0f, 20.0f);
        gVarG.e(-1.85f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.55f, -0.63f, -4.9f, -1.69f);
        gVarG.h(18.31f, 7.1f);
        gVarG.d(19.37f, 8.45f, 20.0f, 10.15f, 20.0f, 12.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.42f, -3.58f, 8.0f, -8.0f, 8.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3644b = fVarB;
        return fVarB;
    }

    public static File o(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i4 = 0; i4 < 100; i4++) {
            File file = new File(cacheDir, str + i4);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static String p(Iterator it, String str) {
        StringBuilder sb2 = new StringBuilder();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(str);
            }
        }
        return sb2.toString();
    }

    public static final void q(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.m.e(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            r5.v.e().a(s5.o.f32019a, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            kotlin.jvm.internal.m.e(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            kotlin.jvm.internal.m.e(noBackupFilesDir, "context.noBackupFilesDir");
            File file = new File(noBackupFilesDir, "androidx.work.workdb");
            String[] strArr = s5.o.f32020b;
            int iJ0 = wf.a0.j0(strArr.length);
            if (iJ0 < 16) {
                iJ0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
            for (String str : strArr) {
                linkedHashMap.put(new File(databasePath2.getPath() + str), new File(file.getPath() + str));
            }
            for (Map.Entry entry : wf.z.u0(linkedHashMap, new vf.g(databasePath2, file)).entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        r5.v.e().h(s5.o.f32019a, "Over-writing contents of " + file3);
                    }
                    r5.v.e().a(s5.o.f32019a, file2.renameTo(file3) ? "Migrated " + file2 + "to " + file3 : "Renaming " + file2 + " to " + file3 + " failed");
                }
            }
        }
    }

    public static MappedByteBuffer r(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th4;
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                    throw th4;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static boolean s(jb requiring, jb client, hk a10, hk b10, String str) {
        w3 w3Var;
        w3 w3Var2;
        List<List> listE;
        Map map;
        String str2;
        int size;
        kotlin.jvm.internal.m.f(requiring, "requiring");
        kotlin.jvm.internal.m.f(client, "client");
        kotlin.jvm.internal.m.f(a10, "a");
        Set set = a10.f3920d;
        kotlin.jvm.internal.m.f(b10, "b");
        if (!wf.m.e0(wf.l.W(new String[]{"0.15.3", "0.16.2", "0.16.9", "0.16.10", "0.16.11", "0.16.14", "0.17.2", "0.18.4", "0.19.2", "0.19.3", "0.19.5"}), str) || !t(requiring, a10) || !t(client, b10) || !a10.f3935t || !a10.f3923g || set == null || (w3Var = a10.f3934s) == null || (w3Var2 = b10.C) == null) {
            return false;
        }
        String str3 = w3Var2.f5150a;
        if (!wf.l.W(new String[]{"*", "server"}).contains(w3Var.f5152c) || !w3Var2.f5152c.equals("client") || !kotlin.jvm.internal.m.a(b10.f3918b, "client") || !b10.f3921e.isEmpty()) {
            return false;
        }
        if (set.contains(str3)) {
            Map map2 = a10.E;
            if (map2 == null || (listE = (List) map2.get(str3)) == null) {
                listE = null;
                if (a10.B && (map = w3Var.f5153d) != null && (str2 = (String) map.get(str3)) != null) {
                    listE = th.E(th.E(str2));
                }
            }
            if (listE == null || 1 > (size = listE.size()) || size >= 129) {
                return false;
            }
            if (!listE.isEmpty()) {
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    int size2 = ((List) it.next()).size();
                    if (1 > size2 || size2 >= 33) {
                        return false;
                    }
                }
            }
            if (!listE.isEmpty()) {
                for (List list : listE) {
                    if (list != null && list.isEmpty()) {
                        return false;
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (d.b(w3Var2.f5151b, (String) it2.next())) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean t(jb jbVar, hk hkVar) {
        String str = jbVar.f4061f;
        long j = jbVar.f4057b;
        String str2 = jbVar.f4056a;
        if (str.equals("required") && sg.r.Y(str2, "mods/", false) && sg.r.P(str2, ".jar", true) && 1 <= j && j < 134217729 && kotlin.jvm.internal.m.a(hkVar.f3937v, str2) && kotlin.jvm.internal.m.a(hkVar.f3938w, jbVar.f4058c) && kotlin.jvm.internal.m.a(hkVar.f3939x, jbVar.f4059d)) {
            long j10 = hkVar.f3917a;
            if (j10 > 0 && (j == j10 || (j > 0 && j10 >= Math.max(1L, j - 65536) && j10 <= j + 65536))) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(jb requiring, jb client, hk a10, hk hkVar, String str) {
        kotlin.jvm.internal.m.f(requiring, "requiring");
        kotlin.jvm.internal.m.f(client, "client");
        kotlin.jvm.internal.m.f(a10, "a");
        if (client.f4061f.equals("unsupported")) {
            return s(requiring, jb.a(client, 0L, 31), a10, hkVar, str);
        }
        return false;
    }

    public static final x0.o v(boolean z2, w.k kVar, boolean z8, y1.g gVar, kg.c cVar) {
        z1.a aVar = z2 ? z1.a.f36889a : z1.a.f36890b;
        b0.c cVar2 = new b0.c(0, cVar, z2);
        x0.l lVar = x0.l.f35300a;
        return t1.f0.r(lVar, t1.f0.r(lVar, y1.l.a(androidx.compose.foundation.a.e(lVar, kVar, null, z8, gVar, cVar2, 8), false, new b0.d(aVar, 0))));
    }

    public int hashCode() {
        switch (this.f3648a) {
            case 11:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public abstract void i(pa.c0 c0Var, Set set);

    public abstract int l(pa.c0 c0Var);

    public String toString() {
        switch (this.f3648a) {
            case 11:
                String strC = kotlin.jvm.internal.d0.a(getClass()).c();
                kotlin.jvm.internal.m.c(strC);
                return strC;
            default:
                return super.toString();
        }
    }
}

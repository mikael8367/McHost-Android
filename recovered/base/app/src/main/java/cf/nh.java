package cf;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.ExtractedText;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f4449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f4450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f4451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f4452d;

    public static final int a(int i4, n0.f fVar) {
        int i10 = fVar.f28283c - 1;
        int i11 = 0;
        while (i11 < i10) {
            int i12 = ((i10 - i11) / 2) + i11;
            Object[] objArr = fVar.f28281a;
            int i13 = ((z.f) objArr[i12]).f36818a;
            if (i13 != i4) {
                if (i13 < i4) {
                    i11 = i12 + 1;
                    if (i4 < ((z.f) objArr[i11]).f36818a) {
                    }
                } else {
                    i10 = i12 - 1;
                }
            }
            return i12;
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e0 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0249 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x025c A[Catch: all -> 0x01d6, LOOP:3: B:109:0x0256->B:111:0x025c, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x026e A[Catch: all -> 0x01d6, TRY_ENTER, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0274 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0280 A[Catch: all -> 0x027d, TRY_ENTER, TryCatch #4 {all -> 0x027d, blocks: (B:76:0x0166, B:83:0x0176, B:123:0x0280, B:124:0x0285), top: B:145:0x0166, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0292 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[LOOP:4: B:91:0x01aa->B:158:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0138 A[LOOP:2: B:70:0x0136->B:71:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x016f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176 A[Catch: all -> 0x027d, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x027d, blocks: (B:76:0x0166, B:83:0x0176, B:123:0x0280, B:124:0x0285), top: B:145:0x0166, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x019a A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a0 A[EDGE_INSN: B:89:0x01a0->B:98:0x01d9 BREAK  A[LOOP:4: B:91:0x01aa->B:158:?]] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a2 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b0 A[Catch: all -> 0x01d6, TryCatch #0 {all -> 0x01d6, blocks: (B:73:0x0157, B:85:0x0183, B:87:0x019a, B:102:0x01e0, B:104:0x0237, B:108:0x0249, B:109:0x0256, B:111:0x025c, B:115:0x026e, B:116:0x0273, B:117:0x0274, B:118:0x0279, B:90:0x01a2, B:91:0x01aa, B:93:0x01b0, B:133:0x0292, B:134:0x0299, B:131:0x028e, B:132:0x0291, B:75:0x0161, B:84:0x0180, B:127:0x0288, B:128:0x028b, B:129:0x028c), top: B:139:0x0157, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01db  */
    public static List b(File file, String mc2, q7 q7Var, String str, int i4) {
        File[] fileArrListFiles;
        int size;
        int i10;
        int i11;
        File file2;
        File file3;
        LinkedHashMap linkedHashMap;
        int iJ0;
        int size2;
        int i12;
        File file4;
        InputStream resourceAsStream;
        FileOutputStream fileOutputStream;
        byte[] bArrN;
        boolean z2;
        int i13;
        boolean z8;
        List listF;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        File file5;
        String str2;
        boolean z10;
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (mc2.equals("1.20.1") && q7Var == q7.f4673b && str.equals("47.4.16") && i4 == 17) {
            File file6 = new File(file, "mods");
            if (file.isDirectory() && !Files.isSymbolicLink(file.toPath()) && file6.isDirectory() && !Files.isSymbolicLink(file6.toPath()) && kotlin.jvm.internal.m.a(file6.getCanonicalFile().getParentFile(), file.getCanonicalFile()) && (fileArrListFiles = file6.listFiles()) != null) {
                ArrayList arrayList2 = new ArrayList();
                boolean z11 = false;
                for (File file7 : fileArrListFiles) {
                    if (a4.a.w(file7, file7, "jar")) {
                        arrayList2.add(file7);
                    }
                }
                int size3 = arrayList2.size();
                if (1 <= size3 && size3 < 513) {
                    if (arrayList2.isEmpty()) {
                        if (arrayList2.isEmpty()) {
                            i10 = 0;
                        } else {
                            size = arrayList2.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList2.get(i11);
                                i11++;
                                file2 = (File) obj;
                                if (file2.length() != 10759430 && a4.a.y(file2, "SHA-256", "1e3efdb38ca357593435ab5bf4108f527fbe1cc8fa5921b285a7ff95bb66af50") && (i10 = i10 + 1) < 0) {
                                    th.M();
                                    throw null;
                                }
                            }
                        }
                        if (i10 == 1) {
                            file3 = new File(file6, "McHostReviewedScoreboardLifecycle.jar");
                            if (!file3.exists() && !Files.isSymbolicLink(file3.toPath())) {
                                iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
                                if (iJ0 < 16) {
                                    iJ0 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iJ0);
                                size2 = arrayList2.size();
                                i12 = 0;
                                while (i12 < size2) {
                                    Object obj2 = arrayList2.get(i12);
                                    i12++;
                                    File file8 = (File) obj2;
                                    a4.a.p(file8, file8, "SHA-256", linkedHashMap, obj2);
                                }
                                file4 = Files.createTempFile(file6.toPath(), "mchost-scoreboard-", ".part", new FileAttribute[0]).toFile();
                                try {
                                    resourceAsStream = nh.class.getResourceAsStream("/mchost-compat/reviewed-scoreboard-lifecycle-1201.jar");
                                    if (resourceAsStream != null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    try {
                                        fileOutputStream = new FileOutputStream(file4);
                                        try {
                                            bArrN = s5.r.n(resourceAsStream);
                                            if (bArrN.length == 3509) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            fileOutputStream.write(bArrN);
                                            fileOutputStream.getFD().sync();
                                            fileOutputStream.close();
                                            resourceAsStream.close();
                                            kotlin.jvm.internal.m.c(file4);
                                            i13 = 8;
                                            if (kotlin.jvm.internal.m.a(d.m(file4, "SHA-256", new af.w0(i13)), "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a")) {
                                                if (linkedHashMap.isEmpty()) {
                                                    z10 = true;
                                                    break;
                                                }
                                                it2 = linkedHashMap.entrySet().iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        z10 = true;
                                                        break;
                                                    }
                                                    Map.Entry entry = (Map.Entry) it2.next();
                                                    file5 = (File) entry.getKey();
                                                    str2 = (String) entry.getValue();
                                                    kotlin.jvm.internal.m.c(file5);
                                                    if (!kotlin.jvm.internal.m.a(d.m(file5, "SHA-256", new af.w0(i13)), str2)) {
                                                        z10 = false;
                                                        break;
                                                    }
                                                }
                                                if (z10) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                            } else {
                                                z8 = false;
                                            }
                                            if (z8) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            Files.move(file4.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
                                            listF = f0.f(file, th.E(new yf("reviewed-scoreboard-scheduler-108", 10759430L, "1e3efdb38ca357593435ab5bf4108f527fbe1cc8fa5921b285a7ff95bb66af50", th.E(new xf("org/mods/gd656killicon/server/events/ServerEventHandler.class", "fe3654de51fe63ad953f8ff0e164b82b9315d70a0ca75a0a04a1ba310f173b12", "2f7f09bd43fcaecd0dafbe77fb87a84749630b65231cf9523be19fb25857f396", 4426, new androidx.room.h(1, mh.f4350a, mh.class, "patch", "patch([B)[B", 0, 22))), 0, 192)));
                                            if (listF.size() == 1 && kotlin.jvm.internal.m.a(d.m(file3, "SHA-256", new af.w0(i13)), "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a")) {
                                                z11 = true;
                                            }
                                            if (z11) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            arrayList = new ArrayList(wf.n.T(listF, 10));
                                            it = listF.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(wf.a((wf) it.next()));
                                            }
                                            file4.delete();
                                            return arrayList;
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
                                } catch (Throwable th6) {
                                    file4.delete();
                                    throw th6;
                                }
                            }
                        }
                    } else {
                        int size4 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj3 = arrayList2.get(i14);
                            i14++;
                            File file9 = (File) obj3;
                            if (!file9.isFile() || Files.isSymbolicLink(file9.toPath()) || !kotlin.jvm.internal.m.a(file9.getCanonicalFile().getParentFile(), file6.getCanonicalFile())) {
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            i10 = 0;
                        } else {
                            size = arrayList2.size();
                            i10 = 0;
                            i11 = 0;
                            while (i11 < size) {
                                Object obj4 = arrayList2.get(i11);
                                i11++;
                                file2 = (File) obj4;
                                if (file2.length() != 10759430) {
                                }
                            }
                        }
                        if (i10 == 1) {
                            file3 = new File(file6, "McHostReviewedScoreboardLifecycle.jar");
                            if (!file3.exists()) {
                                iJ0 = wf.a0.j0(wf.n.T(arrayList2, 10));
                                if (iJ0 < 16) {
                                    iJ0 = 16;
                                }
                                linkedHashMap = new LinkedHashMap(iJ0);
                                size2 = arrayList2.size();
                                i12 = 0;
                                while (i12 < size2) {
                                    Object obj5 = arrayList2.get(i12);
                                    i12++;
                                    File file10 = (File) obj5;
                                    a4.a.p(file10, file10, "SHA-256", linkedHashMap, obj5);
                                }
                                file4 = Files.createTempFile(file6.toPath(), "mchost-scoreboard-", ".part", new FileAttribute[0]).toFile();
                                resourceAsStream = nh.class.getResourceAsStream("/mchost-compat/reviewed-scoreboard-lifecycle-1201.jar");
                                if (resourceAsStream != null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                fileOutputStream = new FileOutputStream(file4);
                                bArrN = s5.r.n(resourceAsStream);
                                if (bArrN.length == 3509) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                fileOutputStream.write(bArrN);
                                fileOutputStream.getFD().sync();
                                fileOutputStream.close();
                                resourceAsStream.close();
                                kotlin.jvm.internal.m.c(file4);
                                i13 = 8;
                                if (kotlin.jvm.internal.m.a(d.m(file4, "SHA-256", new af.w0(i13)), "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a")) {
                                    z8 = false;
                                } else {
                                    if (linkedHashMap.isEmpty()) {
                                        z10 = true;
                                        break;
                                    }
                                    it2 = linkedHashMap.entrySet().iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            z10 = true;
                                            break;
                                        }
                                        Map.Entry entry2 = (Map.Entry) it2.next();
                                        file5 = (File) entry2.getKey();
                                        str2 = (String) entry2.getValue();
                                        kotlin.jvm.internal.m.c(file5);
                                        if (!kotlin.jvm.internal.m.a(d.m(file5, "SHA-256", new af.w0(i13)), str2)) {
                                            z10 = false;
                                            break;
                                        }
                                    }
                                    if (z10) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                }
                                if (z8) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                Files.move(file4.toPath(), file3.toPath(), StandardCopyOption.ATOMIC_MOVE);
                                listF = f0.f(file, th.E(new yf("reviewed-scoreboard-scheduler-108", 10759430L, "1e3efdb38ca357593435ab5bf4108f527fbe1cc8fa5921b285a7ff95bb66af50", th.E(new xf("org/mods/gd656killicon/server/events/ServerEventHandler.class", "fe3654de51fe63ad953f8ff0e164b82b9315d70a0ca75a0a04a1ba310f173b12", "2f7f09bd43fcaecd0dafbe77fb87a84749630b65231cf9523be19fb25857f396", 4426, new androidx.room.h(1, mh.f4350a, mh.class, "patch", "patch([B)[B", 0, 22))), 0, 192)));
                                if (listF.size() == 1) {
                                    z11 = true;
                                }
                                if (z11) {
                                    throw new IllegalStateException("Check failed.");
                                }
                                arrayList = new ArrayList(wf.n.T(listF, 10));
                                it = listF.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(wf.a((wf) it.next()));
                                }
                                file4.delete();
                                return arrayList;
                            }
                        }
                    }
                }
            }
        }
        return wf.t.f35060a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (d9.a.f(r9, r1, kotlin.jvm.internal.m.a(r7, r2) ? r0.getWidth() : t6.e.d(r7.f30363a, r8), kotlin.jvm.internal.m.a(r7, r2) ? r0.getHeight() : t6.e.d(r7.f30364b, r8), r8) == 1.0d) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(android.graphics.drawable.Drawable r5, android.graphics.Bitmap.Config r6, q6.g r7, q6.f r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.nh.c(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, q6.g, q6.f, boolean):android.graphics.Bitmap");
    }

    public static final void d(int i4, int i10) {
        if (i4 > i10) {
            throw new IndexOutOfBoundsException(com.google.android.recaptcha.internal.a.i(i4, i10, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static void e(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Unable to create parent directories of ");
        sb2.append(strValueOf);
        throw new IOException(sb2.toString());
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static final int g(Cursor c10, String str) {
        kotlin.jvm.internal.m.f(c10, "c");
        int columnIndex = c10.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = c10.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        return -1;
    }

    public static final int h(Cursor c10, String str) {
        String strO;
        kotlin.jvm.internal.m.f(c10, "c");
        int iG = g(c10, str);
        if (iG >= 0) {
            return iG;
        }
        try {
            String[] columnNames = c10.getColumnNames();
            kotlin.jvm.internal.m.e(columnNames, "getColumnNames(...)");
            strO = wf.l.O(columnNames, 63);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            strO = "unknown";
        }
        throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.l("column '", str, "' does not exist. Available columns: ", strO));
    }

    public static r2.k i(r2.i iVar) {
        r2.h hVar = new r2.h();
        hVar.f31261c = new r2.m();
        r2.k kVar = new r2.k(hVar);
        hVar.f31260b = kVar;
        hVar.f31259a = iVar.getClass();
        try {
            Object objK = iVar.k(hVar);
            if (objK == null) {
                return kVar;
            }
            hVar.f31259a = objK;
            return kVar;
        } catch (Exception e10) {
            kVar.f31264b.l(e10);
            return kVar;
        }
    }

    public static final h1.f j() {
        h1.f fVar = f4451c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.PlayCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, 2.0f);
        gVarG.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        gVarG.l(4.48f, 10.0f, 10.0f, 10.0f);
        gVarG.l(10.0f, -4.48f, 10.0f, -10.0f);
        gVarG.k(17.52f, 2.0f, 12.0f, 2.0f);
        gVarG.c();
        gVarG.j(9.5f, 16.5f);
        gVarG.o(-9.0f);
        gVarG.i(7.0f, 4.5f);
        gVarG.h(9.5f, 16.5f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f4451c = fVarB;
        return fVarB;
    }

    public static final h1.f k() {
        h1.f fVar = f4452d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        long j = d1.u.f19344b;
        d1.o0 o0Var = new d1.o0(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new h1.o(9.0f, 1.0f));
        arrayList.add(new h1.u(6.0f));
        arrayList.add(new h1.a0(2.0f));
        arrayList.add(new h1.u(-6.0f));
        arrayList.add(h1.k.f23016c);
        h1.e.a(eVar, arrayList, o0Var);
        d1.o0 o0Var2 = new d1.o0(j);
        h1.g gVar = new h1.g(0);
        gVar.j(19.03f, 7.39f);
        gVar.i(1.42f, -1.42f);
        gVar.e(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
        gVar.i(-1.42f, 1.42f);
        gVar.d(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        gVar.e(-4.97f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -9.0f, 4.03f, -9.0f, 9.0f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4.97f, 4.02f, 9.0f, 9.0f, 9.0f);
        gVar.l(9.0f, -4.03f, 9.0f, -9.0f);
        gVar.d(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
        gVar.c();
        gVar.j(13.0f, 14.0f);
        gVar.g(-2.0f);
        gVar.n(8.0f);
        gVar.g(2.0f);
        gVar.n(14.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var2);
        h1.f fVarB = eVar.b();
        f4452d = fVarB;
        return fVarB;
    }

    public static String l(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i4 = 0; i4 < str.length(); i4++) {
            sb2.append(str.charAt(i4));
            if (str2.length() > i4) {
                sb2.append(str2.charAt(i4));
            }
        }
        return sb2.toString();
    }

    public static Map m(String str) {
        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("packs");
        if (jSONObjectOptJSONObject == null) {
            return wf.u.f35061a;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        kotlin.jvm.internal.m.e(itKeys, "keys(...)");
        rg.h hVarH = rg.l.H(rg.l.B(itKeys), new u7(jSONObjectOptJSONObject, 0));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        rg.g gVar = new rg.g(hVarH);
        while (gVar.hasNext()) {
            vf.g gVar2 = (vf.g) gVar.next();
            linkedHashMap.put(gVar2.f34445a, gVar2.f34446b);
        }
        return wf.z.s0(linkedHashMap);
    }

    public static final ExtractedText n(g2.u uVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = uVar.f21872a.f79a;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = uVar.f21873b;
        extractedText.selectionStart = a2.a0.e(j);
        extractedText.selectionEnd = a2.a0.d(j);
        extractedText.flags = !sg.k.f0(uVar.f21872a.f79a, '\n') ? 1 : 0;
        return extractedText;
    }

    public static boolean p(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == null && bundle2 == null;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null || obj2 == null) {
                if (obj != null || obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!(obj2 instanceof Bundle) || !p((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                if (!obj2.getClass().isArray() || length != Array.getLength(obj2)) {
                    return false;
                }
                for (int i4 = 0; i4 < length; i4++) {
                    if (!Objects.equals(Array.get(obj, i4), Array.get(obj2, i4))) {
                        return false;
                    }
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    public static HashMap q(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (string != null) {
                    map.put(str, string);
                }
            }
        }
        return map;
    }

    public abstract long o();
}

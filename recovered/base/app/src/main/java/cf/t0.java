package cf;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f4875a = wf.l.W(new String[]{"oculus", "iris", "sodium", "embeddium", "rubidium", "magnesium", "optifine", "optifabric", "sodium_extra", "rubidium_extra", "embeddiumplus", "reeses_sodium_options", "indium", "immediatelyfast", "watut", "entityculling", "fancymenu", "drippyloadingscreen", "betterf3", "notenoughanimations", "skinlayers3d", "presencefootsteps", "sound_physics_remastered", "lambdynlights", "ryoamiclights", "dynamiclights", "legendarytooltips", "toastcontrol", "controlling", "mousetweaks", "modmenu", "continuity", "cullleaves", "enhancedblockentities", "fpsreducer", "chat_heads", "betterthirdperson", "cameraoverhaul", "visuality", "particlerain", "fallingleaves", "reauth", "oculusflywheelcompat", "dynamic_fps", "dynamicfps", "chunkanimator", "blur", "neat", "torohealth", "betterbiomeblend", "seamless_loading_screen", "packmenu", "custommainmenu", "resourceloader", "betterfpsdist", "eating_animation", "firstperson", "3dskinlayers", "itemborders", "loadingscreens", "smoothboot", "smooth_boot_reloaded", "zoomify", "okzoomer", "wi_zoom", "logical_zoom", "betteranimationscollection", "shouldersurfing", "autoreconnect", "yungsmenutweaks", "paginatedadvancements"});

    public static s0 a(File root) throws IOException {
        kotlin.jvm.internal.m.f(root, "root");
        File file = new File(root, "mods");
        boolean zIsDirectory = file.isDirectory();
        wf.t tVar = wf.t.f35060a;
        if (!zIsDirectory || Files.isSymbolicLink(file.toPath())) {
            return new s0(tVar);
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && hg.l.v(file2).equalsIgnoreCase("jar")) {
                arrayList.add(file2);
            }
        }
        List listH0 = wf.m.H0(arrayList, new b(3));
        if (listH0.size() > 4096) {
            return new s0(tVar);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            r0 r0VarB = b((File) it.next());
            if (r0VarB != null) {
                arrayList2.add(r0VarB);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((r0) obj).f4727c) {
                arrayList3.add(obj);
            }
        }
        Set setR0 = wf.m.R0(arrayList3);
        while (true) {
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                if (!setR0.contains((r0) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            int size3 = arrayList4.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList4.get(i11);
                i11++;
                wf.r.Y(((r0) obj3).f4728d, arrayList5);
            }
            Set setS0 = wf.m.S0(arrayList5);
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : setR0) {
                LinkedHashSet linkedHashSet = ((r0) obj4).f4726b;
                if (!linkedHashSet.isEmpty()) {
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        if (setS0.contains((String) it2.next())) {
                            arrayList6.add(obj4);
                            break;
                        }
                    }
                }
            }
            if (arrayList6.isEmpty()) {
                break;
            }
            Set setS1 = wf.m.S0(arrayList6);
            setR0.removeAll(setS1 instanceof Collection ? setS1 : wf.m.N0(setS1));
        }
        List<r0> listH1 = wf.m.H0(setR0, new b(4));
        if (listH1.isEmpty()) {
            return new s0(tVar);
        }
        File file3 = new File(root, "mods-client-only");
        if (!file3.mkdirs() && !file3.isDirectory()) {
            throw new IllegalStateException("Check failed.");
        }
        for (r0 r0Var : listH1) {
            File file4 = new File(file3, r0Var.f4725a.getName());
            if (file4.exists()) {
                file4.delete();
            }
            Files.move(r0Var.f4725a.toPath(), file4.toPath(), new CopyOption[0]);
        }
        ArrayList arrayList7 = new ArrayList(wf.n.T(listH1, 10));
        Iterator it3 = listH1.iterator();
        while (it3.hasNext()) {
            arrayList7.add(((r0) it3.next()).f4725a.getName());
        }
        return new s0(arrayList7);
    }

    public static r0 b(File jar) {
        Object objI;
        boolean zA;
        boolean z2;
        Iterator<String> itKeys;
        Object objI2;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        r0 r0Var;
        Attributes mainAttributes;
        String value;
        kotlin.jvm.internal.m.f(jar, "jar");
        try {
            boolean z8 = false;
            JarFile jarFile = new JarFile(jar, false);
            try {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                String strC = c(jarFile, "fabric.mod.json");
                if (strC != null) {
                    try {
                        objI = new JSONObject(strC);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    JSONObject jSONObject = (JSONObject) objI;
                    if (jSONObject != null) {
                        String strOptString2 = jSONObject.optString("id");
                        kotlin.jvm.internal.m.c(strOptString2);
                        if (sg.k.s0(strOptString2)) {
                            strOptString2 = null;
                        }
                        if (strOptString2 != null) {
                            String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                            linkedHashSet.add(lowerCase);
                        }
                        zA = kotlin.jvm.internal.m.a(jSONObject.optString("environment"), "client");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("depends");
                        if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                kotlin.jvm.internal.m.c(next);
                                String lowerCase2 = next.toLowerCase(Locale.ROOT);
                                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                                linkedHashSet2.add(lowerCase2);
                            }
                        }
                    } else {
                        zA = false;
                    }
                    z2 = zA;
                } else {
                    z2 = false;
                }
                String strC2 = c(jarFile, "quilt.mod.json");
                if (strC2 != null) {
                    try {
                        objI2 = new JSONObject(strC2);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) objI2;
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("quilt_loader");
                        if (jSONObjectOptJSONObject2 != null && (strOptString = jSONObjectOptJSONObject2.optString("id")) != null) {
                            if (sg.k.s0(strOptString)) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                String lowerCase3 = strOptString.toLowerCase(Locale.ROOT);
                                kotlin.jvm.internal.m.e(lowerCase3, "toLowerCase(...)");
                                linkedHashSet.add(lowerCase3);
                            }
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("minecraft");
                        if (kotlin.jvm.internal.m.a(jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("environment") : null, "client")) {
                            z2 = true;
                        }
                        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("depends")) != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i4 = 0; i4 < length; i4++) {
                                Object objOpt = jSONArrayOptJSONArray.opt(i4);
                                String strOptString3 = objOpt instanceof String ? (String) objOpt : null;
                                if (strOptString3 == null) {
                                    Object objOpt2 = jSONArrayOptJSONArray.opt(i4);
                                    JSONObject jSONObject3 = objOpt2 instanceof JSONObject ? (JSONObject) objOpt2 : null;
                                    strOptString3 = jSONObject3 != null ? jSONObject3.optString("id") : null;
                                }
                                if (strOptString3 != null) {
                                    if (sg.k.s0(strOptString3)) {
                                        strOptString3 = null;
                                    }
                                    if (strOptString3 != null) {
                                        String lowerCase4 = strOptString3.toLowerCase(Locale.ROOT);
                                        kotlin.jvm.internal.m.e(lowerCase4, "toLowerCase(...)");
                                        linkedHashSet2.add(lowerCase4);
                                    }
                                }
                            }
                        }
                    }
                }
                List listF = th.F("META-INF/mods.toml", "META-INF/neoforge.mods.toml");
                ArrayList arrayList = new ArrayList();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    String strC3 = c(jarFile, (String) it.next());
                    if (strC3 != null) {
                        arrayList.add(strC3);
                    }
                }
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    bb bbVarT = pj.t((String) obj);
                    wf.r.Y(bbVarT.f3300a, linkedHashSet);
                    wf.r.Y(bbVarT.f3301b, linkedHashSet2);
                    if (bbVarT.f3302c) {
                        z2 = true;
                    }
                }
                Manifest manifest = jarFile.getManifest();
                if (sg.r.R((manifest == null || (mainAttributes = manifest.getMainAttributes()) == null || (value = mainAttributes.getValue("ModSide")) == null) ? null : sg.k.V0(value).toString(), "CLIENT")) {
                    z2 = true;
                }
                String strC4 = c(jarFile, "mcmod.info");
                if (strC4 != null) {
                    r0.c cVar = new r0.c(sg.i.c(new sg.i("\"modid\"\\s*:\\s*\"([^\"]{1,64})\""), strC4), (byte) 0);
                    while (cVar.hasNext()) {
                        String lowerCase5 = ((String) ((sg.f) ((sg.g) cVar.next()).a()).get(1)).toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase5, "toLowerCase(...)");
                        linkedHashSet.add(lowerCase5);
                    }
                }
                if (jarFile.getJarEntry("net/optifine/Config.class") != null || jarFile.getJarEntry("optifine/OptiFineClassTransformer.class") != null) {
                    linkedHashSet.add("optifine");
                }
                if (!linkedHashSet.isEmpty() || z2) {
                    if (z2) {
                        z8 = true;
                        break;
                    }
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it2 = linkedHashSet.iterator();
                        while (it2.hasNext()) {
                            if (f4875a.contains((String) it2.next())) {
                                z8 = true;
                                break;
                            }
                        }
                    }
                    r0Var = new r0(jar, linkedHashSet, z8, wf.d0.G(linkedHashSet2, linkedHashSet));
                } else {
                    r0Var = null;
                }
                jarFile.close();
                return r0Var;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(jarFile, th4);
                    throw th5;
                }
            }
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    public static final String c(JarFile jarFile, String str) {
        JarEntry jarEntry = jarFile.getJarEntry(str);
        if (jarEntry != null) {
            long size = jarEntry.getSize();
            if (0 > size || size >= 1048577) {
                jarEntry = null;
            }
            if (jarEntry != null) {
                return d.e0(jarFile, str, 1048576);
            }
        }
        return null;
    }
}

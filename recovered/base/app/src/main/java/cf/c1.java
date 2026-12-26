package cf;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.ta1;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h1.f f3345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f3346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f3347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f3348d;

    public static final long a(int i4, int i10) {
        long j = (((long) i10) & 4294967295L) | (((long) i4) << 32);
        int i11 = m2.i.f28111c;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b3 A[LOOP:4: B:102:0x01af->B:104:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:217:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[LOOP:8: B:68:0x0133->B:222:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0159 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f A[LOOP:3: B:60:0x010d->B:61:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x012f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x0149  */
    /* JADX WARN: Code duplicated, block: B:75:0x0154  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0176  */
    /* JADX WARN: Code duplicated, block: B:87:0x0178  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:111:0x01d2
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static cf.b1 b(java.io.File r11, java.lang.String r12, cf.q7 r13, java.lang.String r14, int r15) {
        /*
            Method dump skipped, instruction units count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.c1.b(java.io.File, java.lang.String, cf.q7, java.lang.String, int):cf.b1");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static i3.c c(Bundle data, String str) throws j3.f {
        kotlin.jvm.internal.m.f(data, "data");
        try {
            switch (str.hashCode()) {
                case -1678407252:
                    if (str.equals("androidx.credentials.TYPE_DIGITAL_CREDENTIAL")) {
                        try {
                            Object obj = data.get("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                            kotlin.jvm.internal.m.c(obj);
                            return obj instanceof byte[] ? new i3.m(new String((byte[]) obj, sg.a.f32172a), data, 0) : new i3.m((String) obj, data, 0);
                        } catch (Exception unused) {
                            throw new m3.a();
                        }
                    }
                    throw new m3.a();
                case -1072734346:
                    if (str.equals("androidx.credentials.TYPE_RESTORE_CREDENTIAL")) {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_GET_RESTORE_CREDENTIAL_RESPONSE");
                        if (string == null) {
                            throw new j3.f("The device does not contain a restore credential.");
                        }
                        i3.m mVar = new i3.m(data, "androidx.credentials.TYPE_RESTORE_CREDENTIAL");
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                return mVar;
                            } catch (Exception unused2) {
                            }
                        }
                        throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
                    }
                    throw new m3.a();
                case -543568185:
                    if (str.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                        try {
                            String string2 = data.getString("androidx.credentials.BUNDLE_KEY_ID");
                            String string3 = data.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                            kotlin.jvm.internal.m.c(string2);
                            kotlin.jvm.internal.m.c(string3);
                            return new i3.m(string3, data, 1);
                        } catch (Exception unused3) {
                            throw new m3.a();
                        }
                    }
                    throw new m3.a();
                case -95037569:
                    if (str.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                        try {
                            String string4 = data.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                            kotlin.jvm.internal.m.c(string4);
                            return new i3.m(string4, data, 2);
                        } catch (Exception unused4) {
                            throw new m3.a();
                        }
                    }
                    throw new m3.a();
                default:
                    throw new m3.a();
            }
        } catch (m3.a unused5) {
            return new i3.l(data, str);
        }
    }

    public static final File d(Context context, String fileName) {
        kotlin.jvm.internal.m.f(context, "<this>");
        kotlin.jvm.internal.m.f(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
    }

    public static x3 e(int i4, String str, File file, Long l10, Long l11, int i10) {
        String name;
        String strT0 = null;
        if ((i10 & 4) != 0) {
            file = null;
        }
        Long l12 = (i10 & 8) != 0 ? null : l10;
        Long l13 = (i10 & 16) != 0 ? null : l11;
        if (file != null && (name = file.getName()) != null) {
            strT0 = sg.k.T0(128, name);
        }
        return new x3(i4, str, strT0, l12, l13);
    }

    public static zf f(jb file, String minecraft, q7 loader, String loaderVersion) {
        String str;
        String str2;
        q7 q7Var;
        q7 q7Var2;
        String str3;
        Object obj;
        kotlin.jvm.internal.m.f(file, "file");
        String str4 = file.f4058c;
        long j = file.f4057b;
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        kotlin.jvm.internal.m.f(loader, "loader");
        kotlin.jvm.internal.m.f(loaderVersion, "loaderVersion");
        q7 q7Var3 = q7.f4673b;
        wf.u uVar = wf.u.f35061a;
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.0") && j == 10342 && kotlin.jvm.internal.m.a(str4, "e4b6c03bf7ac43d76f8c25e3b94f5ec9e36badb239bfc2e4c0b0029c164ed6d781294592d98cc5e0f71b76acdebe83e6434c421799625fcb62b215b9794c63e9")) {
            return new zf("visual_sound_mod", "1.0.0", "REVIEWED_EXACT_CLIENT_SOUND_VISUALIZATION_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.10") && j == 2823458 && kotlin.jvm.internal.m.a(str4, "c2f618839fb46c9ae747915653a914ab283e91a75e89b4d8dee4c5839ac273e0146ac98472a5b55a3d04d2d23d2711e51ed16dc765d3f6c095416abbe8640f39")) {
            return new zf("oculus", "1.8.0.1", "REVIEWED_EXACT_CLIENT_SHADER_ARTIFACT", a4.a.m("iris", "1.8.0.1"));
        }
        q7 q7Var4 = q7.f4672a;
        if (loader == q7Var4 && minecraft.equals("1.21.1") && loaderVersion.equals("21.1.139") && j == 218701 && kotlin.jvm.internal.m.a(str4, "5c57091de01b3bbf279fc61b5f909cfaacbf6d2461335bc592a6083ef01c1e012befa525f81a2e6674d977ec16c252906c2f8709b5a0b37f7e97ccaa139e80e8")) {
            return new zf("particular", "1.1.1", "REVIEWED_EXACT_CLIENT_ENVIRONMENT_PARTICLES_ARTIFACT", uVar);
        }
        if (loader == q7Var4 && minecraft.equals("1.21.1") && loaderVersion.equals("21.1.218") && j == 185509 && kotlin.jvm.internal.m.a(str4, "3000b1a5d580f85482dedbb7b3696891dfbfe041937cd378460246033b5c1d2bb0707452e334c93e6ddecbbc98447198c318a5c94f4f368cacc0f83775e8b006")) {
            return new zf("wakes", "1.0.5", "REVIEWED_EXACT_CLIENT_WATER_PARTICLES_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.0") && j == 29331) {
            if (kotlin.jvm.internal.m.a(str4, "4f4bcb8c9c9ec9b39485ca321bfaf39abf39d66c7abfa19b40ca800c4f9c5d878b3bfdf57ac781ef048ac311609b06f26568cf9dda28a21a9331854fd8d992ba")) {
                return new zf("darkness", "2.0.103", "REVIEWED_EXACT_CLIENT_RENDERING_ARTIFACT", uVar);
            }
        }
        if (loader == q7Var4 && minecraft.equals("1.21.1")) {
            str = "REVIEWED_EXACT_CLIENT_RENDERING_ARTIFACT";
            if (loaderVersion.equals("21.1.234") && j == 63937 && kotlin.jvm.internal.m.a(str4, "33907a2c3424972371896e89eb4ef891b7a2d6557b00df5a6a846ad5c63133711a13b8587905455ba4920745c47c68b9fdd6db2b5d30625d4f9cc6d8a24f89d1")) {
                return new zf("zergatulfreecam", "2.3.1", "REVIEWED_EXACT_CLIENT_CAMERA_ARTIFACT", uVar);
            }
        } else {
            str = "REVIEWED_EXACT_CLIENT_RENDERING_ARTIFACT";
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.0") && j == 76066 && kotlin.jvm.internal.m.a(str4, "b611b8daf1fcec6e25e5c4046549935059e30087f472ccdf8a2e8d39194b5981d419ff925ad44b5abf1544e1f239ddf8a6dec8610d3831ff91dd7d1a57407226")) {
            return new zf("freecam", "1.2.1+1.20", "REVIEWED_EXACT_CLIENT_CAMERA_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1")) {
            str2 = "REVIEWED_EXACT_CLIENT_CAMERA_ARTIFACT";
            if (loaderVersion.equals("47.4.16") && j == 330996 && kotlin.jvm.internal.m.a(str4, "0c5f7c307b42b7b11dd0342e1bd10741dcb8bdf35f3cb77ab77a10ffef73a43bb6f2be7a19ef167b7d01eafee54e81fb928bdce19df534a3fe82f35b94203f61")) {
                return new zf("ruokmod", "1.7.2", "REVIEWED_EXACT_CLIENT_VISUAL_ARTIFACT", uVar);
            }
        } else {
            str2 = "REVIEWED_EXACT_CLIENT_CAMERA_ARTIFACT";
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.0") && j == 284845 && kotlin.jvm.internal.m.a(str4, "5fd0d20f9ec1a0a79c5dd2f0b4b4ddadc1e04415278b791ae88159689c1205540d1b002c6e13bab32be7b9d12a183ed040097aaafc370f96bee020c309d47cd5")) {
            return new zf("ruokmod", "1.7.1", "REVIEWED_EXACT_CLIENT_VISUAL_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.20") && j == 2871540) {
            if (kotlin.jvm.internal.m.a(str4, "968a1e867e2c7b7e03dfcec16d57946a08169dd85456d032b5fb77e3c7a1d10f1c548058ad1d783f274acfb2158d60d441dd2bd4a95fd656c1ed473c4004fe36")) {
                return new zf("oculus", "1.8.1", "REVIEWED_EXACT_CLIENT_SHADER_ARTIFACT", a4.a.m("iris", "1.8.1"));
            }
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.2") && j == 7567057 && kotlin.jvm.internal.m.a(str4, "6057f37bbe0f5fdcc451e478e2f5090b96397762a9f3c9e7f3933b2bf8e1a70bc88fd41eab3318db48809b425a560d8a42068f7d5693d6795bd1b6ce82c48fce")) {
            return new zf("controllable", "0.21.7", "REVIEWED_EXACT_CLIENT_CONTROLLER_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.0") && j == 160055 && kotlin.jvm.internal.m.a(str4, "bdc500513554df4cf01f84fa7d4adb1d4bb48add48ec21d070cfcc24bcf18c49bb636abe5ad9b3b8a317d5f74d02b4cb84877e398810075fe4c27b772454d81f")) {
            return new zf("ryoamiclights", "0.2.3+mc1.20.1", "REVIEWED_EXACT_CLIENT_HUD_LIGHT_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.3.33") && j == 123365 && kotlin.jvm.internal.m.a(str4, "98e07d74975d5d6577d141b125fbaa01cbea1d6f639146d30c7902dbab90b188c7d621141f66f70804058605416b82247eeb395866e534493425b14e66b647a6")) {
            return new zf("torohealth", "1.20-forge-5", "REVIEWED_EXACT_CLIENT_HUD_LIGHT_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && x8.b.f("47\\.[0-9]+\\.[0-9]+", "compile(...)", loaderVersion) && j == 957713 && kotlin.jvm.internal.m.a(str4, "c5cad6a52501af2d2a961e7bf40a4c6ed66c0b6763dc57a5c77436a24e21f82d6f0bd297ac7fb08f4703ce976b734f023ad7252de7d0efc96060f996d7c3426f")) {
            return new zf("moreculling", "0.24.6", "REVIEWED_EXACT_CLIENT_PORT_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && x8.b.f("47\\.[0-9]+\\.[0-9]+", "compile(...)", loaderVersion) && j == 314542) {
            if (kotlin.jvm.internal.m.a(str4, "23195a35bd5a57f3f859d9a6079617fb73ca74c765aaab9c007183b0bd1ef6aab17c3aae2383f81e60da2de346479f3f5fe3234049dc11c17213e802163cd2ea")) {
                return new zf("fastquit", "3.0.2+1.20.1forge", "REVIEWED_EXACT_CLIENT_PORT_ARTIFACT", uVar);
            }
        }
        if (loader == q7Var4 && minecraft.equals("1.21.1") && x8.b.f("21\\.1\\.[0-9]+", "compile(...)", loaderVersion) && j == 300280 && kotlin.jvm.internal.m.a(str4, "930acf4610db47432ae305ab12ed317c00961e96bbb6c8c41c2f528f5b16a798405297b42f313dc641fbf725cb9d2aae8ab98e83a72739669284843e1df2959d")) {
            return new zf("fog", "1.11.0-1.21.1", "REVIEWED_EXACT_CLIENT_FOG_ARTIFACT", uVar);
        }
        if (loader == q7Var4 && minecraft.equals("1.21.1") && x8.b.f("21\\.1\\.[0-9]+", "compile(...)", loaderVersion) && j == 154879 && kotlin.jvm.internal.m.a(str4, "348b64cb57b322e7f36ce55a403cc17b86d4cd531ee89e8a45d574aa285f3b3bafc74db7174acbc110f13fae7d285bdbfc8342943c6785999a5686f447b71bd0")) {
            return new zf("wi_zoom", "1.6-MC1.21.1-NeoForge", str2, uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.4.20")) {
            if (j == 70868 && kotlin.jvm.internal.m.a(str4, "b633cd729d0366a674c9d4586cb612abe19e479bc7c3d49f47121934684f56efdd14ecf68476a67f2d2d0170f652f93b3f84b194043efecc18b24ded0063e667")) {
                return new zf("quick_chat", "1.5.2", "REVIEWED_EXACT_CLIENT_CHAT_ARTIFACT", uVar);
            }
            if (j == 6359 && kotlin.jvm.internal.m.a(str4, "86d5ed654d750395a7fbaa8bddbc8fb948ad0a523cddfdbe2e79ba21c3566f0b0b6fc64df0e89c4229182ca72a117126c0c5b41b7f86a57f91001c1a3b6974ea")) {
                return new zf("soundfix", "1.0.0", "REVIEWED_EXACT_CLIENT_AUDIO_ARTIFACT", uVar);
            }
        }
        if (loader == q7Var4 && minecraft.equals("1.21.1")) {
            q7Var = q7Var4;
            if (loaderVersion.equals("21.1.227") && j == 17406874 && kotlin.jvm.internal.m.a(str4, "c75532fc88638097c03647df131378c12a0ac343693fb5617790ff65c32eba033740951123bfd1e3c9e2e83f42f417bbb47cb14721c68198a7684661a1471d1f")) {
                return new zf("reforgedplaymod", "0.3", "REVIEWED_EXACT_CLIENT_RECORDING_ARTIFACT", a4.a.m("replaymod", "2.6.18"));
            }
        } else {
            q7Var = q7Var4;
        }
        q7 q7Var5 = q7.f4674c;
        if (loader == q7Var5 && minecraft.equals("1.21.1")) {
            q7Var2 = q7Var5;
            if (loaderVersion.equals("0.19.3") && ((j == 277390886 && kotlin.jvm.internal.m.a(str4, "a33750a7897f02ccfec6612b1d71bbb8e8079bac31716156b5bb84d8ba0285d5ce6f69138e660c51ff96842721ad969bb959d2f32fc1d95cf6bccb0a54c33521")) || (j == 179928224 && kotlin.jvm.internal.m.a(str4, "5e35eff54573fadef7079e002d2356f66e74c09829c9c0d04a7ae994c575af500927aae3fe482eb2e7bcdb4bff7edccf84ff0578a5d4487b4ab205081f3e512e")))) {
                return new zf("atlas-client", "1.3.0", "REVIEWED_EXACT_CLIENT_UI_ARTIFACT", uVar);
            }
        } else {
            q7Var2 = q7Var5;
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && x8.b.f("47\\.[0-9]+\\.[0-9]+", "compile(...)", loaderVersion) && j == 188383 && kotlin.jvm.internal.m.a(str4, "699584ead7af0c3fa2f083e5a54c3c367499d850db5671ba1c2f650fc14ddc2ac12a08e2aa372e98df2c2722475933b6d51950be68cc04553c67e66797ed6ab6")) {
            return new zf("citresewn", "5", "REVIEWED_EXACT_CLIENT_VISUAL_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && x8.b.f("47\\.[0-9]+\\.[0-9]+", "compile(...)", loaderVersion) && j == 1050096 && kotlin.jvm.internal.m.a(str4, "6302224e6d444c6206b3a5ebbb4044089df9d1da015d684135d1eb5f3c2a07f12662941293394c5d82de6a532bc25849f38b8dfbaaee265dd93ffc69da8b1254")) {
            return new zf("ruokmod", "1.7.4", "REVIEWED_EXACT_CLIENT_PARTICLE_ARTIFACT", uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals("47.3.25")) {
            if (j == 261038 && kotlin.jvm.internal.m.a(str4, "6659241b3c9040a9a7642a27878c2c0e52bbbaca1b219637b84fab3627054381378e7e05f8c0283e51196f94a0be45f36367741689e35ffe96d4029cccebe3fe")) {
                return new zf("jecharacters", "4.5.11", "REVIEWED_EXACT_CLIENT_VISUAL_ARTIFACT", uVar);
            }
            if (j == 81479 && kotlin.jvm.internal.m.a(str4, "ae5b4e8e6d3f6914d9e5d27430d2c7fc5735900ad0ff3d3e1966c5daf9fea9ff37b041bcc4bc4983fdf2011f37d3e7a5b86c489c64fdf3266c060fe54940a076")) {
                return new zf("fogoverrides", "1.20.1-1.3", "REVIEWED_EXACT_CLIENT_VISUAL_ARTIFACT", uVar);
            }
        }
        if (loader == q7Var && minecraft.equals("1.21.1") && loaderVersion.equals("21.1.248") && j == 17406830 && kotlin.jvm.internal.m.a(str4, "c459f3cc84a7f1fff3ba4ad7ef41194392e7459b0294517dfe4a8fade03b41e45a66930ae39038451230f1c0e848948d90d42570f0b5f8b59a8ab0d3e8747b17")) {
            return new zf("reforgedplaymod", "0.3", "REVIEWED_EXACT_CLIENT_RECORDING_ARTIFACT", a4.a.m("replaymod", "2.6.18"));
        }
        if (loader == q7Var3 && minecraft.equals("1.19.2") && loaderVersion.equals("43.3.5") && j == 10668668 && kotlin.jvm.internal.m.a(str4, "5db78c0ac89d5eda6f70cac0b2a48380ae7b66a7f8c3716c54f63c7c64842bf28be834c9ffec35051b30a719245ea2877bc2a455f4c5d5d0d97f2d2788b24d77")) {
            return new zf("replaymod", "1.0.8", "REVIEWED_EXACT_CLIENT_RECORDING_ARTIFACT", uVar);
        }
        if (loader != q7Var3 || !minecraft.equals("1.18.2") || !loaderVersion.equals("40.3.12")) {
            str3 = str;
        } else {
            if (j == 351481 && kotlin.jvm.internal.m.a(str4, "7df128561b6846331d2c139e2c0998b51a6a72f4584f2d1a562f3be10307e8cf4aa9d478cb66fe4bfa2fa99efef0ed8f1a930a83dba53c5d7dae31c578d423e5")) {
                return new zf("enhancedblockentities", "1.18.2-0.8.0", str, uVar);
            }
            str3 = str;
            if (j == 314629 && kotlin.jvm.internal.m.a(str4, "0c914e5dbcd044b287ed6309946b96ba0457f206c9e59ee499e5df6bc69aac68bd319ace107e43744f4eb7ed3cdbae2488080bc4170f0625fc6633c55cd902e3")) {
                return new zf("fastquit", "3.0.2+1.18.2forge", str3, uVar);
            }
            if (j == 100941 && kotlin.jvm.internal.m.a(str4, "119d98b5a88da6b195265840d4dcb9d301cce22954791d3e595bffa7eff3ac7e93657e7d3dafda1a5633daa7b903214a8514bcbcda85c255eb67bd7b0eccd67b")) {
                return new zf("torohealth", "1.18-forge-2", str3, uVar);
            }
        }
        if (loader == q7Var2 && minecraft.equals("1.21.6") && loaderVersion.equals("0.17.2") && j == 7617687 && kotlin.jvm.internal.m.a(str4, "6b67ebcbb587bb7cdab084f9777b039c1b1fdf4ef8675de63cc53ebde2c41673b82dcd730a2994f031583ba90a69718071b2f0cf1e553a9caa7c5b1aaa6fa90d")) {
            return new zf("hold-my-items", "5.0", "REVIEWED_EXACT_CLIENT_ANIMATION_ARTIFACT", wf.z.p0(new vf.g("org_graalvm_js_js", "21.0.0"), new vf.g("org_graalvm_js_js-scriptengine", "21.0.0"), new vf.g("org_graalvm_sdk_graal-sdk", "21.0.0"), new vf.g("org_graalvm_truffle_truffle-api", "21.0.0")));
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1")) {
            obj = "47.4.10";
            if (loaderVersion.equals(obj) && j == 102722 && kotlin.jvm.internal.m.a(str4, "2965b551ccb535001c8f516c41cddfeeaf1724fb699a48fb3ae43ddd55d4c984e368c1f9e790f642f304801c38a43784b95c57cca999874b2a67a36ddfd7e3db")) {
                return new zf("lightstar", "1.1.0", str3, uVar);
            }
        } else {
            obj = r14;
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && loaderVersion.equals(obj) && j == 73143 && kotlin.jvm.internal.m.a(str4, "30df75d95dc51bff15a4490d67c96d57aad79564b1980f119ff6f499f70d571e4a5e943eddb4670afcd8362e95eeff1ae831f96e5950018cd81603f9f8f6818a")) {
            return new zf("propane", "1.0.0-Full", str3, uVar);
        }
        if (loader == q7Var3 && minecraft.equals("1.20.1") && x8.b.f("47\\.4\\.[0-9]+", "compile(...)", loaderVersion) && j == 179476 && kotlin.jvm.internal.m.a(str4, "45cb4ae418e0e2344a225e8b5fa86e0a6d514cc210bfe27cb6184fd216aaa87184d1ba4a326ff3e1b5b8f94c5464d73f6102acd25973ab2b211206df13c00abb")) {
            return new zf("tp_shooting", "1.20.1-5.1.1+tacz1.1.6", str3, uVar);
        }
        return null;
    }

    public static boolean g(String str) {
        String string;
        List listG0;
        int size;
        int i4;
        if (str != null && (string = sg.k.V0(str).toString()) != null && 2 <= (size = (listG0 = sg.k.G0(string, new char[]{'.'}, 6)).size()) && size < 4 && kotlin.jvm.internal.m.a(listG0.get(0), UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) {
            List<String> listG1 = wf.m.g0(1, listG0);
            if (listG1.isEmpty()) {
                i4 = Integer.parseInt((String) listG0.get(1));
                if (17 > i4 && i4 < 19) {
                    return true;
                }
            } else {
                for (String str2 : listG1) {
                    if (str2.length() > 0) {
                        for (int i10 = 0; i10 < str2.length(); i10++) {
                            if (Character.isDigit(str2.charAt(i10))) {
                            }
                        }
                    }
                }
                i4 = Integer.parseInt((String) listG0.get(1));
                if (17 > i4) {
                }
            }
        }
        return false;
    }

    public static df.n3 h(boolean z2) {
        return z2 ? new df.n3(false, 0L, false, false, false) : new df.n3(true, WebViewScreenCapture.CACHE_TTL_MS, true, true, false);
    }

    public static final h1.f i() {
        h1.f fVar = f3345a;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(11.0f, 21.0f);
        gVar.g(-1.0f);
        gVar.i(1.0f, -7.0f);
        gVar.f(7.5f);
        gVar.e(-0.58f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.57f, -0.32f, -0.38f, -0.66f);
        gVar.e(0.19f, -0.34f, 0.05f, -0.08f, 0.07f, -0.12f);
        gVar.d(8.48f, 10.94f, 10.42f, 7.54f, 13.0f, 3.0f);
        gVar.g(1.0f);
        gVar.i(-1.0f, 7.0f);
        gVar.g(3.5f);
        gVar.e(0.49f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.56f, 0.33f, 0.47f, 0.51f);
        gVar.i(-0.07f, 0.15f);
        gVar.d(12.96f, 17.55f, 11.0f, 21.0f, 11.0f, 21.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3345a = fVarB;
        return fVarB;
    }

    public static final h1.f j() {
        h1.f fVar = f3348d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(18.0f, 16.08f);
        gVarG.e(-0.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.44f, 0.3f, -1.96f, 0.77f);
        gVarG.h(8.91f, 12.7f);
        gVarG.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        gVarG.l(-0.04f, -0.47f, -0.09f, -0.7f);
        gVarG.i(7.05f, -4.11f);
        gVarG.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        gVarG.e(1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f, -1.34f, 3.0f, -3.0f);
        gVarG.l(-1.34f, -3.0f, -3.0f, -3.0f);
        gVarG.l(-3.0f, 1.34f, -3.0f, 3.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        gVarG.h(8.04f, 9.81f);
        gVarG.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        gVarG.e(-1.66f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.0f, 1.34f, -3.0f, 3.0f);
        gVarG.l(1.34f, 3.0f, 3.0f, 3.0f);
        gVarG.e(0.79f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.5f, -0.31f, 2.04f, -0.81f);
        gVarG.i(7.12f, 4.16f);
        gVarG.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        gVarG.e(1.61f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.92f, -1.31f, 2.92f, -2.92f);
        gVarG.l(-1.31f, -2.92f, -2.92f, -2.92f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f3348d = fVarB;
        return fVarB;
    }

    public static void k(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void l(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0159 A[EDGE_INSN: B:95:0x0159->B:68:0x0159 BREAK  A[LOOP:1: B:31:0x00c1->B:109:0x00c1], SYNTHETIC] */
    public static Boolean m(int i4, List alternatives) {
        List listE;
        kotlin.jvm.internal.m.f(alternatives, "alternatives");
        if (!alternatives.isEmpty() && alternatives.size() <= 16) {
            ArrayList arrayList = new ArrayList(wf.n.T(alternatives, 10));
            Iterator it = alternatives.iterator();
            while (true) {
                boolean z2 = false;
                boolean z8 = true;
                if (!it.hasNext()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            if (((Boolean) obj).booleanValue()) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    return Boolean.valueOf(z2);
                }
                String str = (String) it.next();
                int length = str.length();
                if (1 <= length && length < 257) {
                    if (!kotlin.jvm.internal.m.a(sg.k.V0(str).toString(), "*")) {
                        String input = sg.k.V0(str).toString();
                        Pattern patternCompile = Pattern.compile("\\s+");
                        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                        kotlin.jvm.internal.m.f(input, "input");
                        sg.k.E0(0);
                        Matcher matcher = patternCompile.matcher(input);
                        if (matcher.find()) {
                            ArrayList arrayList2 = new ArrayList(10);
                            int iEnd = 0;
                            do {
                                arrayList2.add(input.subSequence(iEnd, matcher.start()).toString());
                                iEnd = matcher.end();
                            } while (matcher.find());
                            arrayList2.add(input.subSequence(iEnd, input.length()).toString());
                            listE = arrayList2;
                        } else {
                            listE = th.E(input.toString());
                        }
                        if (listE.size() <= 16) {
                            if (!listE.isEmpty()) {
                                Iterator it2 = listE.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z2 = true;
                                        break;
                                    }
                                    String input2 = (String) it2.next();
                                    Pattern patternCompile2 = Pattern.compile("(>=|<=|>|<|=)?([0-9]{1,2})(?:\\.0(?:\\.0)?)?");
                                    kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                                    kotlin.jvm.internal.m.f(input2, "input");
                                    Matcher matcher2 = patternCompile2.matcher(input2);
                                    kotlin.jvm.internal.m.e(matcher2, "matcher(...)");
                                    sg.g gVar = !matcher2.matches() ? null : new sg.g(matcher2, input2);
                                    if (gVar != null) {
                                        int i11 = Integer.parseInt((String) ((sg.f) gVar.a()).get(2));
                                        String str2 = (String) ((sg.f) gVar.a()).get(1);
                                        int iHashCode = str2.hashCode();
                                        if (iHashCode == 60) {
                                            if (!str2.equals("<")) {
                                                if (i4 == i11) {
                                                    break;
                                                    break;
                                                }
                                            } else if (i4 >= i11) {
                                                break;
                                            }
                                        } else if (iHashCode == 62) {
                                            if (!str2.equals(">")) {
                                                if (i4 == i11) {
                                                    break;
                                                    break;
                                                }
                                            } else if (i4 <= i11) {
                                                break;
                                            }
                                        } else if (iHashCode == 1921) {
                                            if (!str2.equals("<=")) {
                                                if (i4 == i11) {
                                                    break;
                                                    break;
                                                }
                                            } else if (i4 > i11) {
                                                break;
                                            }
                                        } else if (iHashCode != 1983 || !str2.equals(">=")) {
                                            if (i4 == i11) {
                                                break;
                                            }
                                        } else if (i4 < i11) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                z2 = true;
                                break;
                            }
                            z8 = z2;
                        }
                    }
                    arrayList.add(Boolean.valueOf(z8));
                }
            }
        }
        return null;
    }

    public static Executor n(Executor executor, pa.h0 h0Var) {
        executor.getClass();
        return executor == pa.d0.f29830a ? executor : new ta1(executor, h0Var, 1);
    }

    public static final a2.z o(l0.o oVar) throws Throwable {
        oVar.W(1538166871);
        f2.h hVar = (f2.h) oVar.l(t1.c1.f32537h);
        m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
        m2.l lVar = (m2.l) oVar.l(t1.c1.f32539k);
        Object[] objArr = {hVar, bVar, lVar, 8};
        oVar.W(-568225417);
        boolean zG = false;
        for (int i4 = 0; i4 < 4; i4++) {
            zG |= oVar.g(objArr[i4]);
        }
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            objM = new a2.z(hVar, bVar, lVar);
            oVar.i0(objM);
        }
        oVar.s(false);
        a2.z zVar = (a2.z) objM;
        oVar.s(false);
        return zVar;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x016c  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Collection] */
    public static final Object p(b1.o oVar, int i4, kg.c cVar) {
        Object objInvoke;
        x0.n nVarF;
        z.p pVar;
        int i10;
        y.v vVar;
        c10 c10Var;
        x0.n nVar = oVar.f35301a;
        if (!nVar.I) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        x0.n nVar2 = nVar.f35305e;
        androidx.compose.ui.node.a aVarA = s1.f.A(oVar);
        loop0: while (true) {
            objInvoke = null;
            if (aVarA == null) {
                nVarF = null;
                break;
            }
            if ((((x0.n) aVarA.S.f6750f).f35304d & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f35303c & 1024) != 0) {
                        nVarF = nVar2;
                        n0.f fVar = null;
                        while (nVarF != null) {
                            if (nVarF instanceof b1.o) {
                                break loop0;
                            }
                            if ((nVarF.f35303c & 1024) != 0 && (nVarF instanceof s1.n)) {
                                int i11 = 0;
                                for (x0.n nVar3 = ((s1.n) nVarF).K; nVar3 != null; nVar3 = nVar3.f35306f) {
                                    if ((nVar3.f35303c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            nVarF = nVar3;
                                        } else {
                                            if (fVar == null) {
                                                fVar = new n0.f(new x0.n[16]);
                                            }
                                            if (nVarF != null) {
                                                fVar.b(nVarF);
                                                nVarF = null;
                                            }
                                            fVar.b(nVar3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            nVarF = s1.f.f(fVar);
                        }
                    }
                    nVar2 = nVar2.f35305e;
                }
            }
            aVarA = aVarA.r();
            nVar2 = (aVarA == null || (c10Var = aVarA.S) == null) ? null : (s1.i1) c10Var.f6749e;
        }
        b1.o oVar2 = (b1.o) nVarF;
        if (oVar2 != null) {
            r1.h hVar = q1.f.f30182a;
            if (!kotlin.jvm.internal.m.a((z.p) oVar2.d(hVar), (z.p) oVar.d(hVar))) {
                pVar = (z.p) oVar.d(q1.f.f30182a);
                if (pVar != null) {
                    i10 = 5;
                    if (i4 != 5) {
                        i10 = 6;
                        if (i4 != 6) {
                            i10 = 3;
                            if (i4 != 3) {
                                i10 = 4;
                                if (i4 != 4) {
                                    i10 = 2;
                                    if (i4 != 1) {
                                        if (i4 == 2) {
                                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                        }
                                        i10 = 1;
                                    }
                                }
                            }
                        }
                    }
                    n1.g gVar = pVar.f36850b;
                    y.e eVar = pVar.f36849a;
                    vVar = eVar.f36281a;
                    y.v vVar2 = eVar.f36281a;
                    if (vVar.j().j > 0 || vVar2.j().f36322g.isEmpty()) {
                        return cVar.invoke(z.p.f36848f);
                    }
                    int iMin = pVar.m(i10) ? Math.min(vVar2.j().j - 1, ((y.r) wf.m.t0(vVar2.j().f36322g)).f36327a) : Math.max(0, vVar2.h());
                    kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                    gVar.getClass();
                    n0.f fVar2 = gVar.f28304a;
                    z.m mVar = new z.m(iMin, iMin);
                    fVar2.b(mVar);
                    c0Var.f26126a = mVar;
                    while (objInvoke == null && pVar.f((z.m) c0Var.f26126a, i10)) {
                        z.m mVar2 = (z.m) c0Var.f26126a;
                        int i12 = mVar2.f36843a;
                        int i13 = mVar2.f36844b;
                        if (pVar.m(i10)) {
                            i13++;
                        } else {
                            i12--;
                        }
                        z.m mVar3 = new z.m(i12, i13);
                        fVar2.b(mVar3);
                        fVar2.l((z.m) c0Var.f26126a);
                        c0Var.f26126a = mVar3;
                        androidx.compose.ui.node.a aVar = vVar2.f36365n;
                        if (aVar != null) {
                            aVar.j();
                        }
                        objInvoke = cVar.invoke(new z.o(pVar, c0Var, i10));
                    }
                    fVar2.l((z.m) c0Var.f26126a);
                    androidx.compose.ui.node.a aVar2 = vVar2.f36365n;
                    if (aVar2 != null) {
                        aVar2.j();
                    }
                    return objInvoke;
                }
            }
        } else {
            pVar = (z.p) oVar.d(q1.f.f30182a);
            if (pVar != null) {
                i10 = 5;
                if (i4 != 5) {
                    i10 = 6;
                    if (i4 != 6) {
                        i10 = 3;
                        if (i4 != 3) {
                            i10 = 4;
                            if (i4 != 4) {
                                i10 = 2;
                                if (i4 != 1) {
                                    if (i4 == 2) {
                                        throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                                    }
                                    i10 = 1;
                                }
                            }
                        }
                    }
                }
                n1.g gVar2 = pVar.f36850b;
                y.e eVar2 = pVar.f36849a;
                vVar = eVar2.f36281a;
                y.v vVar3 = eVar2.f36281a;
                if (vVar.j().j > 0) {
                }
                return cVar.invoke(z.p.f36848f);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:2: B:22:0x006e->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a8 A[EDGE_INSN: B:46:0x00a8->B:37:0x00a8 BREAK  A[LOOP:2: B:22:0x006e->B:44:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:3: B:32:0x0090->B:47:?, LOOP_END, SYNTHETIC] */
    public static int q(int i4, ArrayList arrayList) {
        int size;
        int i10;
        Object obj;
        int i11;
        int size2;
        Object obj2;
        if (wf.l.W(new Integer[]{17, 21}).contains(Integer.valueOf(i4)) && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
            int size3 = arrayList.size();
            int i12 = 0;
            int i13 = 0;
            while (i13 < size3) {
                Object obj3 = arrayList.get(i13);
                i13++;
                arrayList2.add(m(i4, (List) obj3));
            }
            if (!arrayList2.isEmpty()) {
                int size4 = arrayList2.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = arrayList2.get(i14);
                    i14++;
                    if (((Boolean) obj4) == null) {
                    }
                }
                if (!arrayList2.isEmpty()) {
                    size = arrayList2.size();
                    i10 = 0;
                    while (i10 < size) {
                        obj = arrayList2.get(i10);
                        i10++;
                        if (!kotlin.jvm.internal.m.a((Boolean) obj, Boolean.TRUE)) {
                            if (i4 != 17) {
                            }
                            if (!arrayList.isEmpty()) {
                                size2 = arrayList.size();
                                while (i12 < size2) {
                                    obj2 = arrayList.get(i12);
                                    i12++;
                                    if (!kotlin.jvm.internal.m.a(m(i11, (List) obj2), Boolean.TRUE)) {
                                        break;
                                        break;
                                    }
                                }
                            }
                            return i11;
                        }
                    }
                }
            } else if (!arrayList2.isEmpty()) {
                size = arrayList2.size();
                i10 = 0;
                while (i10 < size) {
                    obj = arrayList2.get(i10);
                    i10++;
                    if (!kotlin.jvm.internal.m.a((Boolean) obj, Boolean.TRUE)) {
                        i11 = i4 != 17 ? 25 : 21;
                        if (!arrayList.isEmpty()) {
                            size2 = arrayList.size();
                            while (i12 < size2) {
                                obj2 = arrayList.get(i12);
                                i12++;
                                if (!kotlin.jvm.internal.m.a(m(i11, (List) obj2), Boolean.TRUE)) {
                                    break;
                                }
                            }
                        }
                        return i11;
                    }
                }
            }
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX WARN: Code duplicated, block: B:25:0x003a  */
    public static final Object r(int i4, Object obj, f2.x xVar, f2.s sVar, int i10) {
        boolean z2;
        boolean z8;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        int i11 = 2;
        boolean z10 = false;
        if (!(i4 == 1 || i4 == 2) || kotlin.jvm.internal.m.a(xVar.f21571b, sVar)) {
            z2 = false;
        } else {
            f2.s sVar2 = f2.s.f21563d;
            if (sVar.compareTo(sVar2) < 0 || kotlin.jvm.internal.m.g(xVar.f21571b.f21566a, sVar2.f21566a) >= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (i4 == 1 || i4 == 3) {
            xVar.getClass();
            if (i10 == 0) {
                z8 = false;
            } else {
                z8 = true;
            }
        } else {
            z8 = false;
        }
        if (!z8 && !z2) {
            return obj;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int i12 = z2 ? sVar.f21566a : xVar.f21571b.f21566a;
            if (!z8) {
                xVar.getClass();
            } else if (i10 == 1) {
                z10 = true;
            }
            return f2.a0.f21519a.a((Typeface) obj, i12, z10);
        }
        boolean z11 = z8 && i10 == 1;
        if (z11 && z2) {
            i11 = 3;
        } else if (z2) {
            i11 = 1;
        } else if (!z11) {
            i11 = 0;
        }
        return Typeface.create((Typeface) obj, i11);
    }

    public static s9.c s(s9.c cVar) {
        if ((cVar instanceof s9.e) || (cVar instanceof s9.d)) {
            return cVar;
        }
        return cVar instanceof Serializable ? new s9.d(cVar) : new s9.e(cVar);
    }
}

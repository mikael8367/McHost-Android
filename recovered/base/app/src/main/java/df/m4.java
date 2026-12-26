package df;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m4 f20048a = new m4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f20049b = wf.l.W(new String[]{"port", "bind_address", "voice_host"});

    public static boolean a(String line) {
        kotlin.jvm.internal.m.f(line, "line");
        String string = sg.k.Z0(line).toString();
        if (!sg.r.Y(string, "#", false) && !sg.r.Y(string, "!", false)) {
            Set<String> set = f20049b;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String literal : set) {
                    StringBuilder sb2 = new StringBuilder("^");
                    kotlin.jvm.internal.m.f(literal, "literal");
                    String strQuote = Pattern.quote(literal);
                    kotlin.jvm.internal.m.e(strQuote, "quote(...)");
                    sb2.append(strQuote);
                    sb2.append("(?:\\s*[:=]|\\s+|$)");
                    String pattern = sb2.toString();
                    kotlin.jvm.internal.m.f(pattern, "pattern");
                    Pattern patternCompile = Pattern.compile(pattern);
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(string).find()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static int b(File root, int i4) throws IOException {
        Integer numA0;
        kotlin.jvm.internal.m.f(root, "root");
        File canonicalFile = root.getCanonicalFile();
        File file = new File(root, "plugins/voicechat/voicechat-server.properties");
        if (!kotlin.jvm.internal.m.a(file.getCanonicalFile(), new File(canonicalFile, "plugins/voicechat/voicechat-server.properties"))) {
            throw new IllegalArgumentException("Unsafe voice configuration path");
        }
        if (file.exists() && file.length() > 65536) {
            throw new IllegalArgumentException("Voice configuration too large");
        }
        Properties properties = new Properties();
        if (file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                fileInputStream.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        String property = properties.getProperty("port");
        int iIntValue = (property == null || (numA0 = sg.r.a0(property)) == null) ? 24454 : numA0.intValue();
        if (iIntValue != -1) {
            i4 = iIntValue;
        }
        if (1024 > i4 || i4 >= 65536) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return i4;
    }

    public static void d(File file, byte[] bArr) {
        File parentFile = file.getParentFile();
        kotlin.jvm.internal.m.c(parentFile);
        if (!parentFile.mkdirs()) {
            File parentFile2 = file.getParentFile();
            kotlin.jvm.internal.m.c(parentFile2);
            if (!parentFile2.isDirectory()) {
                throw new IllegalStateException("Check failed.");
            }
        }
        File file2 = new File(file.getParentFile(), ".mchost-voice-" + UUID.randomUUID() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                file2.delete();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            file2.delete();
            throw th4;
        }
    }

    public final List c(String str) {
        String input;
        Pattern patternCompile;
        if (str.length() > 65536) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Iterator it = sg.k.w0(str).iterator();
        while (true) {
            sg.e eVar = (sg.e) it;
            if (eVar.hasNext()) {
                String str2 = (String) eVar.next();
                if (!sg.r.Y(sg.k.Z0(str2).toString(), "#", false) && !sg.r.Y(sg.k.Z0(str2).toString(), "!", false) && sg.r.P(sg.k.X0(str2).toString(), "\\", false)) {
                    throw new IllegalArgumentException("Unsupported continued voice configuration");
                }
            } else {
                Properties properties = new Properties();
                byte[] bytes = str.getBytes(sg.a.f32174c);
                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                properties.load(new ByteArrayInputStream(bytes));
                Iterator it2 = sg.k.w0(str).iterator();
                while (true) {
                    sg.e eVar2 = (sg.e) it2;
                    boolean zHasNext = eVar2.hasNext();
                    Set<String> set = f20049b;
                    if (!zHasNext) {
                        List listK = rg.l.K(new rg.h(sg.k.w0(str), false, new y1(1, this, m4.class, "isOwnedLine", "isOwnedLine$app_release(Ljava/lang/String;)Z", 0, 6)));
                        for (String literal : set) {
                            if (properties.containsKey(literal)) {
                                Iterator it3 = sg.k.w0(str).iterator();
                                do {
                                    sg.e eVar3 = (sg.e) it3;
                                    if (!eVar3.hasNext()) {
                                        throw new IllegalArgumentException("Unsupported escaped voice key");
                                    }
                                    input = (String) eVar3.next();
                                    StringBuilder sb2 = new StringBuilder("^\\s*");
                                    kotlin.jvm.internal.m.f(literal, "literal");
                                    String strQuote = Pattern.quote(literal);
                                    kotlin.jvm.internal.m.e(strQuote, "quote(...)");
                                    sb2.append(strQuote);
                                    sb2.append("(?:\\s*[:=]|\\s+|$)");
                                    String pattern = sb2.toString();
                                    kotlin.jvm.internal.m.f(pattern, "pattern");
                                    patternCompile = Pattern.compile(pattern);
                                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                                    kotlin.jvm.internal.m.f(input, "input");
                                } while (!patternCompile.matcher(input).find());
                            }
                        }
                        return listK;
                    }
                    String str3 = (String) eVar2.next();
                    if (sg.k.f0(str3, '\\') && !sg.r.Y(sg.k.Z0(str3).toString(), "#", false) && !sg.r.Y(sg.k.Z0(str3).toString(), "!", false)) {
                        Properties properties2 = new Properties();
                        byte[] bytes2 = str3.getBytes(sg.a.f32174c);
                        kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                        properties2.load(new ByteArrayInputStream(bytes2));
                        Set setKeySet = properties2.keySet();
                        kotlin.jvm.internal.m.e(setKeySet, "<get-keys>(...)");
                        Set set2 = setKeySet;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it4 = set2.iterator();
                            while (it4.hasNext()) {
                                if (wf.m.e0(set, it4.next())) {
                                    if (a(str3)) {
                                        break;
                                    }
                                    throw new IllegalArgumentException("Unsupported escaped voice key");
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

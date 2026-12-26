package cf;

import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4216a = new sg.i("[§�].");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sg.i f4217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f4218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sg.i f4219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sg.i f4220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sg.i f4221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f4222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sg.i f4223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final sg.i f4224i;
    public static final sg.i j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final sg.i f4225k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final List f4226l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final sg.i f4227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final sg.i f4228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final sg.i f4229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final sg.i f4230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final sg.i f4231q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final sg.i f4232r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final sg.i f4233s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final sg.i f4234t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Set f4235u;

    static {
        sg.j jVar = sg.j.IGNORE_CASE;
        f4217b = new sg.i("Mod\\s+([A-Za-z0-9_.-]+)\\s+requires\\s+(forge|neoforge)\\s+([0-9][A-Za-z0-9.+-]*)\\s+or above", 0);
        f4218c = new sg.i("Mod ID:\\s*'([^']+)',\\s*Requested by:\\s*'([^']+)',\\s*Expected range:\\s*'([^']*)',\\s*Actual version:\\s*'([^']*)'");
        f4219d = new sg.i("Mod '(.+?)' \\(([A-Za-z0-9_.-]+)\\) \\S+ requires (.+?) of (?:mod '[^'\\n]*' \\()?([A-Za-z0-9_.-]+)\\)?, (which is missing|but only the wrong version is present: (\\S+?))!");
        f4220e = new sg.i("(?:NoClassDefFoundError|ClassNotFoundException|NoSuchMethodError|NoSuchFieldError): (?:'[^'\\n]*' )?net[/.]minecraftforge[/.](?!client[/.])");
        f4221f = new sg.i("\\(([a-z0-9_.-]{2,64})\\) has failed to load correctly");
        f4222g = wf.z.p0(new vf.g("1.16.5", "36.2.42"), new vf.g("1.17.1", "37.1.1"), new vf.g("1.18.2", "40.3.0"), new vf.g("1.19.2", "43.4.0"), new vf.g("1.19.4", "45.3.0"), new vf.g("1.20.1", "47.4.0"), new vf.g("1.20.4", "49.1.0"));
        f4223h = new sg.i("requires mods \\[([^\\]]+)\\] to be available");
        f4224i = new sg.i("(?:Attempted to load class |NoClassDefFoundError: |ClassNotFoundException: )(net[/.]minecraft[/.]client[/.][A-Za-z0-9_$/.]+)");
        j = new sg.i("(?:ModID: |Mod ID: '|modid |for mod )([a-z0-9_.-]{2,64})");
        f4225k = new sg.i("^\\s*at ([A-Za-z_$][A-Za-z0-9_$]*(?:\\.[A-Za-z_$][A-Za-z0-9_$]*)+)\\.[A-Za-z0-9_$<>]+\\(");
        f4226l = th.F("java.", "javax.", "jdk.", "sun.", "com.sun.", "net.minecraft.", "net.minecraftforge.", "cpw.", "org.spongepowered.", "com.google.", "org.apache.", "net.fabricmc.", "net.neoforged.", "io.netty.", "com.mojang.", "top.outlands.", "zone.rong.", "kotlin.", "scala.", "it.unimi.", "org.objectweb.", "org.quiltmc.", "com.llamalad7.", "org.slf4j.", "joptsimple.", "oshi.", "com.electronwill.");
        f4227m = new sg.i("(?:UnsupportedClassVersionError|more recent version of the Java Runtime).*?class file version (\\d{2})\\.0");
        f4228n = new sg.i("Unsupported class file major version (\\d{2})");
        f4229o = new sg.i("Mixin apply for mod ([a-z0-9_.-]+) failed");
        f4230p = new sg.i("(?:Critical injection failure|InvalidInjectionException|InjectionError).*?from mod ([a-z0-9_.-]+)");
        f4231q = new sg.i("(?:Mixin apply failed|MixinApplyError|InvalidInjectionException|InvalidMixinException|MixinTransformerError|Critical injection failure|in config)\\D.*?\\[?([A-Za-z0-9_.-]+\\.json)[:\\]]");
        f4232r = new sg.i("UnknownHostException: ([A-Za-z0-9.-]+\\.[A-Za-z]{2,})");
        f4233s = new sg.i("Suspected Mods?:\\s*(?:\\n\\s*)?([^\\n(]{1,80}?)\\s*\\(([a-z0-9_.-]{2,64})\\)");
        f4234t = new sg.i("Mod File: (?:\\S*/)?([^/\\s]+\\.jar)");
        f4235u = wf.l.W(new String[]{"minecraft", "forge", "neoforge", "fml", "mcp", "none", "fabricloader", "java", "fabric", "quilt_loader"});
    }

    public static String a(String str) {
        String str2;
        String string;
        Pattern patternCompile = Pattern.compile("^[\\[(]([^,\\])]+)");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String input = sg.k.V0(str).toString();
        kotlin.jvm.internal.m.f(input, "input");
        Matcher matcher = patternCompile.matcher(input);
        kotlin.jvm.internal.m.e(matcher, "matcher(...)");
        sg.g gVarB = a5.b(matcher, 0, input);
        if (gVarB != null && (str2 = (String) ((sg.f) gVarB.a()).get(1)) != null && (string = sg.k.V0(str2).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        String string2 = sg.k.V0(str).toString();
        if (x8.b.g("[0-9][A-Za-z0-9.+-]*", "compile(...)", string2, "input", string2)) {
            return string2;
        }
        return null;
    }

    public static boolean b(String a10, String b10) {
        kotlin.jvm.internal.m.f(a10, "a");
        kotlin.jvm.internal.m.f(b10, "b");
        List listG0 = sg.k.G0(a10, new char[]{'.', '-', '+'}, 6);
        List listG1 = sg.k.G0(b10, new char[]{'.', '-', '+'}, 6);
        int iMax = Math.max(listG0.size(), listG1.size());
        for (int i4 = 0; i4 < iMax; i4++) {
            String str = (String) wf.m.n0(i4, listG0);
            if (str == null) {
                break;
            }
            String str2 = (String) wf.m.n0(i4, listG1);
            if (str2 == null) {
                return true;
            }
            Integer numA0 = sg.r.a0(str);
            Integer numA1 = sg.r.a0(str2);
            int iCompareTo = (numA0 == null || numA1 == null) ? str.compareTo(str2) : kotlin.jvm.internal.m.g(numA0.intValue(), numA1.intValue());
            if (iCompareTo != 0) {
                if (iCompareTo > 0) {
                    return true;
                }
            }
        }
        return false;
    }
}

package xe;

import com.google.protobuf.CodedOutputStream;
import java.util.UUID;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final Integer A;
    public final String B;
    public final Integer C;
    public final String D;
    public final String E;
    public final String F;
    public final String G;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final String L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f35958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f35960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f35961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f35962i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f35963k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f35964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f35965m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f35966n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f35967o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f35968p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f35969q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f35970r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f35971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f35972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f35973u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f35974v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f35975w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f35976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f35977y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f35978z;

    public g(String id2, String name, long j, long j10, k type, int i4, int i10, int i11, int i12, int i13, String gamemode, String difficulty, String motd, boolean z2, boolean z8, String whitelistJson, boolean z10, int i14, long j11, String str, String str2, boolean z11, String str3, String str4, boolean z12, String str5, Integer num, String str6, Integer num2, String str7, String str8, String str9, String str10, String str11, String str12, String worldPreset, String str13, String str14) {
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(gamemode, "gamemode");
        kotlin.jvm.internal.m.f(difficulty, "difficulty");
        kotlin.jvm.internal.m.f(motd, "motd");
        kotlin.jvm.internal.m.f(whitelistJson, "whitelistJson");
        kotlin.jvm.internal.m.f(worldPreset, "worldPreset");
        this.f35954a = id2;
        this.f35955b = name;
        this.f35956c = j;
        this.f35957d = j10;
        this.f35958e = type;
        this.f35959f = i4;
        this.f35960g = i10;
        this.f35961h = i11;
        this.f35962i = i12;
        this.j = i13;
        this.f35963k = gamemode;
        this.f35964l = difficulty;
        this.f35965m = motd;
        this.f35966n = z2;
        this.f35967o = z8;
        this.f35968p = whitelistJson;
        this.f35969q = z10;
        this.f35970r = i14;
        this.f35971s = j11;
        this.f35972t = str;
        this.f35973u = str2;
        this.f35974v = z11;
        this.f35975w = str3;
        this.f35976x = str4;
        this.f35977y = z12;
        this.f35978z = str5;
        this.A = num;
        this.B = str6;
        this.C = num2;
        this.D = str7;
        this.E = str8;
        this.F = str9;
        this.G = str10;
        this.H = str11;
        this.I = str12;
        this.J = worldPreset;
        this.K = str13;
        this.L = str14;
    }

    public static g a(g gVar, String str, long j, long j10, k kVar, int i4, int i10, int i11, int i12, String str2, String str3, String str4, boolean z2, boolean z8, String str5, boolean z10, int i13, String str6, String str7, boolean z11, String str8, Integer num, String str9, Integer num2, String str10, String str11, String str12, String str13, String str14, String str15, String str16, int i14, int i15) {
        String id2 = gVar.f35954a;
        String name = (i14 & 2) != 0 ? gVar.f35955b : str;
        long j11 = (i14 & 4) != 0 ? gVar.f35956c : j;
        long j12 = (i14 & 8) != 0 ? gVar.f35957d : j10;
        k type = (i14 & 16) != 0 ? gVar.f35958e : kVar;
        int i16 = gVar.f35959f;
        int i17 = (i14 & 64) != 0 ? gVar.f35960g : i4;
        int i18 = (i14 & 128) != 0 ? gVar.f35961h : i10;
        int i19 = (i14 & 256) != 0 ? gVar.f35962i : i11;
        int i20 = (i14 & 512) != 0 ? gVar.j : i12;
        String gamemode = (i14 & 1024) != 0 ? gVar.f35963k : str2;
        String difficulty = (i14 & 2048) != 0 ? gVar.f35964l : str3;
        long j13 = j11;
        String motd = (i14 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? gVar.f35965m : str4;
        boolean z12 = (i14 & 8192) != 0 ? gVar.f35966n : z2;
        boolean z13 = (i14 & 16384) != 0 ? gVar.f35967o : z8;
        String whitelistJson = (32768 & i14) != 0 ? gVar.f35968p : str5;
        boolean z14 = (i14 & 65536) != 0 ? gVar.f35969q : z10;
        int i21 = (i14 & 131072) != 0 ? gVar.f35970r : i13;
        long j14 = j12;
        long j15 = gVar.f35971s;
        String str17 = (i14 & 524288) != 0 ? gVar.f35972t : str6;
        String str18 = (i14 & 1048576) != 0 ? gVar.f35973u : str7;
        boolean z15 = gVar.f35974v;
        String str19 = gVar.f35975w;
        String str20 = gVar.f35976x;
        boolean z16 = (i14 & 16777216) != 0 ? gVar.f35977y : z11;
        String str21 = (i14 & 33554432) != 0 ? gVar.f35978z : str8;
        Integer num3 = (i14 & 67108864) != 0 ? gVar.A : num;
        String str22 = (i14 & 134217728) != 0 ? gVar.B : str9;
        Integer num4 = (i14 & 268435456) != 0 ? gVar.C : num2;
        String str23 = (i14 & 536870912) != 0 ? gVar.D : str10;
        String str24 = (i14 & 1073741824) != 0 ? gVar.E : str11;
        String str25 = (i14 & Integer.MIN_VALUE) != 0 ? gVar.F : str12;
        String str26 = (i15 & 1) != 0 ? gVar.G : str13;
        String str27 = (i15 & 2) != 0 ? gVar.H : str14;
        String str28 = (i15 & 4) != 0 ? gVar.I : str15;
        String worldPreset = gVar.J;
        String str29 = gVar.K;
        String str30 = (i15 & 32) != 0 ? gVar.L : str16;
        gVar.getClass();
        kotlin.jvm.internal.m.f(id2, "id");
        kotlin.jvm.internal.m.f(name, "name");
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(gamemode, "gamemode");
        kotlin.jvm.internal.m.f(difficulty, "difficulty");
        kotlin.jvm.internal.m.f(motd, "motd");
        kotlin.jvm.internal.m.f(whitelistJson, "whitelistJson");
        kotlin.jvm.internal.m.f(worldPreset, "worldPreset");
        return new g(id2, name, j13, j14, type, i16, i17, i18, i19, i20, gamemode, difficulty, motd, z12, z13, whitelistJson, z14, i21, j15, str17, str18, z15, str19, str20, z16, str21, num3, str22, num4, str23, str24, str25, str26, str27, str28, worldPreset, str29, str30);
    }

    public final boolean b() {
        return this.f35977y;
    }

    public final String c() {
        return this.f35954a;
    }

    public final String d() {
        return this.f35973u;
    }

    public final String e() {
        return this.f35955b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f35954a, gVar.f35954a) && kotlin.jvm.internal.m.a(this.f35955b, gVar.f35955b) && this.f35956c == gVar.f35956c && this.f35957d == gVar.f35957d && this.f35958e == gVar.f35958e && this.f35959f == gVar.f35959f && this.f35960g == gVar.f35960g && this.f35961h == gVar.f35961h && this.f35962i == gVar.f35962i && this.j == gVar.j && kotlin.jvm.internal.m.a(this.f35963k, gVar.f35963k) && kotlin.jvm.internal.m.a(this.f35964l, gVar.f35964l) && kotlin.jvm.internal.m.a(this.f35965m, gVar.f35965m) && this.f35966n == gVar.f35966n && this.f35967o == gVar.f35967o && kotlin.jvm.internal.m.a(this.f35968p, gVar.f35968p) && this.f35969q == gVar.f35969q && this.f35970r == gVar.f35970r && this.f35971s == gVar.f35971s && kotlin.jvm.internal.m.a(this.f35972t, gVar.f35972t) && kotlin.jvm.internal.m.a(this.f35973u, gVar.f35973u) && this.f35974v == gVar.f35974v && kotlin.jvm.internal.m.a(this.f35975w, gVar.f35975w) && kotlin.jvm.internal.m.a(this.f35976x, gVar.f35976x) && this.f35977y == gVar.f35977y && kotlin.jvm.internal.m.a(this.f35978z, gVar.f35978z) && kotlin.jvm.internal.m.a(this.A, gVar.A) && kotlin.jvm.internal.m.a(this.B, gVar.B) && kotlin.jvm.internal.m.a(this.C, gVar.C) && kotlin.jvm.internal.m.a(this.D, gVar.D) && kotlin.jvm.internal.m.a(this.E, gVar.E) && kotlin.jvm.internal.m.a(this.F, gVar.F) && kotlin.jvm.internal.m.a(this.G, gVar.G) && kotlin.jvm.internal.m.a(this.H, gVar.H) && kotlin.jvm.internal.m.a(this.I, gVar.I) && kotlin.jvm.internal.m.a(this.J, gVar.J) && kotlin.jvm.internal.m.a(this.K, gVar.K) && kotlin.jvm.internal.m.a(this.L, gVar.L);
    }

    public final String f() {
        return this.I;
    }

    public final String g() {
        return this.E;
    }

    public final String h() {
        return this.L;
    }

    public final int hashCode() {
        int iG = f0.g(com.google.android.recaptcha.internal.a.u(this.f35970r, f0.f(com.google.android.recaptcha.internal.a.d(f0.f(f0.f(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.u(this.j, com.google.android.recaptcha.internal.a.u(this.f35962i, com.google.android.recaptcha.internal.a.u(this.f35961h, com.google.android.recaptcha.internal.a.u(this.f35960g, com.google.android.recaptcha.internal.a.u(this.f35959f, (this.f35958e.hashCode() + f0.g(f0.g(com.google.android.recaptcha.internal.a.d(this.f35954a.hashCode() * 31, 31, this.f35955b), this.f35956c, 31), this.f35957d, 31)) * 31, 31), 31), 31), 31), 31), 31, this.f35963k), 31, this.f35964l), 31, this.f35965m), 31, this.f35966n), 31, this.f35967o), 31, this.f35968p), 31, this.f35969q), 31), this.f35971s, 31);
        String str = this.f35972t;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35973u;
        int iF = f0.f((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f35974v);
        String str3 = this.f35975w;
        int iHashCode2 = (iF + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f35976x;
        int iF2 = f0.f((iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f35977y);
        String str5 = this.f35978z;
        int iHashCode3 = (iF2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.A;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.B;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.C;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str7 = this.D;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.E;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.F;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.G;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.H;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.I;
        int iD = com.google.android.recaptcha.internal.a.d((iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31, 31, this.J);
        String str13 = this.K;
        int iHashCode12 = (iD + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.L;
        return iHashCode12 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String i() {
        return this.D;
    }

    public final String j() {
        return this.f35978z;
    }

    public final k k() {
        return this.f35958e;
    }

    public final boolean l() {
        return this.f35974v;
    }

    public final String m() {
        return this.J;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ServerConfig(id=");
        sb2.append(this.f35954a);
        sb2.append(", name=");
        sb2.append(this.f35955b);
        sb2.append(", slotOrder=");
        sb2.append(this.f35956c);
        sb2.append(", displayOrder=");
        sb2.append(this.f35957d);
        sb2.append(", type=");
        sb2.append(this.f35958e);
        sb2.append(", port=");
        sb2.append(this.f35959f);
        sb2.append(", memoryMb=");
        sb2.append(this.f35960g);
        sb2.append(", viewDistance=");
        sb2.append(this.f35961h);
        sb2.append(", simulationDistance=");
        sb2.append(this.f35962i);
        sb2.append(", maxPlayers=");
        sb2.append(this.j);
        sb2.append(", gamemode=");
        sb2.append(this.f35963k);
        sb2.append(", difficulty=");
        sb2.append(this.f35964l);
        sb2.append(", motd=");
        sb2.append(this.f35965m);
        sb2.append(", onlineMode=");
        sb2.append(this.f35966n);
        sb2.append(", whitelistEnabled=");
        sb2.append(this.f35967o);
        sb2.append(", whitelistJson=");
        sb2.append(this.f35968p);
        sb2.append(", hardcore=");
        sb2.append(this.f35969q);
        sb2.append(", autoBackupIntervalHours=");
        sb2.append(this.f35970r);
        sb2.append(", lastBackupTime=");
        sb2.append(this.f35971s);
        sb2.append(", jarFileName=");
        sb2.append(this.f35972t);
        sb2.append(", mcVersion=");
        sb2.append(this.f35973u);
        sb2.append(", useTunnel=");
        sb2.append(this.f35974v);
        sb2.append(", tunnelSubdomain=");
        sb2.append(this.f35975w);
        sb2.append(", tunnelPublicAddress=");
        sb2.append(this.f35976x);
        sb2.append(", allowExternalServerDownloadOnLaunch=");
        sb2.append(this.f35977y);
        sb2.append(", paperInstallState=");
        sb2.append(this.f35978z);
        sb2.append(", paperBuild=");
        sb2.append(this.A);
        sb2.append(", paperSha256=");
        sb2.append(this.B);
        sb2.append(", paperJavaVersion=");
        sb2.append(this.C);
        sb2.append(", paperInstallError=");
        sb2.append(this.D);
        sb2.append(", packSource=");
        sb2.append(this.E);
        sb2.append(", packInstallPhase=");
        sb2.append(this.F);
        sb2.append(", packInstallError=");
        sb2.append(this.G);
        sb2.append(", packProvenance=");
        sb2.append(this.H);
        sb2.append(", packLaunchProfile=");
        sb2.append(this.I);
        sb2.append(", worldPreset=");
        sb2.append(this.J);
        sb2.append(", worldPresetManifest=");
        sb2.append(this.K);
        sb2.append(", paperFork=");
        return l.c.m(sb2, this.L, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ g(String str, String str2, k kVar, int i4, int i10, int i11, int i12, String str3, String str4, String str5, boolean z2, boolean z8, boolean z10, String str6, String str7, Integer num, String str8, Integer num2, String str9, String str10, String str11, int i13, int i14) {
        String str12;
        if ((i13 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            str12 = string;
        } else {
            str12 = str;
        }
        this(str12, str2, 0L, 0L, kVar, 25565, (i13 & 64) != 0 ? 1024 : i4, (i13 & 128) != 0 ? 5 : i10, (i13 & 256) != 0 ? 4 : i11, (i13 & 512) != 0 ? 5 : i12, (i13 & 1024) != 0 ? "survival" : str3, (i13 & 2048) != 0 ? "normal" : str4, (i13 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? "A Minecraft Server" : str5, (i13 & 8192) != 0 ? true : z2, (i13 & 16384) != 0 ? false : z8, "[]", (65536 & i13) != 0 ? false : z10, 2, 0L, (524288 & i13) != 0 ? null : str6, (1048576 & i13) != 0 ? null : str7, true, null, null, (16777216 & i13) == 0, (33554432 & i13) != 0 ? null : "VERIFYING", (67108864 & i13) != 0 ? null : num, (134217728 & i13) != 0 ? null : str8, (i13 & 268435456) != 0 ? null : num2, null, null, null, null, null, null, (i14 & 8) != 0 ? "NORMAL" : str9, (i14 & 16) != 0 ? null : str10, (i14 & 32) != 0 ? null : str11);
    }
}

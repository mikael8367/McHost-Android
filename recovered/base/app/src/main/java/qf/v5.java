package qf;

import cf.th;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sg.i f31068e = new sg.i("Done \\([0-9.,]+\\s*s\\)!");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final sg.i f31069f = new sg.i("Preparing spawn area:\\s*(\\d{1,3})\\s*%");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f31070g = th.F("with Fabric Loader", "with Quilt Loader", "ModLauncher running", "Launching target", "Forge mod loading", "NeoForge mod loading", "Loading mods", "Mod List", "Found mod file");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final sg.i f31071h = new sg.i("Loading \\d+ mods");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f31072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f31073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f31075d;

    public final void a(double d10, double d11) {
        if (this.f31074c || d10 < this.f31072a) {
            return;
        }
        this.f31072a = d10;
        this.f31073b = Math.max(this.f31073b, Math.max(d11, d10));
    }
}
